package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.common.util.DateUtils;
import com.renhang.iot.common.util.TokenAppletUtils;
import com.renhang.iot.common.util.TokenObtainUtils;
import com.renhang.iot.project.engine.WorkOrderStateMachine;
import com.renhang.iot.project.entity.enums.WorkOrderStatusEnum;
import com.renhang.iot.project.entity.iot.MWorkOrderInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MWorkOrderInfoMapper;
import com.renhang.iot.project.service.iot.MWorkOrderInfoService;

import jakarta.servlet.http.HttpServletRequest;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 工单主表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-28
 */
@Service
public class MWorkOrderInfoServiceImpl extends ServiceImpl<MWorkOrderInfoMapper, MWorkOrderInfo> implements MWorkOrderInfoService {
	@Autowired
    private WorkOrderStateMachine stateMachine;
	@Autowired
	private TokenObtainUtils tokenObtainUtils;
	@Autowired
	private TokenAppletUtils tokenAppletUtils;
	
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
    public List<MWorkOrderInfo> getWorkOrderInfoList(QueryParam param){
		return baseMapper.getWorkOrderInfoList(param); 
	}
	
    /**
     * 更新工单等级
     * 用于事件等级升级时同步更新关联工单
     * @param workOrderId 工单ID
     * @param emergencyLevel 应急等级（RED/ORANGE/YELLOW/BLUE）
     */
	@Override
	@Transactional
    public String updateWorkOrderLevel(String workOrderId, String emergencyLevel){
		    MWorkOrderInfo workOrder = baseMapper.selectById(workOrderId);
	        if (workOrder == null) {
	        	return "工单不存在";
	        }
	        // 只有未终结的工单才能升级等级
	        if (WorkOrderStatusEnum.STATUS_08.getKey().equals(workOrder.getStatus())||
	        		WorkOrderStatusEnum.STATUS_09.getKey().equals(workOrder.getStatus())) {
	            return "只有未终结的工单才能升级等级";
	        }
	        workOrder.setEmergencyLevel(emergencyLevel);
	        // 同时更新优先级（等级越高，优先级越高）
	        workOrder.setPriority(emergencyLevel);
	        workOrder.setUpdateTime(new Date());
	        baseMapper.updateById(workOrder);
	        return "success";
	}

	
	
	//=================================工单流程================================
	 /**
     * 派单：待派单 → 待接单
     */
    @Override
    @Transactional
    public String assignWorkOrder(HttpServletRequest request,
    		String workOrderId,String expectHandleTimeStr) {
        String uid=getUserIdByLogin(request);
    	Date td=new Date();
    	Date expectHandleTime = null;
		try {
			expectHandleTime = DateUtils.parseDate(expectHandleTimeStr, DateUtils.YYYY_MM_DD_HH_MM_SS);
		} catch (ParseException e) {
			e.printStackTrace();
		}
    	// 1.先更新处理结果
        MWorkOrderInfo workOrder = baseMapper.selectById(workOrderId);
        if(workOrder!=null) {
            workOrder.setExpectHandleTime(expectHandleTime);
            workOrder.setUpdateTime(td);
            workOrder.setUpdateBy(uid);
            baseMapper.updateById(workOrder);
        }
        // 2. 状态流转（使用状态机）
       return stateMachine.transition(workOrderId, 
            WorkOrderStatusEnum.STATUS_01.getKey(),
            getUserIdByLogin(request), 
            "管理员已派单");
    }

    /**
     * 接单：待接单 → 处置中
     */
    @Override
    @Transactional
    public String acceptWorkOrder(HttpServletRequest request,
    		String workOrderId, String handlerPersonId, String handlerPersonName) {
        String uid=getUserIdByLogin(request);
    	Date td=new Date();
    	// 1.先更新处理结果
        MWorkOrderInfo workOrder = baseMapper.selectById(workOrderId);
        if(workOrder!=null) {
        	workOrder.setHandlerPersonId(handlerPersonId);
        	workOrder.setHandlerPersonName(handlerPersonName);
            workOrder.setUpdateTime(td);
            workOrder.setUpdateBy(uid);
            baseMapper.updateById(workOrder);
        }
        // 2. 状态流转（使用状态机）
    	return stateMachine.transition(workOrderId,
            WorkOrderStatusEnum.STATUS_02.getKey(),
            handlerPersonId,
            handlerPersonName+"已接单，开始处置");
    }

