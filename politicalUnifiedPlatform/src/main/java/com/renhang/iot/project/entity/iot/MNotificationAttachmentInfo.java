package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 通知附件表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-09-20
 */
@TableName("m_notification_attachment_info")
public class MNotificationAttachmentInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    public MNotificationAttachmentInfo() {
		super();
	}
    
	public MNotificationAttachmentInfo(Long notificationId, String fileName, String filePath, Long fileSize,
			String fileType, Date createTime) {
		super();
		this.notificationId = notificationId;
		this.fileName = fileName;
		this.filePath = filePath;
		this.fileSize = fileSize;
		this.fileType = fileType;
		this.createTime = createTime;
	}

	@TableId(value = "id", type = IdType.AUTO)
    private Long id;

      /**
     * 通知ID
     */
      @TableField("notification_id")
    private Long notificationId;

      /**
     * 文件名
     */
      @TableField("file_name")
    private String fileName;

      /**
     * 文件路径
     */
      @TableField("file_path")
    private String filePath;

      /**
     * 文件大小(字节)
     */
      @TableField("file_size")
    private Long fileSize;

      /**
     * 文件类型
     */
      @TableField("file_type")
    private String fileType;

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
    
    public String getFileName() {
        return fileName;
    }

      public void setFileName(String fileName) {
          this.fileName = fileName;
      }
    
    public String getFilePath() {
        return filePath;
    }

      public void setFilePath(String filePath) {
          this.filePath = filePath;
      }
    
    public Long getFileSize() {
        return fileSize;
    }

      public void setFileSize(Long fileSize) {
          this.fileSize = fileSize;
      }
    
    public String getFileType() {
        return fileType;
    }

      public void setFileType(String fileType) {
          this.fileType = fileType;
      }
    
    public Date getCreateTime() {
        return createTime;
    }

      public void setCreateTime(Date createTime) {
          this.createTime = createTime;
      }

    @Override
    public String toString() {
        return "MNotificationAttachmentInfo{" +
              "id = " + id +
                  ", notificationId = " + notificationId +
                  ", fileName = " + fileName +
                  ", filePath = " + filePath +
                  ", fileSize = " + fileSize +
                  ", fileType = " + fileType +
                  ", createTime = " + createTime +
              "}";
    }
}
