package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.common.util.Constants;
import com.renhang.iot.common.util.DateUtils;
import com.renhang.iot.common.util.IdUtils;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.common.util.redis.RedisCache;
import com.renhang.iot.project.entity.enums.InspectionPlanStatus;
import com.renhang.iot.project.entity.enums.InspectionTaskStatusEnum;
import com.renhang.iot.project.entity.iot.MDeviceInfo;
import com.renhang.iot.project.entity.iot.MInspectionPlanInfo;
import com.renhang.iot.project.entity.iot.MInspectionTaskInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.vo.TaskNameCountVo;
import com.renhang.iot.project.mapper.iot.MInspectionTaskInfoMapper;
import com.renhang.iot.project.service.iot.MInspectionTaskInfoService;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 巡检任务表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-29
 */
@Service
public class MInspectionTaskInfoServiceImpl extends ServiceImpl<MInspectionTaskInfoMapper, MInspectionTaskInfo> implements MInspectionTaskInfoService {
	
	@Autowired
	private RedisCache redisCache;
	/**
     * 查询总记录数
     * @param param
     * @return
     */
	@Override
	@Transactional(readOnly = true)
    public long count(QueryParam param){
		return baseMapper.count(param); 
	}

    /**
     * 查询列表
     * @param param
     * @return
     */
	@Override
	@Transactional(readOnly = true)
    public List<MInspectionTaskInfo> getInspectionTaskInfoList(QueryParam param){
		return baseMapper.getInspectionTaskInfoList(param); 
	}
	/**
     * 生成巡检任务（根据计划）
     */
	@Override
    @Transactional
    public String generateTasks(MInspectionPlanInfo plan) {
		try {
			if(plan == null) {
	        	return "计划不存在";
	        }
	        String planId=plan.getId();
	        if (!InspectionPlanStatus.STATUS_00.getKey().equals(plan.getStatus())) {
	        	return"计划未启用，无法生成任务";
	        }
	        if (StringUtils.isnull(plan.getDeviceCodes())) {
	            return "没有关联设备";
	        }
	        // 获取设备列表
	        String[] deviceCodes = plan.getDeviceCodes().split(",");
	        
	        // 根据周期类型生成期望完成时间
	        Date expectTime = DateUtils.calculateExpectTime(plan.getCycleValue(),plan.getCycleType());
	        if(plan.getExpectTime()!=null) {
	        	expectTime=plan.getExpectTime();
	        }
	        
	        for (String deviceCode : deviceCodes) {
	        	JSONObject tt=redisCache.getCacheMapValue(Constants.MONITOR_LAST_STATUS_MAP,deviceCode);
	        	String deviceName="";
	        	String deviceId="";
	        	if(tt!=null) {
	        		MDeviceInfo deviceInfo=tt.toJavaObject(MDeviceInfo.class);
	        		deviceName=deviceInfo.getNickName();
	        		deviceId=deviceInfo.getDeviceId();
	        	}
	        	// 检查是否已存在未完成的任务
	            LambdaQueryWrapper<MInspectionTaskInfo> taskWrapper = new LambdaQueryWrapper<>();
	            taskWrapper.eq(MInspectionTaskInfo::getPlanId, planId)
	                       .eq(MInspectionTaskInfo::getDeviceCode, deviceCode)
	                       .in(MInspectionTaskInfo::getStatus, 
	                           Arrays.asList(
	                               InspectionTaskStatusEnum.STATUS_PENDING.getKey(),
	                               InspectionTaskStatusEnum.STATUS_PROCESSING.getKey()));
	            long count =  baseMapper.selectCount(taskWrapper);
	            
	            if (count == 0) {
	                MInspectionTaskInfo task = new MInspectionTaskInfo();
	                task.setId(IdUtils.simpleUUID());
	                task.setPlanId(planId);
	                task.setTaskNo(IdUtils.generateNo("RW"));
	                task.setTaskName(plan.getPlanName() + " - " + deviceName);
	                task.setDeviceId(deviceId);
	                task.setDeviceCode(deviceCode);
	                task.setDeviceName(deviceName);
	                task.setExpectTime(expectTime);
	                task.setHandlerPersonId(plan.getResponsiblePersonId());
	                task.setHandlerPersonName(plan.getResponsiblePersonName());
	                task.setHandlerDept(plan.getResponsibleDept());
	                task.setPriority(plan.getPriority());
	                task.setStatus(InspectionTaskStatusEnum.STATUS_PENDING.getKey());
	                task.setCreateTime(new Date());
	                baseMapper.insert(task);
	            }
	        }
	        return "success";
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "生成巡检任务失败";
       
    }
	
	
	
	
	/**
     * 统计任务各个状态总记录数
     * @param param
     * @return
     */
	@Override
    @Transactional
    public List<TaskNameCountVo> countTaskStatistic(QueryParam param) {
		return baseMapper.countTaskStatistic(param);
	}
	
	
	
	
	
	
	
}
