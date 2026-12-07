package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MEventAlertRuleInfo;
import com.renhang.iot.project.entity.param.QueryParam;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 告警规则配置表（统一管理算法、传感器、设备离线等告警规则） 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-06-02
 */
public interface MEventAlertRuleInfoService extends IService<MEventAlertRuleInfo> {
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
