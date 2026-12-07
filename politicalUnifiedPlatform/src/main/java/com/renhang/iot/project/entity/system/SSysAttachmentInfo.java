package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 附件信息表
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@TableName("S_SYS_ATTACHMENT_INFO")
public class SSysAttachmentInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键ID
     */
      @TableId(value = "ID", type = IdType.ASSIGN_ID)
    private Long id;

      /**
     * 文件名
     */
      @TableField("FILE_NAME")
    private String fileName;

      /**
     * 文件路径
     */
      @TableField("FILE_PATH")
    private String filePath;

      /**
     * 原文件名
     */
      @TableField("ORIGINAL_NAME")
    private String originalName;

      /**
     * 文件大小（字节）
     */
      @TableField("FILE_SIZE")
    private Long fileSize;

      /**
     * 文件类型
     */
      @TableField("MIME_TYPE")
    private String mimeType;

      /**
     * 业务类型
     */
      @TableField("BIZ_TYPE")
    private String bizType;

      /**
     * 业务ID
     */
      @TableField("BIZ_ID")
    private String bizId;

      /**
     * 上传人
     */
      @TableField("UPLOAD_USER")
    private String uploadUser;

      /**
     * 上传时间
     */
      @TableField("UPLOAD_TIME")
    private Date uploadTime;

      /**
     * 状态：1-正常，0-删除
     */
      @TableField("STATUS")
    private String status;
    
    public Long getId() {
        return id;
    }

      public void setId(Long id) {
          this.id = id;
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
    
    public String getOriginalName() {
        return originalName;
    }

      public void setOriginalName(String originalName) {
          this.originalName = originalName;
      }
    
    public Long getFileSize() {
        return fileSize;
    }

      public void setFileSize(Long fileSize) {
          this.fileSize = fileSize;
      }
    
    public String getMimeType() {
        return mimeType;
    }

      public void setMimeType(String mimeType) {
          this.mimeType = mimeType;
      }
    
    public String getBizType() {
        return bizType;
    }

      public void setBizType(String bizType) {
          this.bizType = bizType;
      }
    
    public String getBizId() {
        return bizId;
    }

      public void setBizId(String bizId) {
          this.bizId = bizId;
      }
    
    public String getUploadUser() {
        return uploadUser;
    }

      public void setUploadUser(String uploadUser) {
          this.uploadUser = uploadUser;
      }
    
    public Date getUploadTime() {
        return uploadTime;
    }

      public void setUploadTime(Date uploadTime) {
          this.uploadTime = uploadTime;
      }
    
    public String getStatus() {
        return status;
    }

      public void setStatus(String status) {
          this.status = status;
      }

    @Override
    public String toString() {
        return "SSysAttachmentInfo{" +
              "id = " + id +
                  ", fileName = " + fileName +
                  ", filePath = " + filePath +
                  ", originalName = " + originalName +
                  ", fileSize = " + fileSize +
                  ", mimeType = " + mimeType +
                  ", bizType = " + bizType +
                  ", bizId = " + bizId +
                  ", uploadUser = " + uploadUser +
                  ", uploadTime = " + uploadTime +
                  ", status = " + status +
              "}";
    }
}
