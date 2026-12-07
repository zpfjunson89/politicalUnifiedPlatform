package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.common.util.IdUtils;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.project.entity.enums.EmergencyPushChannel;
import com.renhang.iot.project.entity.enums.EmergencyPushStatus;
import com.renhang.iot.project.entity.iot.MEmergencyPlanInfo;
import com.renhang.iot.project.entity.iot.MEmergencyPlanPushRecordInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MEmergencyPlanInfoMapper;
import com.renhang.iot.project.mapper.iot.MEmergencyPlanPushRecordInfoMapper;
import com.renhang.iot.project.service.iot.MEmergencyPlanInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
@Service
public class MEmergencyPlanInfoServiceImpl extends ServiceImpl<MEmergencyPlanInfoMapper, MEmergencyPlanInfo> implements MEmergencyPlanInfoService {
	@Autowired
	private MEmergencyPlanPushRecordInfoMapper emergencyPlanPushRecordInfoMapper;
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
    public List<MEmergencyPlanInfo> getEmergencyPlanInfoList(QueryParam param){
		return baseMapper.getEmergencyPlanInfoList(param); 
	}
	/**
     * 自动推送
     * @param param
     * @return
     */
	@Override
    public void autoPushPlan(String planId, String workOrderId, List<String> pushTargets) {
		   MEmergencyPlanInfo plan = baseMapper.selectById(planId);
	        if (plan == null) {
	            return;
	        }
	        
	        String pushContent = buildPushContent(plan);
	        
	        for (String target : pushTargets) {
	            // 短信推送
	            MEmergencyPlanPushRecordInfo smsRecord = new MEmergencyPlanPushRecordInfo();
	            smsRecord.setId(IdUtils.simpleUUID());
	            smsRecord.setPlanId(planId);
	            smsRecord.setWorkOrderId(workOrderId);
	            smsRecord.setPushChannel(EmergencyPushChannel.CHANNEL_SMS.getKey());
	            smsRecord.setPushTarget(target);
	            smsRecord.setPushContent(pushContent);
	            smsRecord.setPushStatus(EmergencyPushStatus.STATUS_PENDING.getKey());
	            smsRecord.setRetryCount(0);
	            smsRecord.setCreateTime(new Date());
	            emergencyPlanPushRecordInfoMapper.insert(smsRecord);
	            
	            // 系统内消息推送
	            MEmergencyPlanPushRecordInfo sysRecord = new MEmergencyPlanPushRecordInfo();
	            sysRecord.setId(IdUtils.simpleUUID());
	            sysRecord.setPlanId(planId);
	            sysRecord.setWorkOrderId(workOrderId);
	            sysRecord.setPushChannel(EmergencyPushChannel.CHANNEL_SYSTEM.getKey());
	            sysRecord.setPushTarget(target);
	            sysRecord.setPushContent(pushContent);
	            sysRecord.setPushStatus(EmergencyPushStatus.STATUS_PENDING.getKey());
	            sysRecord.setRetryCount(0);
	            sysRecord.setCreateTime(new Date());
	            emergencyPlanPushRecordInfoMapper.insert(sysRecord);
	        }
	}
	
	
	private String buildPushContent(MEmergencyPlanInfo plan) {
        StringBuilder sb = new StringBuilder();
        sb.append("【水务应急】").append(plan.getPlanName()).append("\n");
        sb.append("应急等级：").append(plan.getEmergencyLevelName()).append("\n");
        sb.append("负责部门：").append(StringUtils.isNotBlank(plan.getResponsibleDepartment()) ? plan.getResponsibleDepartment() : "").append("\n");
        sb.append("负责人：").append(StringUtils.isNotBlank(plan.getResponsiblePerson()) ? plan.getResponsiblePerson() : "").append("\n");
        sb.append("联系电话：").append(StringUtils.isNotBlank(plan.getContactPhone()) ? plan.getContactPhone() : "").append("\n");
        if (StringUtils.isNotBlank(plan.getDescription())) {
            sb.append("预案说明：").append(plan.getDescription());
        }
        return sb.toString();
    }
}
