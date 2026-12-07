package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.DeviceFaultStatus;
import com.renhang.iot.project.entity.enums.DeviceFaultType;
import com.renhang.iot.project.entity.enums.DeviceStatus;
import com.renhang.iot.project.entity.enums.LevelPriorityEnum;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 设备故障记录表
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@TableName("M_DEVICE_FAULT_INFO")
public class MDeviceFaultInfo implements Serializable {

    private static final long serialVersionUID = 1L;
    

    public MDeviceFaultInfo() {
		super();
	}

    public MDeviceFaultInfo(String faultId, String deviceId, String faultType, String faultDesc, String faultLevel, Date occurTime, String status,
			Date createTime) {
		super();
		this.faultId = faultId;
		this.deviceId = deviceId;
		this.faultType = faultType;
		this.faultDesc = faultDesc;
		this.faultLevel = faultLevel;
		this.occurTime = occurTime;
		this.status = status;
		this.createTime = createTime;
	}

	/**
     * 主键
     */
    @TableId(value = "FAULT_ID", type = IdType.INPUT)
    private String faultId;

      /**
     * 设备id
     */
    @TableField("DEVICE_ID")
    private String deviceId;
    @TableField(exist=false)
    private String nickName;
    @TableField(exist=false)
    private String deviceCode;
    @TableField(exist=false)
    private String ipAddress;
    /**
     * 状态：00-在线，01-离线，02-故障，03-维护
     */
    @TableField(exist=false)
    private String deviceStatus;
    @TableField(exist=false)
    private String deviceStatusName;

    /**
     * 故障类型
     */
    @TableField("FAULT_TYPE")
    private String faultType;
    @TableField(exist=false)
    private String faultTypeName;

   /**
     * 故障描述
     */
    @TableField("FAULT_DESC")
    private String faultDesc;

    /**
     * 故障等级：HIGH-高，MEDIUM-中，LOW-低
     */
    @TableField("FAULT_LEVEL")
    private String faultLevel;
    @TableField(exist=false)
    private String faultLevelName;

    /**
     * 故障发生时间
     */
    @TableField("OCCUR_TIME")
    private Date occurTime;

    /**
     * 汇报对象
     */
    @TableField("REPORT_USER_ID")
    private String reportUserId;
    @TableField("report_user_name")
    private String reportUserName;

    /**
     * 汇报时间
     */
    @TableField("REPORT_TIME")
    private Date reportTime;

    /**
     * 处理对象
     */
    @TableField("PROCESS_USER")
    private String processUser;

   /**
     * 处理时间
     */
    @TableField("PROCESS_TIME")
    private Date processTime;

   /**
     * 处理结果
     */
    @TableField("PROCESS_RESULT")
    private String processResult;

   /**
     * 状态：00-已上报，01-处理中，02-已解决
     */
    @TableField("STATUS")
    private String status;
    @TableField(exist=false)
    private String statusName;

      /**
     * 创建时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;
    
    /**
     * 故障照片
     */
    @TableField("photos")
    private String photos;
    /**
     * 关联事件id
     */
    @TableField("event_id")
    private String eventId;
    @TableField(exist=false)
    private MEventInfo eventInfo;
    
    public String getFaultId() {
        return faultId;
    }

    public void setFaultId(String faultId) {
        this.faultId = faultId;
    }
    
    public String getDeviceId() {
        return deviceId;
    }

      public void setDeviceId(String deviceId) {
          this.deviceId = deviceId;
      }
    
    public String getFaultType() {
        return faultType;
    }

      public void setFaultType(String faultType) {
          this.faultType = faultType;
      }
    
    public String getFaultDesc() {
        return faultDesc;
    }

      public void setFaultDesc(String faultDesc) {
          this.faultDesc = faultDesc;
      }
    
    public String getFaultLevel() {
        return faultLevel;
    }

      public void setFaultLevel(String faultLevel) {
          this.faultLevel = faultLevel;
      }
    
    public Date getOccurTime() {
        return occurTime;
    }

      public void setOccurTime(Date occurTime) {
          this.occurTime = occurTime;
      }
    
    public Date getReportTime() {
        return reportTime;
    }

      public void setReportTime(Date reportTime) {
          this.reportTime = reportTime;
      }
    
    public String getProcessUser() {
        return processUser;
    }

      public void setProcessUser(String processUser) {
          this.processUser = processUser;
      }
    
    public Date getProcessTime() {
        return processTime;
    }

      public void setProcessTime(Date processTime) {
          this.processTime = processTime;
      }
    
    public String getProcessResult() {
        return processResult;
    }

      public void setProcessResult(String processResult) {
          this.processResult = processResult;
      }
    
    public String getStatus() {
        return status;
    }

      public void setStatus(String status) {
          this.status = status;
      }
    
    public Date getCreateTime() {
        return createTime;
    }

      public void setCreateTime(Date createTime) {
          this.createTime = createTime;
      }

    @Override
    public String toString() {
        return "MDeviceFaultInfo{" +
              "faultId = " + faultId +
                  ", deviceId = " + deviceId +
                  ", faultType = " + faultType +
                  ", faultDesc = " + faultDesc +
                  ", faultLevel = " + faultLevel +
                  ", occurTime = " + occurTime +
                  ", reportUserId = " + reportUserId +
                  ", reportTime = " + reportTime +
                  ", processUser = " + processUser +
                  ", processTime = " + processTime +
                  ", processResult = " + processResult +
                  ", status = " + status +
                  ", createTime = " + createTime +
              "}";
    }

	public String getFaultLevelName() {
		return LevelPriorityEnum.getValByKey(getFaultLevel());
	}

	public void setFaultLevelName(String faultLevelName) {
		this.faultLevelName = faultLevelName;
	}

	public String getStatusName() {
		return DeviceFaultStatus.getValByKey(getStatus());
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public String getFaultTypeName() {
		return DeviceFaultType.getValByKey(getFaultType());
	}

	public void setFaultTypeName(String faultTypeName) {
		this.faultTypeName = faultTypeName;
	}

	public String getNickName() {
		return nickName;
	}

	public void setNickName(String nickName) {
		this.nickName = nickName;
	}

	public String getDeviceCode() {
		return deviceCode;
	}

	public void setDeviceCode(String deviceCode) {
		this.deviceCode = deviceCode;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getDeviceStatus() {
		return deviceStatus;
	}

	public void setDeviceStatus(String deviceStatus) {
		this.deviceStatus = deviceStatus;
	}

	public String getDeviceStatusName() {
		return DeviceStatus.getValByKey(getDeviceStatus());
	}

	public void setDeviceStatusName(String deviceStatusName) {
		this.deviceStatusName = deviceStatusName;
	}

	public String getPhotos() {
		return photos;
	}

	public void setPhotos(String photos) {
		this.photos = photos;
	}

	public String getReportUserId() {
		return reportUserId;
	}

	public void setReportUserId(String reportUserId) {
		this.reportUserId = reportUserId;
	}

	public String getReportUserName() {
		return reportUserName;
	}

	public void setReportUserName(String reportUserName) {
		this.reportUserName = reportUserName;
	}

	public String getEventId() {
		return eventId;
	}

	public void setEventId(String eventId) {
		this.eventId = eventId;
	}

	public MEventInfo getEventInfo() {
		return eventInfo;
	}

	public void setEventInfo(MEventInfo eventInfo) {
		this.eventInfo = eventInfo;
	}
}
