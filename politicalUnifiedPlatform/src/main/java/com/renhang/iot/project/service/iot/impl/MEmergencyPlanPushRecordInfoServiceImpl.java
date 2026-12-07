package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.project.entity.iot.MEmergencyPlanPushRecordInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MEmergencyPlanPushRecordInfoMapper;
import com.renhang.iot.project.service.iot.MEmergencyPlanPushRecordInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 预案推送记录表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
@Service
public class MEmergencyPlanPushRecordInfoServiceImpl extends ServiceImpl<MEmergencyPlanPushRecordInfoMapper, MEmergencyPlanPushRecordInfo> implements MEmergencyPlanPushRecordInfoService {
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
    public List<MEmergencyPlanPushRecordInfo> getEmergencyPlanPushRecordInfoList(QueryParam param){
		return baseMapper.getEmergencyPlanPushRecordInfoList(param); 
	}
}
