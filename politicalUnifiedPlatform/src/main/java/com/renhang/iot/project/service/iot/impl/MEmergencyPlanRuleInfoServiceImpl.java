package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.project.entity.iot.MEmergencyPlanRuleInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MEmergencyPlanRuleInfoMapper;
import com.renhang.iot.project.service.iot.MEmergencyPlanRuleInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 预案规则表：主要是预案与事件关联（触发规则统一存储在此表） 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
@Service
public class MEmergencyPlanRuleInfoServiceImpl extends ServiceImpl<MEmergencyPlanRuleInfoMapper, MEmergencyPlanRuleInfo> implements MEmergencyPlanRuleInfoService {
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
    public List<MEmergencyPlanRuleInfo> getEmergencyPlanRuleInfoList(QueryParam param){
		return baseMapper.getEmergencyPlanRuleInfoList(param); 
	}
	 
}
