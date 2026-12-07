package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.EmergencyApprovalStatus;
import com.renhang.iot.project.entity.enums.EmergencyApprovalStep;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 预案审批记录表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
@TableName("m_emergency_plan_approval_record_info")
public class MEmergencyPlanApprovalRecordInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键
     */
    @TableId(value = "id", type = IdType.INPUT)
    private String id;

      /**
     * 预案ID
     */
      @TableField("plan_id")
    private String planId;

   /**
     * 审批步骤：SUBMIT-提交，DEPARTMENT_APPROVAL-部门审核，LEADER_APPROVAL-领导审批
     */
    @TableField("approval_step")
    private String approvalStep;
    @TableField(exist=false)
    private String approvalStepName;

      /**
     * 审批人
     */
      @TableField("approver")
    private String approver;

    /**
     * 审批状态：00-待审批，01-通过，02-驳回
     */
    @TableField("approval_status")
    private String approvalStatus;
    @TableField(exist=false)
    private String approvalStatusName;

      /**
     * 审批意见
     */
    @TableField("approval_comment")
    private String approvalComment;

      /**
     * 审批时间
     */
      @TableField("approval_time")
    private Date approvalTime;
    
    public String getId() {
        return id;
    }

      public void setId(String id) {
          this.id = id;
      }
    
    public String getPlanId() {
        return planId;
    }

      public void setPlanId(String planId) {
          this.planId = planId;
      }
    
    public String getApprovalStep() {
        return approvalStep;
    }

      public void setApprovalStep(String approvalStep) {
          this.approvalStep = approvalStep;
      }
    
    public String getApprover() {
        return approver;
    }

      public void setApprover(String approver) {
          this.approver = approver;
      }
    
    public String getApprovalStatus() {
        return approvalStatus;
    }

      public void setApprovalStatus(String approvalStatus) {
          this.approvalStatus = approvalStatus;
      }
    
    public String getApprovalComment() {
        return approvalComment;
    }

      public void setApprovalComment(String approvalComment) {
          this.approvalComment = approvalComment;
      }
    
    public Date getApprovalTime() {
        return approvalTime;
    }

      public void setApprovalTime(Date approvalTime) {
          this.approvalTime = approvalTime;
      }

    @Override
    public String toString() {
        return "MEmergencyPlanApprovalRecordInfo{" +
              "id = " + id +
                  ", planId = " + planId +
                  ", approvalStep = " + approvalStep +
                  ", approver = " + approver +
                  ", approvalStatus = " + approvalStatus +
                  ", approvalComment = " + approvalComment +
                  ", approvalTime = " + approvalTime +
              "}";
    }

	public String getApprovalStepName() {
		return EmergencyApprovalStep.getValByKey(getApprovalStep());
	}

	public void setApprovalStepName(String approvalStepName) {
		this.approvalStepName = approvalStepName;
	}

	public String getApprovalStatusName() {
		return EmergencyApprovalStatus.getValByKey(getApprovalStatus());
	}

	public void setApprovalStatusName(String approvalStatusName) {
		this.approvalStatusName = approvalStatusName;
	}
}
