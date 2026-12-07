package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 通知接收范围表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-09-20
 */
@TableName("m_notification_receiver_info")
public class MNotificationReceiverInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    public MNotificationReceiverInfo() {
		super();
	}
    
	public MNotificationReceiverInfo(Long notificationId, Integer receiverType, String receiverId, String receiverName,
			String receiverPath, Integer includeSub, Date createTime) {
		super();
		this.notificationId = notificationId;
		this.receiverType = receiverType;
		this.receiverId = receiverId;
		this.receiverName = receiverName;
		this.receiverPath = receiverPath;
		this.includeSub = includeSub;
		this.createTime = createTime;
	}

	@TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("notification_id")
    private Long notificationId;

      /**
     * 接收类型：1-全部，2-部门，3-角色，4-指定人员
     */
    @TableField("receiver_type")
    private Integer receiverType;

      /**
     * 接收对象ID
     */
    @TableField("receiver_id")
    private String receiverId;

      /**
     * 接收对象名称
     */
    @TableField("receiver_name")
    private String receiverName;

      /**
     * 部门路径
     */
    @TableField("receiver_path")
    private String receiverPath;

      /**
     * 是否包含子部门：0-否，1-是
     */
    @TableField("include_sub")
    private Integer includeSub;

    @TableField("create_time")
    private Date createTime;
    
    public Long getId() {
        return id;
    }

      public void setId(Long id) {
          this.id = id;
      }
    
    public Long getNotificationId() {
        return notificationId;
    }

      public void setNotificationId(Long notificationId) {
          this.notificationId = notificationId;
      }
    
    public Integer getReceiverType() {
        return receiverType;
    }

      public void setReceiverType(Integer receiverType) {
          this.receiverType = receiverType;
      }
    
    public String getReceiverId() {
        return receiverId;
    }

      public void setReceiverId(String receiverId) {
          this.receiverId = receiverId;
      }
    
    public String getReceiverName() {
        return receiverName;
    }

      public void setReceiverName(String receiverName) {
          this.receiverName = receiverName;
      }
    
    public String getReceiverPath() {
        return receiverPath;
    }

      public void setReceiverPath(String receiverPath) {
          this.receiverPath = receiverPath;
      }
    
    public Integer getIncludeSub() {
        return includeSub;
    }

      public void setIncludeSub(Integer includeSub) {
          this.includeSub = includeSub;
      }
    
    public Date getCreateTime() {
        return createTime;
    }

      public void setCreateTime(Date createTime) {
          this.createTime = createTime;
      }

    @Override
    public String toString() {
        return "MNotificationReceiverInfo{" +
              "id = " + id +
                  ", notificationId = " + notificationId +
                  ", receiverType = " + receiverType +
                  ", receiverId = " + receiverId +
                  ", receiverName = " + receiverName +
                  ", receiverPath = " + receiverPath +
                  ", includeSub = " + includeSub +
                  ", createTime = " + createTime +
              "}";
    }
}
