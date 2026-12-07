package com.renhang.iot.project.engine;

import com.renhang.iot.common.util.Constants;
import com.renhang.iot.common.util.IdUtils;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.project.entity.enums.WorkOrderStatusEnum;
import com.renhang.iot.project.entity.iot.MWorkOrderInfo;
import com.renhang.iot.project.entity.iot.MWorkOrderProcessRecord;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.mapper.iot.MWorkOrderInfoMapper;
import com.renhang.iot.project.mapper.iot.MWorkOrderProcessRecordMapper;
import com.renhang.iot.project.mapper.system.SUserInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 工单状态机核心组件
 * 统一管理状态流转，所有状态变更必须经过此类
 */
@Component
public class WorkOrderStateMachine {

    @Autowired
    private MWorkOrderInfoMapper workOrderMapper;
    
    @Autowired
    private MWorkOrderProcessRecordMapper processRecordMapper;
    @Autowired
    private NotificationMachine notificationMachine;
    @Autowired
    private SUserInfoMapper userInfoMapper;
    
    
    /**
     * 状态流转核心方法
     * 
     * @param workOrderId   工单ID
     * @param targetStatus  目标状态
     * @param operator      操作人
     * @param opinion       操作意见
     */
    @Transactional
    public String transition(String workOrderId, String targetStatus, 
                           String operator, String opinion) {
        // 1. 查询工单
        MWorkOrderInfo workOrder = workOrderMapper.selectById(workOrderId);
        if (workOrder == null) {
            return "工单不存在";
        }
        String currentStatus = workOrder.getStatus();
        // 2. 终态检查（已结案/已撤销不能继续流转 ,已驳回非终态可以再处置）
        if (isFinalStatus(currentStatus)) {
        	return "工单已结束，无法继续流转";
        }
        // 3. 状态流转校验（核心：使用枚举中的规则）
        WorkOrderStatusEnum currentEnum = WorkOrderStatusEnum.getEnumByKey(currentStatus);
        String str=currentEnum.checkTransition(targetStatus);
        if(!StringUtils.isnull(str)){
        	return str;
        }
        // 4. 执行状态变更
        String oldStatus = workOrder.getStatus();
        workOrder.setStatus(targetStatus);
        workOrder.setUpdateTime(new Date());
        
        // 5. 特殊状态设置额外字段
        setSpecialFields(workOrder, targetStatus,opinion);
        
        workOrderMapper.updateById(workOrder);
        
        // 6. 记录处理日志
        addProcessRecord(workOrderId, getStepByTargetStatus(targetStatus,currentStatus), 
                         operator, opinion, oldStatus, targetStatus);
        
        // 7. 发送通知（根据状态自动发送）
        sendNotificationByStatus(workOrder, targetStatus, operator);
        

		return "success";
    }

    
    /**
     * 判断是否为终态
     */
    private boolean isFinalStatus(String status) {
        return WorkOrderStatusEnum.STATUS_08.getKey().equals(status) ||
               WorkOrderStatusEnum.STATUS_09.getKey().equals(status);
    }
    
    /**
     * 根据目标状态设置特殊字段
     */
    private void setSpecialFields(MWorkOrderInfo workOrder, String targetStatus,String opinion) {
        Date now = new Date();
        if (WorkOrderStatusEnum.STATUS_02.getKey().equals(targetStatus)) {
        	//处置中
            workOrder.setActualHandleTime(now);
        } else if (WorkOrderStatusEnum.STATUS_08.getKey().equals(targetStatus)) {
        	//已结案
            workOrder.setCloseTime(now);
        }
    }
    

    /**
     * 根据目标状态获取操作步骤名称
     */
    private String getStepByTargetStatus(String targetStatus, String oldStatus) {
        switch (targetStatus) {
            case "01": return "已派单";      // 派单
            case "02": 
                // 判断是接单还是驳回
                if ("03".equals(oldStatus)) {
                    return "已驳回";         // 驳回
                }
                return "已接单";              // 接单
            case "03": return "已处置";       // 处置完成
            case "08": return "已结案";        // 结案
            case "09": return "已撤销";       // 撤销
            default: return "已更新";
        }
    }
    /**
     * 记录处理记录
     */
    private void addProcessRecord(String workOrderId, String step, String operator, 
                                   String opinion, String fromStatus, String toStatus) {
    	SUserInfo user=userInfoMapper.selectById(operator);
        MWorkOrderProcessRecord record = new MWorkOrderProcessRecord();
        record.setId(IdUtils.simpleUUID());
        record.setWorkOrderId(workOrderId);
        record.setProcessStep(step);
        record.setProcessStatus("SUCCESS");
        record.setProcessor(operator);
        if(user!=null) {
        	record.setProcessorName(user.getUserName());
        }
        record.setProcessOpinion(String.format("%s [%s→%s]", opinion, 
                                 WorkOrderStatusEnum.getValByKey(fromStatus),
                                 WorkOrderStatusEnum.getValByKey(toStatus)));
        record.setProcessTime(new Date());
        processRecordMapper.insert(record);
    }
    

    
// ==================== 通知方法 ====================
    
    /**
     * 根据状态自动发送通知
     */
    private void sendNotificationByStatus(MWorkOrderInfo workOrder, String targetStatus,String operator) {
        switch (targetStatus) {
            case "01":  // 待接单 - 通知处理人
            	notificationMachine.sendBatchNotification(
            			getUserListByRoleCode(Constants.ROLE_CODE_REPAIR_ADMIN),
                    "工单派单通知",
                    String.format("您有一个新的工单【%s】待接单，请及时接单", workOrder.getOrderName())
                );
                break;
                
            case "02":  // 处置中 - 通知接单人
            	notificationMachine.sendNotification(
                    workOrder.getHandlerPersonId(),
                    "工单接单通知",
                    String.format("您已成功接单【%s】，请尽快处置", workOrder.getOrderName())
                );
                break;
                
            case "03":  // 待核查 - 通知核查人
            	notificationMachine.sendBatchNotification(
            			getUserListByRoleCode(Constants.ROLE_CODE_CHECK_ADMIN),
                    "工单待核查通知",
                    String.format("工单【%s】已完成处置，请及时核查", workOrder.getOrderName())
                );
                break;
                
            case "08":  // 已结案 - 通知处理人
            	notificationMachine.sendNotification(
                    workOrder.getHandlerPersonId(),
                    "工单结案通知",
                    String.format("工单【%s】已结案，感谢您的处理", workOrder.getOrderName())
                );
                break;
                
            case "09":  // 已撤销 - 通知创建人
            	notificationMachine.sendNotification(
                    workOrder.getCreateBy(),
                    "工单撤销通知",
                    String.format("工单【%s】已被撤销，原因：%s", 
                        workOrder.getOrderName(), workOrder.getCloseRemark())
                );
                break;
        }
    }
    /**
     * 获取核查人（可从配置或角色中获取）
     */
    private List<String> getUserListByRoleCode(String code) {
        // 工单审核管理员
    	List<String> idList=new ArrayList<String>();
    	List<SUserInfo> list=userInfoMapper.getUserInfoListByCode(code);
        if(list!=null&&list.size()>0) {
        	idList= list.stream()
                    .map(SUserInfo::getId)
                    .map(String::valueOf)
                    .collect(Collectors.toList());
        }
    	return idList;
    }

}