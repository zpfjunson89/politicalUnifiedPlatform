package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MEmergencyPlanRuleInfo;
import com.renhang.iot.project.entity.param.QueryParam;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 预案规则表：主要是预案与事件关联（触发规则统一存储在此表） 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
public interface MEmergencyPlanRuleInfoService extends IService<MEmergencyPlanRuleInfo> {
	/**
     * 查询总记录数
     * @param param
     * @return
     */
    long count(QueryParam param);

    /**
     * 查询列表
     * @param param
     * @return
     */
    List<MEmergencyPlanRuleInfo> getEmergencyPlanRuleInfoList(QueryParam param);
    
    
}
