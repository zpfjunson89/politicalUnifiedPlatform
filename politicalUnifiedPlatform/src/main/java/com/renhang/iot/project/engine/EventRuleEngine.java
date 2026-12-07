package com.renhang.iot.project.engine;

import com.alibaba.fastjson.JSONObject;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.project.entity.enums.DataTrue;
import com.renhang.iot.project.entity.enums.DeviceSensorValue;
import com.renhang.iot.project.entity.enums.EventSourceEnum;
import com.renhang.iot.project.entity.iot.MEventAlertRuleInfo;
import com.renhang.iot.project.entity.iot.MEventInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.service.iot.MEventAlertRuleInfoService;
import com.renhang.iot.project.service.iot.MEventInfoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

/**
 * 事件规则匹配引擎
 * 
 * 核心流程：接收各数据源数据 → 匹配规则 → 产生事件 → 生成工单
 */
@Component
public class EventRuleEngine {

    private final Logger logger = LoggerFactory.getLogger(getClass());
    @Autowired
    private MEventAlertRuleInfoService ruleInfoService;
    
    @Autowired
    private MEventInfoService eventInfoService;

    /**
     * 统一入口：匹配并处理各数据源数据
     * 
     * @param jsonObj 原始数据（不同数据源格式不同）
     */
    public MEventInfo matchAndProcess(JSONObject jsonObj) {
        // 1. 获取数据来源类型
        String sourceType = jsonObj.getString("sourceType");
        if (sourceType == null) {
            logger.error("数据缺少sourceType字段，无法处理：{}", jsonObj);
            return null;
        }
        logger.info("收到{}数据，开始处理", sourceType);
        // 2. 根据数据源类型标准化数据
        JSONObject standardData = standardizeData(jsonObj, sourceType);
        if (standardData == null) {
            logger.error("数据标准化失败，sourceType：{}", sourceType);
            return null;
        }
        // 3. 获取事件类型
        String eventType = standardData.getString("eventType");
        if (StringUtils.isnull(eventType)) {
            // 无事件类型时直接创建事件
        	return eventInfoService.processData(standardData, null);
        }
        // 4. 获取匹配的规则
        QueryParam param = new QueryParam();
        param.getCondition().put("alertSource", sourceType);
        param.getCondition().put("eventType", eventType);
        param.getCondition().put("isEnabled", DataTrue.status_01.getKey());
        List<MEventAlertRuleInfo> rules = ruleInfoService.getEventAlertRuleInfoList(param);
        MEventAlertRuleInfo matchedRule = null;
        if (rules != null && !rules.isEmpty()) {
        	MEventAlertRuleInfo firstRule = rules.stream()
        	        .sorted(Comparator.comparing(MEventAlertRuleInfo::getSortOrder))
        	        .findFirst()
        	        .orElse(null);
        	if (checkTriggerCondition(standardData, firstRule)) {
                matchedRule = firstRule;
            }
        }
        // 5. 处理事件（无论是否匹配规则，都创建/更新事件）
        MEventInfo event=eventInfoService.processData(standardData, matchedRule);
        return event;
    }
    
