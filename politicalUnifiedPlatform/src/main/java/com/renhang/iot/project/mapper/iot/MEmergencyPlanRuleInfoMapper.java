package com.renhang.iot.project.mapper.iot;

import com.renhang.iot.project.entity.iot.MEmergencyPlanRuleInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 预案规则表：主要是预案与事件关联（触发规则统一存储在此表） Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
@Mapper
public interface MEmergencyPlanRuleInfoMapper extends BaseMapper<MEmergencyPlanRuleInfo> {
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
