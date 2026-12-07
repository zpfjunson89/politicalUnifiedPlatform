package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MWorkOrderInfo;
import com.renhang.iot.project.entity.param.QueryParam;

import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 工单主表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-28
 */
public interface MWorkOrderInfoService extends IService<MWorkOrderInfo> {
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
    List<MWorkOrderInfo> getWorkOrderInfoList(QueryParam param);
    
    
    /**
     * 更新工单等级
     */
    String updateWorkOrderLevel(String workOrderId, String emergencyLevel);
    
    
    
    //=====================工单流程====================================
    /**
     * 派单：待派单 → 待接单
     */
    String assignWorkOrder(HttpServletRequest request,String workOrderId, String expectHandleTimeStr);

    /**
     * 接单：待接单 → 处置中
     */
    String acceptWorkOrder(HttpServletRequest request,String workOrderId, String handlerPersonId,String handlerPersonName);

    /**
     * 完成处置：处置中 → 待核查
     */
    String completeHandle(HttpServletRequest request,String workOrderId, String handleResult, String handleRemark,String handlePhotos);

    /**
     * 核查通过：待核查 → 已结案
     */
    String checkAndClose(HttpServletRequest request,String workOrderId, String closeRemark);

    /**
     * 核查驳回：待核查 → 处置中（回退）
     */
    String rejectAndRehandle(HttpServletRequest request,String workOrderId, String rejectReason);

    /**
     * 撤销工单：待派单/待接单 → 已撤销
     */
    String cancelWorkOrder(HttpServletRequest request,String workOrderId, String cancelReason);
}