    /**
     * 根据数据源类型标准化数据格式
     */
    private JSONObject standardizeData(JSONObject rawData, String sourceType) {
        JSONObject standard = new JSONObject();
        
        // 公共字段
        standard.put("sourceType", sourceType);
        standard.put("deviceId", rawData.getString("deviceId"));
        standard.put("deviceCode", rawData.getString("deviceCode"));
        standard.put("deviceName", rawData.getString("deviceName"));
        standard.put("deviceType", rawData.getString("deviceType"));
        standard.put("dataTime", rawData.getDate("dataTime") != null ? 
            rawData.getDate("dataTime") : rawData.getDate("occurTime") != null ?
            rawData.getDate("occurTime") : rawData.getDate("createTime") != null ?
            rawData.getDate("createTime") : new Date());
        
        
        standard.put("longitude", rawData.getString("longitude"));
        standard.put("latitude", rawData.getString("latitude"));
        standard.put("location", rawData.getString("location"));
        
        // 根据数据源类型提取特有字段
        switch (sourceType) {
            case "SENSOR":
                // 传感器数据
                standard.put("eventType", rawData.getString("eventType"));
                standard.put("sensorType", rawData.getString("deviceType"));
                standard.put("waterLevel", rawData.getBigDecimal("waterLevel"));
                standard.put("rainValue", rawData.getBigDecimal("rainValue"));
                standard.put("waterQuality", rawData.getBigDecimal("waterQuality"));
                standard.put("flowRate", rawData.getBigDecimal("flowRate"));
                standard.put("dataStatus", rawData.getString("dataStatus"));
                break;
                
            case "ALGORITHM":
                // 算法检测数据
                standard.put("eventType", rawData.getString("eventType"));
                standard.put("algorithmType", rawData.getString("algorithmType"));
                if (rawData.getJSONObject("result") != null) {
                    JSONObject result = rawData.getJSONObject("result");
                    standard.put("confidence", result.getBigDecimal("confidence"));
                    standard.put("floatingArea", result.getBigDecimal("floatingArea"));
                    standard.put("waterLevel", result.getBigDecimal("waterLevel"));
                    standard.put("anomalyType", result.getString("anomalyType"));
                    standard.put("floatingType", result.getString("floatingType"));
                    standard.put("severity", result.getString("severity"));
                }
                break;
                
            case "HOTLINE":
                // 热线投诉数据
                standard.put("eventType", rawData.getString("eventType"));
                standard.put("complaintNo", rawData.getString("complaintNo"));
                standard.put("complaintContent", rawData.getString("complaintContent"));
                standard.put("complaintUser", rawData.getString("complaintUser"));
                standard.put("contactPhone", rawData.getString("contactPhone"));
                standard.put("urgency", rawData.getString("urgency"));
                standard.put("eventDesc", rawData.getString("complaintContent"));
                break;
                
            case "GRID":
                // 网格巡查数据
                standard.put("eventType", rawData.getString("eventType"));
                standard.put("gridId", rawData.getString("gridId"));
                standard.put("gridName", rawData.getString("gridName"));
                standard.put("reporterId", rawData.getString("reporterId"));
                standard.put("reporterName", rawData.getString("reporterName"));
                standard.put("eventDesc", rawData.getString("eventDesc"));
                standard.put("severity", rawData.getString("severity"));
                
                // 提取设备信息
                if (rawData.getJSONObject("deviceInfo") != null) {
                    JSONObject deviceInfo = rawData.getJSONObject("deviceInfo");
                    if (standard.getString("deviceId") == null) {
                        standard.put("deviceId", deviceInfo.getString("deviceId"));
                        standard.put("deviceCode", deviceInfo.getString("deviceCode"));
                        standard.put("deviceName", deviceInfo.getString("deviceName"));
                    }
                }
                break;
                
            case "DEVICE_STATUS":
                // 设备状态数据
                String deviceEventType = rawData.getString("eventType");
                standard.put("eventType", deviceEventType);
                standard.put("status", rawData.getString("status"));
                standard.put("offlineDuration", rawData.getInteger("offlineDuration"));
                standard.put("lastHeartbeatTime", rawData.getDate("lastHeartbeatTime"));
                standard.put("eventDesc", deviceEventType != null && deviceEventType.equals("EQUIPMENT_OFFLINE") ?
                    rawData.getString("deviceName") + "设备离线" : rawData.getString("deviceName") + "设备恢复在线");
                break;
                
            case "MANUAL":
                // 人工创建数据
                standard.put("eventType", rawData.getString("eventType"));
                standard.put("eventLevel", rawData.getString("eventLevel"));
                standard.put("creatorId", rawData.getString("creatorId"));
                standard.put("creatorName", rawData.getString("creatorName"));
                standard.put("eventDesc", rawData.getString("eventDesc"));
                standard.put("remark", rawData.getString("remark"));
                //工单类型
                standard.put("orderType", rawData.getString("orderType"));
                break;
                
            default:
                logger.warn("未知数据源类型：{}", sourceType);
                return null;
        }
        
        return standard;
    }
    
    
    /**
     * 检查触发条件是否满足
     */
    private boolean checkTriggerCondition(JSONObject data, MEventAlertRuleInfo rule) {
        Object conditionObj = rule.getTriggerCondition();
        if (conditionObj == null) {
            return false;
        }
        
        JSONObject condition = JSONObject.parseObject(JSONObject.toJSONString(conditionObj));
        if (condition == null) {
            return false;
        }
        
        String alertSource = rule.getAlertSource();
        
        // 传感器数据处理
        if (EventSourceEnum.SENSOR.getKey().equals(alertSource)) {
            String metric = condition.getString("metric");
            String operator = condition.getString("operator");
            BigDecimal threshold = condition.getBigDecimal("threshold");
            
            BigDecimal actualValue = null;
            if (DeviceSensorValue.sensor_water_level.getKey().equals(metric)) {
                actualValue = data.getBigDecimal("waterLevel");
            } else if (DeviceSensorValue.sensor_rain_value.getKey().equals(metric) || "rain_1h".equals(metric)) {
                actualValue = data.getBigDecimal("rainValue");
            } else if (DeviceSensorValue.sensor_water_quality.getKey().equals(metric) || "cod".equals(metric)) {
                actualValue = data.getBigDecimal("waterQuality");
            }
            
            if (actualValue == null) {
                return false;
            }
            
            return compareValue(actualValue, operator, threshold);
        }
        
        // 算法数据处理
        if (EventSourceEnum.ALGORITHM.getKey().equals(alertSource)) {
            String metric = condition.getString("metric");
            String operator = condition.getString("operator");
            BigDecimal threshold = condition.getBigDecimal("threshold");
            
            BigDecimal actualValue = null;
            if ("floatingArea".equals(metric)) {
                actualValue = data.getBigDecimal("floatingArea");
            } else if ("waterLevel".equals(metric)) {
                actualValue = data.getBigDecimal("waterLevel");
            } else if ("confidence".equals(metric)) {
                actualValue = data.getBigDecimal("confidence");
            }
            
            if (actualValue == null) {
                // 算法数据默认匹配（只要有结果就触发）
                return true;
            }
            
            return compareValue(actualValue, operator, threshold);
        }
        
        // 热线、网格、人工数据默认都触发（需要人工审核）
        if (EventSourceEnum.HOTLINE.getKey().equals(alertSource) ||
            EventSourceEnum.GRID.getKey().equals(alertSource) ||
            EventSourceEnum.MANUAL.getKey().equals(alertSource)) {
            return true;
        }
        
        // 设备状态数据处理
        if (EventSourceEnum.DEVICE_STATUS.getKey().equals(alertSource)) {
            String status = data.getString("status");
            if ("OFFLINE".equals(status)) {
                Integer offlineDuration = data.getInteger("offlineDuration");
                if (offlineDuration != null && offlineDuration >= 10) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * 比较数值
     */
    private boolean compareValue(BigDecimal actual, String operator, BigDecimal threshold) {
        if (actual == null || threshold == null) {
            return false;
        }
        switch (operator) {
            case ">=": return actual.compareTo(threshold) >= 0;
            case ">": return actual.compareTo(threshold) > 0;
            case "<=": return actual.compareTo(threshold) <= 0;
            case "<": return actual.compareTo(threshold) < 0;
            case "==": return actual.compareTo(threshold) == 0;
            default: return false;
        }
    }
}