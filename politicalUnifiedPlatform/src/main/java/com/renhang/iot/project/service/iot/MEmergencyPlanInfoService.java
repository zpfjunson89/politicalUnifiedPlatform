package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MEmergencyPlanInfo;
import com.renhang.iot.project.entity.param.QueryParam;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
public interface MEmergencyPlanInfoService extends IService<MEmergencyPlanInfo> {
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
    List<MEmergencyPlanInfo> getEmergencyPlanInfoList(QueryParam param);
    /**
     * 自动推送
     * @param param
     * @return
     */
    void autoPushPlan(String planId, String workOrderId, List<String> pushTargets);
    
}
