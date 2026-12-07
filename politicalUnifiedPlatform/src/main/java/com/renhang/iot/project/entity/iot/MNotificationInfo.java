package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.DataTrue;
import com.renhang.iot.project.entity.enums.LevelPriorityEnum;
import com.renhang.iot.project.entity.enums.NotifyReadStatusEnum;
import com.renhang.iot.project.entity.enums.NotifyStatusEnum;
import com.renhang.iot.project.entity.enums.NotifyTypeEnum;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 通知信息表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-09-20
 */
@TableName("m_notification_info")
public class MNotificationInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    public MNotificationInfo() {
		super();
	}

	public MNotificationInfo(String title, String content, Integer notifyType, Integer priority, String senderId,
			String senderName, Date sendTime, Date expireTime, Integer status, String isDeleted, Date createTime,
			Date updateTime) {
		super();
		this.title = title;
		this.content = content;
		this.notifyType = notifyType;
		this.priority = priority;
		this.senderId = senderId;
		this.senderName = senderName;
		this.sendTime = sendTime;
		this.expireTime = expireTime;
		this.status = status;
		this.isDeleted = isDeleted;
		this.createTime = createTime;
		this.updateTime = updateTime;
	}

	/**
     * 通知ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 通知标题
     */
    @TableField("title")
    private String title;

      /**
     * 通知内容
     */
      @TableField("content")
    private String content;

      /**
     * 通知类型：1-普通，2-重要，3-紧急
     */
    @TableField("notify_type")
    private Integer notifyType;
    @TableField(exist = false)
    private String notifyTypeName;

    /**
     * 优先级：1-低，2-中，3-高
     */
    @TableField("priority")
    private Integer priority;
    @TableField(exist = false)
    private String priorityName;

      /**
     * 发送者ID
     */
      @TableField("sender_id")
    private String senderId;

      /**
     * 发送者姓名
     */
      @TableField("sender_name")
    private String senderName;

      /**
     * 发送时间
     */
      @TableField("send_time")
    private Date sendTime;

      /**
     * 过期时间
     */
      @TableField("expire_time")
    private Date expireTime;

      /**
     * 状态：0-草稿，1-已发送，2-已撤回
     */
    @TableField("status")
    private Integer status;
    @TableField(exist = false)
    private String statusName;

      /**
     * 是否删除：0-否，1-是
     */
    @TableField("is_deleted")
    private String isDeleted;
    @TableField(exist = false)
    private String isDeletedName;

      /**
     * 创建时间
     */
      @TableField("create_time")
    private Date createTime;

      /**
     * 更新时间
     */
    @TableField("update_time")
    private Date updateTime;
      
      
      
   // ========== 非数据库字段 ==========

      @TableField(exist = false)
      private List<MNotificationAttachmentInfo> attachmentList;

      @TableField(exist = false)
      private List<MNotificationReceiverInfo> receiverList;

      @TableField(exist = false)
      private Integer isRead;
      @TableField(exist = false)
      private String isReadName;

      @TableField(exist = false)
      private Integer totalCount;

      @TableField(exist = false)
      private Integer readCount;

      
      
      
    
    public Long getId() {
        return id;
    }

      public void setId(Long id) {
          this.id = id;
      }
    
    public String getTitle() {
        return title;
    }

      public void setTitle(String title) {
          this.title = title;
      }
    
    public String getContent() {
        return content;
    }

      public void setContent(String content) {
          this.content = content;
      }
    
    public Integer getNotifyType() {
        return notifyType;
    }

      public void setNotifyType(Integer notifyType) {
          this.notifyType = notifyType;
      }
    
    public Integer getPriority() {
        return priority;
    }

      public void setPriority(Integer priority) {
          this.priority = priority;
      }
    
    public String getSenderId() {
        return senderId;
    }

      public void setSenderId(String senderId) {
          this.senderId = senderId;
      }
    
    public String getSenderName() {
        return senderName;
    }

      public void setSenderName(String senderName) {
          this.senderName = senderName;
      }
    
    public Date getSendTime() {
        return sendTime;
    }

      public void setSendTime(Date sendTime) {
          this.sendTime = sendTime;
      }
    
    public Date getExpireTime() {
        return expireTime;
    }

      public void setExpireTime(Date expireTime) {
          this.expireTime = expireTime;
      }
    
    public Integer getStatus() {
        return status;
    }

      public void setStatus(Integer status) {
          this.status = status;
      }
    
    public String getIsDeleted() {
        return isDeleted;
    }

      public void setIsDeleted(String isDeleted) {
          this.isDeleted = isDeleted;
      }
    
    public Date getCreateTime() {
        return createTime;
    }

      public void setCreateTime(Date createTime) {
          this.createTime = createTime;
      }
    
    public Date getUpdateTime() {
        return updateTime;
    }

      public void setUpdateTime(Date updateTime) {
          this.updateTime = updateTime;
      }

    @Override
    public String toString() {
        return "MNotificationInfo{" +
              "id = " + id +
                  ", title = " + title +
                  ", content = " + content +
                  ", notifyType = " + notifyType +
                  ", priority = " + priority +
                  ", senderId = " + senderId +
                  ", senderName = " + senderName +
                  ", sendTime = " + sendTime +
                  ", expireTime = " + expireTime +
                  ", status = " + status +
                  ", isDeleted = " + isDeleted +
                  ", createTime = " + createTime +
                  ", updateTime = " + updateTime +
              "}";
    }

	public List<MNotificationAttachmentInfo> getAttachmentList() {
		return attachmentList;
	}

	public void setAttachmentList(List<MNotificationAttachmentInfo> attachmentList) {
		this.attachmentList = attachmentList;
	}

	public List<MNotificationReceiverInfo> getReceiverList() {
		return receiverList;
	}

	public void setReceiverList(List<MNotificationReceiverInfo> receiverList) {
		this.receiverList = receiverList;
	}

	public Integer getIsRead() {
		return isRead;
	}

	public void setIsRead(Integer isRead) {
		this.isRead = isRead;
	}

	public Integer getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(Integer totalCount) {
		this.totalCount = totalCount;
	}

	public Integer getReadCount() {
		return readCount;
	}

	public void setReadCount(Integer readCount) {
		this.readCount = readCount;
	}

	public String getNotifyTypeName() {
		return NotifyTypeEnum.getValByKey(getNotifyType()+"");
	}

	public void setNotifyTypeName(String notifyTypeName) {
		this.notifyTypeName = notifyTypeName;
	}

	public String getIsReadName() {
		return NotifyReadStatusEnum.getValByKey(getIsRead()+"");
	}

	public void setIsReadName(String isReadName) {
		this.isReadName = isReadName;
	}

	public String getPriorityName() {
		return LevelPriorityEnum.getValByKey(getPriority()+"");
	}

	public void setPriorityName(String priorityName) {
		this.priorityName = priorityName;
	}

	public String getStatusName() {
		return NotifyStatusEnum.getValByKey(getStatus()+"");
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public String getIsDeletedName() {
		return DataTrue.getValByKey(getIsDeleted());
	}

	public void setIsDeletedName(String isDeletedName) {
		this.isDeletedName = isDeletedName;
	}
}
