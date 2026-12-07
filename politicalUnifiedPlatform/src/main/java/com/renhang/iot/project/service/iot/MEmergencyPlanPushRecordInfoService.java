package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MEmergencyPlanPushRecordInfo;
import com.renhang.iot.project.entity.param.QueryParam;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 预案推送记录表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
public interface MEmergencyPlanPushRecordInfoService extends IService<MEmergencyPlanPushRecordInfo> {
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
    List<MEmergencyPlanPushRecordInfo> getEmergencyPlanPushRecordInfoList(QueryParam param);
}
