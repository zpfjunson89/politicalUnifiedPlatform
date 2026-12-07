package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.common.util.DateUtils;
import com.renhang.iot.common.util.IdUtils;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.common.util.sign.VerifyUtils;
import com.renhang.iot.project.entity.enums.DataTrue;
import com.renhang.iot.project.entity.enums.DeviceSensorValue;
import com.renhang.iot.project.entity.enums.EventSourceEnum;
import com.renhang.iot.project.entity.enums.EventStatusEnum;
import com.renhang.iot.project.entity.enums.LevelPriorityEnum;
import com.renhang.iot.project.entity.enums.WorkOrderStatusEnum;
import com.renhang.iot.project.entity.enums.WorkOrderTypeEnum;
import com.renhang.iot.project.entity.iot.MDeviceInfo;
import com.renhang.iot.project.entity.iot.MEventAlertRuleInfo;
import com.renhang.iot.project.entity.iot.MEventInfo;
import com.renhang.iot.project.entity.iot.MWorkOrderInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MDeviceInfoMapper;
import com.renhang.iot.project.mapper.iot.MEventAlertRuleInfoMapper;
import com.renhang.iot.project.mapper.iot.MEventInfoMapper;
import com.renhang.iot.project.service.iot.MEventInfoService;
import com.renhang.iot.project.service.iot.MWorkOrderInfoService;

import jakarta.servlet.http.HttpServletRequest;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 事件表（业务抽象层）服务实现类
 */
@Service
public class MEventInfoServiceImpl extends ServiceImpl<MEventInfoMapper, MEventInfo> implements MEventInfoService {
    
    @Autowired
    private MDeviceInfoMapper deviceInfoMapper;
    
    @Autowired
    private MWorkOrderInfoService workOrderInfoService;
    @Autowired
    private MEventAlertRuleInfoMapper eventAlertRuleInfoMapper;
    @Autowired
	 private VerifyUtils verifyUtils;

    

