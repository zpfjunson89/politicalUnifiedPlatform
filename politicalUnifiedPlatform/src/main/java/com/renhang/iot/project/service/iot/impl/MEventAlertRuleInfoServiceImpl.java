package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.project.entity.iot.MEventAlertRuleInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MEventAlertRuleInfoMapper;
import com.renhang.iot.project.service.iot.MEventAlertRuleInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 告警规则配置表（统一管理算法、传感器、设备离线等告警规则） 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-06-02
 */
@Service
public class MEventAlertRuleInfoServiceImpl extends ServiceImpl<MEventAlertRuleInfoMapper, MEventAlertRuleInfo> implements MEventAlertRuleInfoService {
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
    public List<MEventAlertRuleInfo> getEventAlertRuleInfoList(QueryParam param){
		return baseMapper.getEventAlertRuleInfoList(param); 
	}
	

	
	
	
	
}
