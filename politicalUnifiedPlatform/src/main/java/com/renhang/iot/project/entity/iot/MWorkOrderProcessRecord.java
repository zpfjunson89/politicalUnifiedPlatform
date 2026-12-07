package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.WorkOrderProcessStatusEnum;
import com.renhang.iot.project.entity.enums.WorkOrderProcessStepEnum;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 工单处理记录表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-28
 */
@TableName("m_work_order_process_record")
public class MWorkOrderProcessRecord implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键
     */
      @TableId(value = "id", type = IdType.INPUT)
    private String id;

      /**
     * 工单ID
     */
    @TableField("work_order_id")
    private String workOrderId;

    /**
     * 处理步骤：ASSIGN-派单，ACCEPT-接单，HANDLE-处置，CHECK-核查，CLOSE-结案，REJECT-驳回，CANCEL-撤销
     */
    @TableField("process_step")
    private String processStep;
    @TableField(exist=false)
    private String processStepName;

      /**
     * 处理状态：SUCCESS-成功，FAIL-失败，PENDING-处理中
     */
    @TableField("process_status")
    private String processStatus;
    @TableField(exist=false)
    private String processStatusName;

    /**
     * 处理人ID
     */
      @TableField("processor")
    private String processor;

    /**
     * 处理人姓名
     */
    @TableField("processor_name")
    private String processorName;

      /**
     * 处理意见
     */
      @TableField("process_opinion")
    private String processOpinion;

    /**
     * 处理时间
     */
    @TableField("process_time")
    private Date processTime;

      /**
     * 附件URL（JSON数组）
     */
    @TableField("attachments")
    private String attachments;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;
    
    public String getId() {
        return id;
    }

      public void setId(String id) {
          this.id = id;
      }
    
    public String getWorkOrderId() {
        return workOrderId;
    }

      public void setWorkOrderId(String workOrderId) {
          this.workOrderId = workOrderId;
      }
    
    public String getProcessStep() {
        return processStep;
    }

      public void setProcessStep(String processStep) {
          this.processStep = processStep;
      }
    
    public String getProcessStatus() {
        return processStatus;
    }

      public void setProcessStatus(String processStatus) {
          this.processStatus = processStatus;
      }
    
    public String getProcessor() {
        return processor;
    }

      public void setProcessor(String processor) {
          this.processor = processor;
      }
    
    public String getProcessorName() {
        return processorName;
    }

      public void setProcessorName(String processorName) {
          this.processorName = processorName;
      }
    
    public String getProcessOpinion() {
        return processOpinion;
    }

      public void setProcessOpinion(String processOpinion) {
          this.processOpinion = processOpinion;
      }
    
    public Date getProcessTime() {
        return processTime;
    }

      public void setProcessTime(Date processTime) {
          this.processTime = processTime;
      }
    
    public String getAttachments() {
        return attachments;
    }

      public void setAttachments(String attachments) {
          this.attachments = attachments;
      }
    
    public String getRemark() {
        return remark;
    }

      public void setRemark(String remark) {
          this.remark = remark;
      }

    @Override
    public String toString() {
        return "MWorkOrderProcessRecord{" +
              "id = " + id +
                  ", workOrderId = " + workOrderId +
                  ", processStep = " + processStep +
                  ", processStatus = " + processStatus +
                  ", processor = " + processor +
                  ", processorName = " + processorName +
                  ", processOpinion = " + processOpinion +
                  ", processTime = " + processTime +
                  ", attachments = " + attachments +
                  ", remark = " + remark +
              "}";
    }

	public String getProcessStepName() {
		return WorkOrderProcessStepEnum.getValByKey(getProcessStep());
	}

	public void setProcessStepName(String processStepName) {
		this.processStepName = processStepName;
	}

	public String getProcessStatusName() {
		return WorkOrderProcessStatusEnum.getValByKey(getProcessStatus());
	}

	public void setProcessStatusName(String processStatusName) {
		this.processStatusName = processStatusName;
	}
}
