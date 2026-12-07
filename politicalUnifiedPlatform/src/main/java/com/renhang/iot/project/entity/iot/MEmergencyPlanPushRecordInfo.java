package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.EmergencyPushChannel;
import com.renhang.iot.project.entity.enums.EmergencyPushStatus;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 预案推送记录表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
@TableName("m_emergency_plan_push_record_info")
public class MEmergencyPlanPushRecordInfo implements Serializable {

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
     * 关联的工单ID
     */
      @TableField("work_order_id")
    private String workOrderId;

      /**
     * 推送渠道：SMS-短信，WECHAT-微信小程序，SYSTEM-系统内
     */
      @TableField("push_channel")
    private String pushChannel;
      @TableField(exist=false)
      private String pushChannelName;

      /**
     * 推送目标（手机号/openId/用户ID）
     */
      @TableField("push_target")
    private String pushTarget;

      /**
     * 推送内容
     */
      @TableField("push_content")
    private String pushContent;

      /**
     * 推送状态：00-待推送，01-成功，02-失败
     */
      @TableField("push_status")
    private String pushStatus;
      @TableField(exist=false)
      private String pushStatusName;

      /**
     * 重试次数
     */
      @TableField("retry_count")
    private Integer retryCount;

      /**
     * 失败原因
     */
      @TableField("fail_reason")
    private String failReason;

      /**
     * 实际推送时间
     */
      @TableField("push_time")
    private Date pushTime;

      /**
     * 创建时间
     */
      @TableField("create_time")
    private Date createTime;
    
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
    
    public String getWorkOrderId() {
        return workOrderId;
    }

      public void setWorkOrderId(String workOrderId) {
          this.workOrderId = workOrderId;
      }
    
    public String getPushChannel() {
        return pushChannel;
    }

      public void setPushChannel(String pushChannel) {
          this.pushChannel = pushChannel;
      }
    
    public String getPushTarget() {
        return pushTarget;
    }

      public void setPushTarget(String pushTarget) {
          this.pushTarget = pushTarget;
      }
    
    public String getPushContent() {
        return pushContent;
    }

      public void setPushContent(String pushContent) {
          this.pushContent = pushContent;
      }
    
    public String getPushStatus() {
        return pushStatus;
    }

      public void setPushStatus(String pushStatus) {
          this.pushStatus = pushStatus;
      }
    
    public Integer getRetryCount() {
        return retryCount;
    }

      public void setRetryCount(Integer retryCount) {
          this.retryCount = retryCount;
      }
    
    public String getFailReason() {
        return failReason;
    }

      public void setFailReason(String failReason) {
          this.failReason = failReason;
      }
    
    public Date getPushTime() {
        return pushTime;
    }

      public void setPushTime(Date pushTime) {
          this.pushTime = pushTime;
      }
    
    public Date getCreateTime() {
        return createTime;
    }

      public void setCreateTime(Date createTime) {
          this.createTime = createTime;
      }

    @Override
    public String toString() {
        return "MEmergencyPlanPushRecordInfo{" +
              "id = " + id +
                  ", planId = " + planId +
                  ", workOrderId = " + workOrderId +
                  ", pushChannel = " + pushChannel +
                  ", pushTarget = " + pushTarget +
                  ", pushContent = " + pushContent +
                  ", pushStatus = " + pushStatus +
                  ", retryCount = " + retryCount +
                  ", failReason = " + failReason +
                  ", pushTime = " + pushTime +
                  ", createTime = " + createTime +
              "}";
    }

	public String getPushChannelName() {
		return EmergencyPushChannel.getValByKey(getPushChannel());
	}

	public void setPushChannelName(String pushChannelName) {
		this.pushChannelName = pushChannelName;
	}

	public String getPushStatusName() {
		return EmergencyPushStatus.getValByKey(getPushStatus());
	}

	public void setPushStatusName(String pushStatusName) {
		this.pushStatusName = pushStatusName;
	}
}