    @Override
    @Transactional(readOnly = true)
    public long count(QueryParam param) {
        return baseMapper.count(param);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MEventInfo> getEventInfoList(QueryParam param) {
        return baseMapper.getEventInfoList(param);
    }

    /**
     * 根据接收的数据创建或更新事件
     */
    @Override
    @Transactional
    public MEventInfo processData(JSONObject jsonObj, MEventAlertRuleInfo rule) {
        String deviceId = jsonObj.getString("deviceId");
        String eventType = jsonObj.getString("eventType");
        // 1. 检查是否存在未关闭的事件
        Integer duplicateWindowMinutes = null;
        if (rule != null && rule.getDuplicateWindowMinutes() != null) {
            duplicateWindowMinutes = rule.getDuplicateWindowMinutes();
        }
        MEventInfo existingEvent = getUnclosedEvent(deviceId, eventType, duplicateWindowMinutes);
        if (existingEvent != null) {
            // 存在未关闭事件 → 更新事件
            updateEvent(existingEvent, jsonObj, rule);
            return existingEvent;
        }
        // 2. 不存在未关闭事件 → 创建新事件
        return createNewEvent(jsonObj, rule);
    }

    /**
     * 更新事件（持续告警）
     */
    @Override
    @Transactional
    public void updateEvent(MEventInfo event, JSONObject jsonObj, MEventAlertRuleInfo rule) {
        Date dataTime = jsonObj.getDate("dataTime");
        if (dataTime != null) {
            event.setEndTime(dataTime);
        }
        
        // 更新最大值
        BigDecimal currentValue = getMetricValue(jsonObj, rule);
        if (currentValue != null && (event.getMaxValue() == null || 
            currentValue.compareTo(event.getMaxValue()) > 0)) {
            event.setMaxValue(currentValue);
        }
        
        // 增加触发次数
        event.setTriggerCount(event.getTriggerCount() + 1);
        
        // 更新事件数据JSON
        String eventDataStr = event.getEventData()+"";
        if (eventDataStr != null && !eventDataStr.isEmpty()) {
            JSONObject eventData = JSONObject.parseObject(eventDataStr);
            eventData.put("lastValue", currentValue);
            eventData.put("lastUpdateTime", dataTime);
            event.setEventData(eventData.toJSONString());
        }
        
        event.setUpdateTime(new Date());
        baseMapper.updateById(event);
        
        // 检查是否需要等级升级
        if (rule != null) {
            checkAndUpgradeEvent(event, rule);
        }
    }

    /**
     * 关闭事件
     */
    @Override
    @Transactional
    public void closeEvent(HttpServletRequest request,String eventId, String handleResult, String handleRemark) {
        MEventInfo event = baseMapper.selectById(eventId);
        if (event == null) {
            throw new RuntimeException("事件不存在");
        }
        event.setStatus(EventStatusEnum.STATUS_02.getKey());
        event.setHandleResult(handleResult);
        event.setHandleRemark(handleRemark);
        event.setHandleTime(new Date());
        event.setCloseTime(new Date());
        event.setUpdateTime(new Date());
        baseMapper.updateById(event);
        
        // 同步关闭关联工单
        if (StringUtils.isNotBlank(event.getWorkOrderId())) {
            workOrderInfoService.cancelWorkOrder(request,event.getWorkOrderId(), handleResult);
        }
    }

    /**
     * 标记误报
     */
    @Override
    @Transactional
    public void markFalseEvent(HttpServletRequest request,String eventId, String remark) {
        MEventInfo event = baseMapper.selectById(eventId);
        if (event == null) {
            throw new RuntimeException("事件不存在");
        }
        event.setStatus(EventStatusEnum.STATUS_09.getKey());
        event.setCloseTime(new Date());
        event.setEventDesc(event.getEventDesc() + "（误报：" + remark + "）");
        event.setUpdateTime(new Date());
        baseMapper.updateById(event);
        
        // 取消关联工单
        if (StringUtils.isNotBlank(event.getWorkOrderId())) {
            workOrderInfoService.cancelWorkOrder( request,event.getWorkOrderId(), "事件误报：" + remark);
        }
    }

    /**
     * 检查并升级事件等级
     */
    @Override
    @Transactional
    public void checkAndUpgradeEvent(MEventInfo event, MEventAlertRuleInfo rule) {
        if (rule == null) return;
        
        // 判断是否启用等级升级
        if (!DataTrue.status_01.getKey().equals(rule.getEscalationEnabled())) {
            return;
        }
        
        // 检查持续时间是否达到升级阈值
        if (rule.getEscalationMinutes() == null) return;
        
        long durationMinutes = (System.currentTimeMillis() - event.getOccurTime().getTime()) / (60 * 1000);
        if (durationMinutes >= rule.getEscalationMinutes()) {
            String newLevel = rule.getEscalationTargetLevel();
            if (newLevel != null && !event.getEventLevel().equals(newLevel)) {
                event.setEventLevel(newLevel);
                event.setUpdateTime(new Date());
                baseMapper.updateById(event);
                
                // 同步升级关联工单等级
                if (StringUtils.isNotBlank(event.getWorkOrderId())) {
                    workOrderInfoService.updateWorkOrderLevel(event.getWorkOrderId(), newLevel);
                }
            }
        }
    }

    /**
     * 获取设备未关闭的事件
     */
    @Override
    @Transactional
    public MEventInfo getUnclosedEvent(String deviceId, String eventType, Integer duplicateWindowMinutes) {
        LambdaQueryWrapper<MEventInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MEventInfo::getDeviceId, deviceId)
               .in(MEventInfo::getStatus, 
                   EventStatusEnum.STATUS_00.getKey(),
                   EventStatusEnum.STATUS_01.getKey());
        
        if (eventType != null && !eventType.trim().isEmpty()) {
            wrapper.eq(MEventInfo::getEventType, eventType);
        }
        
        if (duplicateWindowMinutes != null && duplicateWindowMinutes > 0) {
            wrapper.ge(MEventInfo::getOccurTime, 
                       new Date(System.currentTimeMillis() - duplicateWindowMinutes * 60 * 1000L));
        }
        
        wrapper.orderByDesc(MEventInfo::getOccurTime)
               .last("LIMIT 1");
        return baseMapper.selectOne(wrapper);
    }
    /**
     * 根据事件手动生成工单
     * 用于：事件已有但未生成工单，或需要重新生成工单的场景
     * 
     * @param event 事件对象
     * @return 生成的工单ID
     */
    @Override
    @Transactional
    public String handGenWorkOrderInfo(MEventInfo event) {
        if (event == null) {
            return "事件信息不能为空";
        }
        try {
        	// 1. 检查是否已存在关联工单
            if (StringUtils.isNotBlank(event.getWorkOrderId())) {
                MWorkOrderInfo existingWorkOrder = workOrderInfoService.getById(event.getWorkOrderId());
                if (existingWorkOrder != null && 
                    !WorkOrderStatusEnum.STATUS_08.getKey().equals(existingWorkOrder.getStatus()) &&
                    !WorkOrderStatusEnum.STATUS_09.getKey().equals(existingWorkOrder.getStatus())) {
                    return "该事件已存在未完成的工单，工单编号：" + existingWorkOrder.getOrderNo();
                }
            }
            // 2. 查询规则配置（如果有规则ID）
            MEventAlertRuleInfo rule = null;
            if (StringUtils.isNotBlank(event.getRuleId())) {
                rule = eventAlertRuleInfoMapper.selectById(event.getRuleId());
            }
            // 3. 创建工单
            MWorkOrderInfo workOrder = new MWorkOrderInfo();
            workOrder.setId(IdUtils.simpleUUID());
            workOrder.setOrderNo(generateOrderNo());
            workOrder.setOrderName(event.getEventDesc());
            workOrder.setOrderType(WorkOrderTypeEnum.TYPE_EMERGENCY.getKey());
            workOrder.setSourceType(event.getEventSource());
            workOrder.setSourceId(event.getId());
            workOrder.setEventType(event.getEventType());
            workOrder.setEmergencyLevel(event.getEventLevel());
            
            // 设置优先级（优先使用规则配置，否则根据事件等级设置默认优先级）
            if (rule != null && rule.getPriority() != null) {
                workOrder.setPriority(rule.getPriority());
            } else {
                workOrder.setPriority(event.getEventLevel());
            }
            
            workOrder.setDescription(event.getEventDesc());
            workOrder.setLocationName(event.getLocationName());
            workOrder.setLongitude(event.getLongitude());
            workOrder.setLatitude(event.getLatitude());
            
            // 设置期望完成时间（优先使用规则配置，否则根据事件等级设置默认值）
            int expectMinutes = 120; // 默认2小时
            if (rule != null && rule.getExpectHandleMinutes() != null) {
                expectMinutes = rule.getExpectHandleMinutes();
            } else {
                expectMinutes = getDefaultExpectMinutesByLevel(event.getEventLevel());
            }
            workOrder.setExpectHandleTime(new Date(System.currentTimeMillis() + expectMinutes * 60 * 1000L));
            workOrder.setStatus(WorkOrderStatusEnum.STATUS_00.getKey());
            workOrder.setCreateTime(new Date());
            //签名
			String sdagta=workOrder.getId()+"=@="+workOrder.getStatus();
   		    String signDataStr=verifyUtils.signData(sdagta);
   		    workOrder.setSignDataContent(signDataStr);
            
            workOrderInfoService.save(workOrder);
            
            // 4. 更新事件，关联工单ID
            event.setWorkOrderId(workOrder.getId());
            // 只有待处理状态的事件才更新为处理中
            if (EventStatusEnum.STATUS_00.getKey().equals(event.getStatus())) {
                event.setStatus(EventStatusEnum.STATUS_01.getKey());
            }
            event.setUpdateTime(new Date());
            baseMapper.updateById(event);
            return "success";
        }catch(Exception e) {
        	e.printStackTrace();
        }
        return "生成报错，请联系后台管理员";
        
    }
    /**
     * 根据事件等级获取默认期望完成时间（分钟）
     */
    private Integer getDefaultExpectMinutesByLevel(String eventLevel) {
        if (LevelPriorityEnum.PRIORITY_HIGHEST.getKey().equals(eventLevel)) {
            return 30;   // 30分钟
        } else if (LevelPriorityEnum.PRIORITY_HIGH.getKey().equals(eventLevel)) {
            return 60;   //1小时
        } else if (LevelPriorityEnum.PRIORITY_MEDIUM.getKey().equals(eventLevel)) {
            return 120;  // 2小时
        } else if (LevelPriorityEnum.PRIORITY_LOW.getKey().equals(eventLevel)) {
            return 240;  // 4小时
        }else if (LevelPriorityEnum.PRIORITY_LOWEST.getKey().equals(eventLevel)) {
            return 480;  // 8小时
        }
        return 120;  // 默认2小时
    }
    /**
     * 创建新事件
     */
    private MEventInfo createNewEvent(JSONObject jsonObj, MEventAlertRuleInfo rule) {
        Date today = new Date();
        MEventInfo event = new MEventInfo();
        
        // 基本信息
        event.setId(IdUtils.simpleUUID());
        event.setEventNo(generateEventNo());
        event.setTriggerCount(1);
        event.setStatus(EventStatusEnum.STATUS_00.getKey());
        event.setCreateTime(today);
        event.setUpdateTime(today);
        
        // 设备信息
        String deviceId = jsonObj.getString("deviceId");
        if (deviceId != null) event.setDeviceId(deviceId);
        event.setDeviceCode(jsonObj.getString("deviceCode"));
        event.setDeviceName(jsonObj.getString("deviceName"));
        event.setDeviceType(jsonObj.getString("deviceType"));
        
        // 时间信息
        Date dataTime = jsonObj.getDate("dataTime");
        if (dataTime != null) {
            event.setOccurTime(dataTime);
            event.setEndTime(dataTime);
        } else {
            event.setOccurTime(today);
            event.setEndTime(today);
        }
        
        // 位置信息
        event.setLocationName(jsonObj.getString("location"));
        if (jsonObj.getBigDecimal("longitude") != null) {
            event.setLongitude(jsonObj.getString("longitude"));
        }
        if (jsonObj.getBigDecimal("latitude") != null) {
            event.setLatitude(jsonObj.getString("latitude"));
        }
        
        // 从设备表补充位置信息
        if (deviceId != null) {
            MDeviceInfo device = deviceInfoMapper.selectById(deviceId);
            if (device != null) {
                if (event.getAreaId() == null) event.setAreaId(device.getAreaId());
                if (event.getLocationName() == null) event.setLocationName(device.getInstallLocation());
                if (event.getLongitude() == null && StringUtils.isNotBlank(device.getLongitude())) {
                    event.setLongitude(device.getLongitude());
                }
                if (event.getLatitude() == null && StringUtils.isNotBlank(device.getLatitude())) {
                    event.setLatitude(device.getLatitude());
                }
            }
        }
        
        // 从规则获取信息
        if (rule != null) {
            event.setEventType(rule.getEventType());
            event.setEventSource(rule.getAlertSource());
            event.setEventLevel(rule.getAlertLevel());
            event.setMaxValue(getMetricValue(jsonObj, rule));
            event.setEventData(buildEventData(jsonObj, rule));
            event.setEventDesc(buildEventDesc(jsonObj, rule));
            event.setRuleId(rule.getId());
            event.setRuleCode(rule.getRuleCode());
        } else {
            // 无规则时，从数据中获取事件类型和描述
            String eventType = jsonObj.getString("eventType");
            event.setEventType(eventType != null ? eventType : "UNKNOWN");
            event.setEventSource(jsonObj.getString("sourceType"));
            
            // 根据来源设置默认等级
            String sourceType = jsonObj.getString("sourceType");
            if (EventSourceEnum.HOTLINE.getKey().equals(sourceType) 
            		|| EventSourceEnum.GRID.getKey().equals(sourceType)) {
                event.setEventLevel(LevelPriorityEnum.PRIORITY_MEDIUM.getKey());
            } else if (EventSourceEnum.MANUAL.getKey().equals(sourceType)) {
                event.setEventLevel(jsonObj.getString("eventLevel") != null ? 
                    jsonObj.getString("eventLevel") : LevelPriorityEnum.PRIORITY_MEDIUM.getKey());
            } else if (EventSourceEnum.DEVICE_STATUS.getKey().equals(sourceType)) {
                event.setEventLevel(LevelPriorityEnum.PRIORITY_LOW.getKey());
            } else {
                event.setEventLevel(LevelPriorityEnum.PRIORITY_LOW.getKey());
            }
            
            event.setEventDesc(buildDefaultEventDesc(jsonObj));
            event.setEventData(buildDefaultEventData(jsonObj));
        }
        baseMapper.insert(event);
        
        // 根据规则判定是否自动生成工单
        boolean autoCreate = false;
        if (rule != null) {
            autoCreate = DataTrue.status_01.getKey().equals(rule.getAutoCreateWorkorder());
        } else {
            // 无规则时，默认生成工单（除了蓝色等级）
            autoCreate = !LevelPriorityEnum.PRIORITY_MEDIUM.getKey().equals(event.getEventLevel());
        }
        //工单类型
        String orderType=jsonObj.getString("orderType");
        if(StringUtils.isnull(orderType)) {
        	orderType=WorkOrderTypeEnum.TYPE_EMERGENCY.getKey();
        }
        
        if (autoCreate) {
            createWorkOrderForEvent(event,orderType, rule);
        }
        
        return event;
    }

