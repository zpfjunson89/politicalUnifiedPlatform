package com.renhang.iot.project.mapper.iot;

import com.renhang.iot.project.entity.iot.MEventAlertRuleInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 告警规则配置表（统一管理算法、传感器、设备离线等告警规则） Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-06-02
 */
@Mapper
public interface MEventAlertRuleInfoMapper extends BaseMapper<MEventAlertRuleInfo> {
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
    List<MEventAlertRuleInfo> getEventAlertRuleInfoList(QueryParam param);
}
