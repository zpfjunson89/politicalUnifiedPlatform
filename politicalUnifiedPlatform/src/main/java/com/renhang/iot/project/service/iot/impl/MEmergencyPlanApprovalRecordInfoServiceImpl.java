package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.project.entity.iot.MEmergencyPlanApprovalRecordInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MEmergencyPlanApprovalRecordInfoMapper;
import com.renhang.iot.project.service.iot.MEmergencyPlanApprovalRecordInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 预案审批记录表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
@Service
public class MEmergencyPlanApprovalRecordInfoServiceImpl extends ServiceImpl<MEmergencyPlanApprovalRecordInfoMapper, MEmergencyPlanApprovalRecordInfo> implements MEmergencyPlanApprovalRecordInfoService {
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
    public List<MEmergencyPlanApprovalRecordInfo> getEmergencyPlanApprovalRecordInfoList(QueryParam param){
		return baseMapper.getEmergencyPlanApprovalRecordInfoList(param); 
	}
}