    /**
     * 为事件创建工单
     */
    private void createWorkOrderForEvent(MEventInfo event, String orderType,MEventAlertRuleInfo rule) {
        MWorkOrderInfo workOrder = new MWorkOrderInfo();
        workOrder.setId(IdUtils.simpleUUID());
        workOrder.setOrderNo(generateOrderNo());
        workOrder.setOrderName(event.getEventDesc());
        workOrder.setOrderType(orderType);
        workOrder.setSourceType(event.getEventSource());
        workOrder.setSourceId(event.getId());
        workOrder.setEventType(event.getEventType());
        workOrder.setEmergencyLevel(event.getEventLevel());
        
        // 设置优先级
        if (rule != null && rule.getPriority() != null) {
            workOrder.setPriority(rule.getPriority());
        } else {
            workOrder.setPriority("3"); // 默认中优先级
        }
        
        workOrder.setDescription(event.getEventDesc());
        workOrder.setLocationName(event.getLocationName());
        workOrder.setLongitude(event.getLongitude());
        workOrder.setLatitude(event.getLatitude());
        
        // 设置期望完成时间
        int expectMinutes = (rule != null && rule.getExpectHandleMinutes() != null) ? 
            rule.getExpectHandleMinutes() : 120;
        workOrder.setExpectHandleTime(new Date(System.currentTimeMillis() + expectMinutes * 60 * 1000L));
        workOrder.setStatus(WorkOrderStatusEnum.STATUS_00.getKey());
        workOrder.setCreateTime(new Date());
        
        workOrderInfoService.save(workOrder);
        
        // 更新事件关联工单ID
        event.setWorkOrderId(workOrder.getId());
        event.setStatus(EventStatusEnum.STATUS_01.getKey());
        baseMapper.updateById(event);
    }

