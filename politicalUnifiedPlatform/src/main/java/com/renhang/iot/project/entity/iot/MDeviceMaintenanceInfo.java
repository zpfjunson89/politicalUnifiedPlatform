package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.DeviceMaintenanceStatus;
import com.renhang.iot.project.entity.enums.DeviceMaintenanceType;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 设备维护记录表
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@TableName("M_DEVICE_MAINTENANCE_INFO")
public class MDeviceMaintenanceInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "MAINTENANCE_ID", type = IdType.INPUT)
    private String maintenanceId;

    @TableField("DEVICE_ID")
    private String deviceId;

   /**
     * 维护类型：DAILY-日常巡检，REPAIR-维修，UPGRADE-升级
     */
    @TableField("MAINTENANCE_TYPE")
    private String maintenanceType;
    @TableField(exist=false)
    private String maintenanceTypeName;
    @TableField("MAINTENANCE_CONTENT")
    private String maintenanceContent;

    @TableField("MAINTENANCE_USER")
    private String maintenanceUser;

    @TableField("MAINTENANCE_DATE")
    private Date maintenanceDate;

      /**
     * 下次维护日期
     */
      @TableField("NEXT_MAINTENANCE_DATE")
    private Date nextMaintenanceDate;

      /**
     * 费用
     */
      @TableField("COST")
    private BigDecimal cost;

   /**
     * 状态：00-待处理，01-处理中，02-已完成
     */
    @TableField("STATUS")
    private String status;
    @TableField(exist=false)
    private String statusName;

    @TableField("CREATE_TIME")
    private Date createTime;

    @TableField("UPDATE_TIME")
    private Date updateTime;

    @TableField("REMARK")
    private String remark;
    
    
    @TableField("fault_id")
    private String faultId;
    
    
    
    public String getMaintenanceId() {
        return maintenanceId;
    }

      public void setMaintenanceId(String maintenanceId) {
          this.maintenanceId = maintenanceId;
      }
    
    public String getDeviceId() {
        return deviceId;
    }

      public void setDeviceId(String deviceId) {
          this.deviceId = deviceId;
      }
    
    public String getMaintenanceType() {
        return maintenanceType;
    }

      public void setMaintenanceType(String maintenanceType) {
          this.maintenanceType = maintenanceType;
      }
    
    public String getMaintenanceContent() {
        return maintenanceContent;
    }

      public void setMaintenanceContent(String maintenanceContent) {
          this.maintenanceContent = maintenanceContent;
      }
    
    public String getMaintenanceUser() {
        return maintenanceUser;
    }

      public void setMaintenanceUser(String maintenanceUser) {
          this.maintenanceUser = maintenanceUser;
      }
    
    public Date getMaintenanceDate() {
        return maintenanceDate;
    }

      public void setMaintenanceDate(Date maintenanceDate) {
          this.maintenanceDate = maintenanceDate;
      }
    
    public Date getNextMaintenanceDate() {
        return nextMaintenanceDate;
    }

    public void setNextMaintenanceDate(Date nextMaintenanceDate) {
        this.nextMaintenanceDate = nextMaintenanceDate;
    }
    
    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
         this.cost = cost;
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
    
    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    
    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return "MDeviceMaintenanceInfo{" +
              "maintenanceId = " + maintenanceId +
                  ", deviceId = " + deviceId +
                  ", maintenanceType = " + maintenanceType +
                  ", maintenanceContent = " + maintenanceContent +
                  ", maintenanceUser = " + maintenanceUser +
                  ", maintenanceDate = " + maintenanceDate +
                  ", nextMaintenanceDate = " + nextMaintenanceDate +
                  ", cost = " + cost +
                  ", status = " + status +
                  ", createTime = " + createTime +
                  ", updateTime = " + updateTime +
                  ", remark = " + remark +
              "}";
    }

	public String getFaultId() {
		return faultId;
	}

	public void setFaultId(String faultId) {
		this.faultId = faultId;
	}

	public String getStatusName() {
		return DeviceMaintenanceStatus.getValByKey(getStatus());
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public String getMaintenanceTypeName() {
		return DeviceMaintenanceType.getValByKey(getMaintenanceType());
	}

	public void setMaintenanceTypeName(String maintenanceTypeName) {
		this.maintenanceTypeName = maintenanceTypeName;
	}
}