    /**
     * 完成处置：处置中 → 待核查
     */
    @Override
    @Transactional
    public String completeHandle(HttpServletRequest request,
    		String workOrderId, String handleResult, String handleRemark,String handlePhotos) {
        String uid=getUserIdByLogin(request);
    	Date td=new Date();
    	// 1.先更新处理结果
        MWorkOrderInfo workOrder = baseMapper.selectById(workOrderId);
        if(workOrder!=null) {
        	workOrder.setHandleResult(handleResult);
            workOrder.setHandleRemark(handleRemark);
            workOrder.setHandlePhotos(handlePhotos);
            workOrder.setActualHandleTime(td);
            workOrder.setUpdateTime(td);
            workOrder.setUpdateBy(uid);
            baseMapper.updateById(workOrder);
        }
        // 2. 状态流转（使用状态机）
        return stateMachine.transition(workOrderId,
            WorkOrderStatusEnum.STATUS_03.getKey(),
            workOrder.getHandlerPersonId(),
            "处置完成：" + handleResult);
    }

    /**
     * 核查通过：待核查 → 已结案
     */
    @Override
    @Transactional
    public String checkAndClose(HttpServletRequest request,String workOrderId, String closeRemark) {
    	String uid=getUserIdByLogin(request);
    	Date td=new Date();
    	// 1.先更新处理结果
        MWorkOrderInfo workOrder = baseMapper.selectById(workOrderId);
        if(workOrder!=null) {
            workOrder.setUpdateTime(td);
            workOrder.setUpdateBy(uid);
            workOrder.setCloseTime(td);
            baseMapper.updateById(workOrder);
        }
        // 2. 状态流转（使用状态机）
    	return stateMachine.transition(workOrderId,
            WorkOrderStatusEnum.STATUS_08.getKey(),
            uid,closeRemark);
    }

    /**
     * 核查驳回：待核查 → 处置中（回退）
     */
    @Override
    @Transactional
    public String rejectAndRehandle(HttpServletRequest request,String workOrderId, String rejectReason) {
    	String uid=getUserIdByLogin(request);
    	Date td=new Date();
    	// 1.先更新处理结果
        MWorkOrderInfo workOrder = baseMapper.selectById(workOrderId);
        if(workOrder!=null) {
            workOrder.setUpdateTime(td);
            workOrder.setUpdateBy(uid);
            baseMapper.updateById(workOrder);
        }
        // 2. 状态流转（使用状态机）
    	return stateMachine.transition(workOrderId,
            WorkOrderStatusEnum.STATUS_02.getKey(),
            getUserIdByLogin(request),
            "核查驳回：" + rejectReason);
    }

    /**
     * 撤销工单：待派单/待接单 → 已撤销
     */
    @Override
    @Transactional
    public String cancelWorkOrder(HttpServletRequest request,String workOrderId, String cancelReason) {
    	String uid=getUserIdByLogin(request);
    	Date td=new Date();
    	// 1.先更新处理结果
        MWorkOrderInfo workOrder = baseMapper.selectById(workOrderId);
        if(workOrder!=null) {
            workOrder.setUpdateTime(td);
            workOrder.setUpdateBy(uid);
            workOrder.setCloseTime(td);
            baseMapper.updateById(workOrder);
        }
        // 2. 状态流转（使用状态机）
    	return stateMachine.transition(workOrderId,
            WorkOrderStatusEnum.STATUS_09.getKey(),
            getUserIdByLogin(request),
            "撤销工单：" + cancelReason);
    }
    
    private String getUserIdByLogin(HttpServletRequest request) {
    	String userId="";
    	if(isMobile(request)) {
    		userId=tokenAppletUtils.getUserId(request);
		}else {
			userId=tokenObtainUtils.getUserId(request);
		}
		return userId;
    }
    private  boolean isMobile(HttpServletRequest request) {
	    String userAgent = request.getHeader("User-Agent");
	    if (userAgent == null) {
	        return false;
	    }
	    String lowerUA = userAgent.toLowerCase();
	    // 识别微信小程序环境（包括 PC 和手机）
	    if (lowerUA.contains("micromessenger")) {
	        return true;  // 所有微信小程序都算作"移动端"
	    }
	    // 原有的移动设备关键词
	    String[] mobileKeywords = {
	        "mobile", "android", "iphone", "ipad", "ipod", 
	        "blackberry", "windows phone", "opera mini", 
	        "iemobile", "kindle", "silk", "webos"
	    };
	    for (String keyword : mobileKeywords) {
	        if (lowerUA.contains(keyword)) {
	            return true;
	        }
	    }
	    return false;
	}
}