    /**
     * 获取指标值
     */
    private BigDecimal getMetricValue(JSONObject jsonObj, MEventAlertRuleInfo rule) {
        if (rule == null) return null;
        
        Object triggerInfo = rule.getTriggerCondition();
        if (triggerInfo == null) return null;
        
        JSONObject condition = JSONObject.parseObject(JSONObject.toJSONString(triggerInfo));
        if (condition == null) return null;
        
        String alertSource = rule.getAlertSource();
        
        if (EventSourceEnum.SENSOR.getKey().equals(alertSource)) {
            String metric = condition.getString("metric");
            if (DeviceSensorValue.sensor_water_level.getKey().equals(metric)) {
                return jsonObj.getBigDecimal("waterLevel");
            } else if (DeviceSensorValue.sensor_rain_value.getKey().equals(metric) || "rain_1h".equals(metric)) {
                return jsonObj.getBigDecimal("rainValue");
            } else if (DeviceSensorValue.sensor_water_quality.getKey().equals(metric) || "cod".equals(metric)) {
                return jsonObj.getBigDecimal("waterQuality");
            }
        } else if (EventSourceEnum.ALGORITHM.getKey().equals(alertSource)) {
            String metric = condition.getString("metric");
            if ("floatingArea".equals(metric)) {
                return jsonObj.getBigDecimal("floatingArea");
            } else if ("waterLevel".equals(metric)) {
                return jsonObj.getBigDecimal("waterLevel");
            }
        }
        
        return null;
    }

