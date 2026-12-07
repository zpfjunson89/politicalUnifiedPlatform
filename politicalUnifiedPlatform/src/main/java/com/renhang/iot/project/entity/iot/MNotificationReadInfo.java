package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 通知阅读记录表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-09-20
 */
@TableName("m_notification_read_info")
public class MNotificationReadInfo implements Serializable {

    private static final long serialVersionUID = 1L;
    
    public MNotificationReadInfo() {
		super();
	}

	public MNotificationReadInfo(Long notificationId, String userId, String userName, String deptId, String deptName,
			Integer isRead, Date readTime, Date createTime, Date updateTime) {
		super();
		this.notificationId = notificationId;
		this.userId = userId;
		this.userName = userName;
		this.deptId = deptId;
		this.deptName = deptName;
		this.isRead = isRead;
		this.readTime = readTime;
		this.createTime = createTime;
		this.updateTime = updateTime;
	}

	@TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("notification_id")
    private Long notificationId;

      /**
     * 用户ID
     */
      @TableField("user_id")
    private String userId;

      /**
     * 用户姓名
     */
      @TableField("user_name")
    private String userName;

      /**
     * 所属部门ID
     */
      @TableField("dept_id")
    private String deptId;

      /**
     * 所属部门名称
     */
      @TableField("dept_name")
    private String deptName;

      /**
     * 是否已读：0-未读，1-已读
     */
      @TableField("is_read")
    private Integer isRead;

      /**
     * 阅读时间
     */
      @TableField("read_time")
    private Date readTime;

    @TableField("create_time")
    private Date createTime;

    @TableField("update_time")
    private Date updateTime;
    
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
    
    public String getUserId() {
        return userId;
    }

      public void setUserId(String userId) {
          this.userId = userId;
      }
    
    public String getUserName() {
        return userName;
    }

      public void setUserName(String userName) {
          this.userName = userName;
      }
    
    public String getDeptId() {
        return deptId;
    }

      public void setDeptId(String deptId) {
          this.deptId = deptId;
      }
    
    public String getDeptName() {
        return deptName;
    }

      public void setDeptName(String deptName) {
          this.deptName = deptName;
      }
    
    public Integer getIsRead() {
        return isRead;
    }

      public void setIsRead(Integer isRead) {
          this.isRead = isRead;
      }
    
    public Date getReadTime() {
        return readTime;
    }

      public void setReadTime(Date readTime) {
          this.readTime = readTime;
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
        return "MNotificationReadInfo{" +
              "id = " + id +
                  ", notificationId = " + notificationId +
                  ", userId = " + userId +
                  ", userName = " + userName +
                  ", deptId = " + deptId +
                  ", deptName = " + deptName +
                  ", isRead = " + isRead +
                  ", readTime = " + readTime +
                  ", createTime = " + createTime +
                  ", updateTime = " + updateTime +
              "}";
    }
}