    /**
     * 构建事件数据JSON
     */
    private String buildEventData(JSONObject jsonObj, MEventAlertRuleInfo rule) {
        JSONObject json = new JSONObject();
        json.put("triggerTime", jsonObj.getDate("dataTime"));
        json.put("triggerValue", getMetricValue(jsonObj, rule));
        if (rule != null) {
            json.put("ruleCode", rule.getRuleCode());
            json.put("ruleName", rule.getRuleName());
        }
        return json.toJSONString();
    }

    /**
     * 构建事件描述
     */
    private String buildEventDesc(JSONObject jsonObj, MEventAlertRuleInfo rule) {
        if (rule == null) {
            return buildDefaultEventDesc(jsonObj);
        }
        
        Object triggerInfo = rule.getTriggerCondition();
        String deviceName = jsonObj.getString("deviceName");
        if (deviceName == null) deviceName = "";
        
        if (triggerInfo != null) {
            JSONObject condition = JSONObject.parseObject(JSONObject.toJSONString(triggerInfo));
            String alertSource = rule.getAlertSource();
            
            if (EventSourceEnum.SENSOR.getKey().equals(alertSource)) {
                String metric = condition.getString("metric");
                BigDecimal value = getMetricValue(jsonObj, rule);
                String unit = condition.getString("unit");
                String metricName = DeviceSensorValue.getValByKey(metric);
                if (value != null) {
                    return String.format("%s%s超过警戒值：%.2f%s", deviceName, metricName, value.doubleValue(), unit != null ? unit : "");
                }
            } else if (EventSourceEnum.ALGORITHM.getKey().equals(alertSource)) {
                String metric = condition.getString("metric");
                BigDecimal value = getMetricValue(jsonObj, rule);
                if ("floatingArea".equals(metric) && value != null) {
                    return String.format("%s检测到漂浮物，面积：%.2f平方米", deviceName, value.doubleValue());
                } else if ("waterLevel".equals(metric) && value != null) {
                    return String.format("%s检测到水位异常，水位：%.2f米", deviceName, value.doubleValue());
                }
            }
        }
        
        return buildDefaultEventDesc(jsonObj);
    }

    /**
     * 构建默认事件描述
     */
    private String buildDefaultEventDesc(JSONObject jsonObj) {
        String sourceType = jsonObj.getString("sourceType");
        String eventType = jsonObj.getString("eventType");
        String deviceName = jsonObj.getString("deviceName");
        
        if (EventSourceEnum.HOTLINE.getKey().equals(sourceType)) {
            return "热线投诉：" + jsonObj.getString("complaintContent");
        } else if (EventSourceEnum.GRID.getKey().equals(sourceType)) {
            return "网格上报：" + jsonObj.getString("eventDesc");
        } else if (EventSourceEnum.MANUAL.getKey().equals(sourceType)) {
            return "人工创建：" + jsonObj.getString("eventDesc");
        } else if (EventSourceEnum.DEVICE_STATUS.getKey().equals(sourceType)) {
            return deviceName + "设备状态异常：" + jsonObj.getString("eventDesc");
        }
        
        return "系统检测到" + (eventType != null ? eventType : "异常") + "事件";
    }

    /**
     * 构建默认事件数据
     */
    private String buildDefaultEventData(JSONObject jsonObj) {
        JSONObject json = new JSONObject();
        json.put("sourceType", jsonObj.getString("sourceType"));
        json.put("originalData", jsonObj);
        return json.toJSONString();
    }

    /**
     * 生成事件编号
     */
    private synchronized String generateEventNo() {
        String dateStr = DateUtils.formatDate(new Date(), "yyyyMMdd");
        return "SJ-" + dateStr + "-" + System.currentTimeMillis();
    }

    /**
     * 生成工单编号
     */
    private synchronized String generateOrderNo() {
        String dateStr = DateUtils.formatDate(new Date(), "yyyyMMdd");
        return "GD-" + dateStr + "-" + System.currentTimeMillis();
    }
}