package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.DeviceStatus;
import com.renhang.iot.project.entity.enums.DeviceSubType;
import com.renhang.iot.project.entity.enums.DeviceType;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

/**
 * <p>
 * 设备基础信息表
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@TableName("m_device_info")
public class MDeviceInfo implements Serializable {

    private static final long serialVersionUID = 1L;
    

    public MDeviceInfo() {
		super();
	}
    
	public MDeviceInfo(String deviceId, String deviceCode, String deviceName, String nickName, String deviceType,
			String deviceStatus, String longitude, String latitude, String ipAddress, Integer signalStrength,
			String managementUnit, String brand, String model, String serialNumber, String installLocation,
			Date installDate, String parentDeviceId, String orgCode, Date createTime, Date updateTime, String remark,
			String areaId) {
		super();
		this.deviceId = deviceId;
		this.deviceCode = deviceCode;
		this.deviceName = deviceName;
		this.nickName = nickName;
		this.deviceType = deviceType;
		this.deviceStatus = deviceStatus;
		this.longitude = longitude;
		this.latitude = latitude;
		this.ipAddress = ipAddress;
		this.signalStrength = signalStrength;
		this.managementUnit = managementUnit;
		this.brand = brand;
		this.model = model;
		this.serialNumber = serialNumber;
		this.installLocation = installLocation;
		this.installDate = installDate;
		this.parentDeviceId = parentDeviceId;
		this.orgCode = orgCode;
		this.createTime = createTime;
		this.updateTime = updateTime;
		this.remark = remark;
		this.areaId = areaId;
	}

	@TableId(value = "DEVICE_ID", type = IdType.ASSIGN_ID)
    private String deviceId;

    @TableField("DEVICE_CODE")
    private String deviceCode;

    @TableField("DEVICE_NAME")
    private String deviceName;

    @TableField("NICK_NAME")
    private String nickName;

      /**
     * 设备类型：球机、枪机、水位计、雨量计等
     */
    @TableField("DEVICE_TYPE")
    private String deviceType;
    @TableField(exist=false)
    private String deviceTypeName;
    
    
    /**
     * 设备类型：球机、枪机、水位计、雨量计等
     */
    @TableField("DEVICE_SUB_TYPE")
    private String deviceSubType;
    @TableField(exist=false)
    private String deviceSubTypeName;

      /**
     * 状态：00-在线，01-离线，02-故障，03-维护，04-告警
     */
    @TableField("DEVICE_STATUS")
    private String deviceStatus;
    @TableField(exist=false)
    private String deviceStatusName;

      /**
     * 经度
     */
      @TableField("LONGITUDE")
    private String longitude;

      /**
     * 纬度
     */
      @TableField("LATITUDE")
    private String latitude;

      /**
     * IP地址
     */
      @TableField("IP_ADDRESS")
    private String ipAddress;

      /**
     * 信号强度
     */
      @TableField("SIGNAL_STRENGTH")
    private Integer signalStrength;

      /**
     * 管理单位
     */
      @TableField("MANAGEMENT_UNIT")
    private String managementUnit;

      /**
     * 签名数据
     */
      @TableField("SIGN_DATA_CONTENT")
    private String signDataContent;

      /**
     * 品牌
     */
      @TableField("BRAND")
    private String brand;

      /**
     * 型号
     */
      @TableField("MODEL")
    private String model;

      /**
     * 序列号
     */
      @TableField("SERIAL_NUMBER")
    private String serialNumber;

      /**
     * 安装位置
     */
      @TableField("INSTALL_LOCATION")
    private String installLocation;

      /**
     * 安装日期
     */
      @TableField("INSTALL_DATE")
    private Date installDate;

      /**
     * 父设备ID
     */
      @TableField("PARENT_DEVICE_ID")
    private String parentDeviceId;

      /**
     * 所属部门编码
     */
    @TableField("ORG_CODE")
    private String orgCode;
    @TableField(exist=false)
    private String orgName;
    

    @TableField("CREATE_TIME")
    private Date createTime;

    @TableField("UPDATE_TIME")
    private Date updateTime;

    @TableField("REMARK")
    private String remark;
    
    /**
     * 所属区域
     */
    @TableField("area_id")
    private String areaId;
    @TableField(exist=false)
    private String areaName;
      
    
    @TableField(exist=false)
    private List<MDeviceMaintenanceInfo> mList;
    @TableField(exist=false)
    private List<MDeviceFaultInfo> dFList;
    
    
    @TableField(exist=false)
    private String playUrl;
    
    public String getDeviceId() {
        return deviceId;
    }

      public void setDeviceId(String deviceId) {
          this.deviceId = deviceId;
      }
    
    public String getDeviceCode() {
        return deviceCode;
    }

      public void setDeviceCode(String deviceCode) {
          this.deviceCode = deviceCode;
      }
    
    public String getDeviceName() {
        return deviceName;
    }

      public void setDeviceName(String deviceName) {
          this.deviceName = deviceName;
      }
    
    public String getNickName() {
        return nickName;
    }

      public void setNickName(String nickName) {
          this.nickName = nickName;
      }
    
    public String getDeviceType() {
        return deviceType;
    }

      public void setDeviceType(String deviceType) {
          this.deviceType = deviceType;
      }
    
    public String getDeviceStatus() {
        return deviceStatus;
    }

      public void setDeviceStatus(String deviceStatus) {
          this.deviceStatus = deviceStatus;
      }
    
    public String getLongitude() {
        return longitude;
    }

      public void setLongitude(String longitude) {
          this.longitude = longitude;
      }
    
    public String getLatitude() {
        return latitude;
    }

      public void setLatitude(String latitude) {
          this.latitude = latitude;
      }
    
    public String getIpAddress() {
    	if(StringUtils.isNoneEmpty(ipAddress)) {
    		
    	}
        return ipAddress;
    }

      public void setIpAddress(String ipAddress) {
          this.ipAddress = ipAddress;
      }
    
    public Integer getSignalStrength() {
        return signalStrength;
    }

      public void setSignalStrength(Integer signalStrength) {
          this.signalStrength = signalStrength;
      }
    
    public String getManagementUnit() {
        return managementUnit;
    }

      public void setManagementUnit(String managementUnit) {
          this.managementUnit = managementUnit;
      }
    
    public String getSignDataContent() {
        return signDataContent;
    }

      public void setSignDataContent(String signDataContent) {
          this.signDataContent = signDataContent;
      }
    
    public String getBrand() {
        return brand;
    }

      public void setBrand(String brand) {
          this.brand = brand;
      }
    
    public String getModel() {
        return model;
    }

      public void setModel(String model) {
          this.model = model;
      }
    
    public String getSerialNumber() {
        return serialNumber;
    }

      public void setSerialNumber(String serialNumber) {
          this.serialNumber = serialNumber;
      }
    
    public String getInstallLocation() {
        return installLocation;
    }

      public void setInstallLocation(String installLocation) {
          this.installLocation = installLocation;
      }
    
    public Date getInstallDate() {
        return installDate;
    }

      public void setInstallDate(Date installDate) {
          this.installDate = installDate;
      }
    
    public String getParentDeviceId() {
        return parentDeviceId;
    }

      public void setParentDeviceId(String parentDeviceId) {
          this.parentDeviceId = parentDeviceId;
      }
    
    public String getOrgCode() {
        return orgCode;
    }

      public void setOrgCode(String orgCode) {
          this.orgCode = orgCode;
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
        return "MDeviceInfo{" +
              "deviceId = " + deviceId +
                  ", deviceCode = " + deviceCode +
                  ", deviceName = " + deviceName +
                  ", nickName = " + nickName +
                  ", deviceType = " + deviceType +
                  ", deviceStatus = " + deviceStatus +
                  ", longitude = " + longitude +
                  ", latitude = " + latitude +
                  ", ipAddress = " + ipAddress +
                  ", signalStrength = " + signalStrength +
                  ", managementUnit = " + managementUnit +
                  ", signDataContent = " + signDataContent +
                  ", brand = " + brand +
                  ", model = " + model +
                  ", serialNumber = " + serialNumber +
                  ", installLocation = " + installLocation +
                  ", installDate = " + installDate +
                  ", parentDeviceId = " + parentDeviceId +
                  ", orgCode = " + orgCode +
                  ", createTime = " + createTime +
                  ", updateTime = " + updateTime +
                  ", remark = " + remark +
              "}";
    }

	public List<MDeviceMaintenanceInfo> getmList() {
		return mList;
	}

	public void setmList(List<MDeviceMaintenanceInfo> mList) {
		this.mList = mList;
	}

	public List<MDeviceFaultInfo> getdFList() {
		return dFList;
	}

	public void setdFList(List<MDeviceFaultInfo> dFList) {
		this.dFList = dFList;
	}

	public String getAreaId() {
		return areaId;
	}

	public void setAreaId(String areaId) {
		this.areaId = areaId;
	}

	public String getAreaName() {
		return areaName;
	}

	public void setAreaName(String areaName) {
		this.areaName = areaName;
	}

	public String getDeviceStatusName() {
		return DeviceStatus.getValByKey(getDeviceStatus());
	}

	public void setDeviceStatusName(String deviceStatusName) {
		this.deviceStatusName = deviceStatusName;
	}

	public String getDeviceTypeName() {
		return DeviceType.getValByKey(getDeviceType());
	}

	public void setDeviceTypeName(String deviceTypeName) {
		this.deviceTypeName = deviceTypeName;
	}

	public String getOrgName() {
		return orgName;
	}

	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}

	public String getDeviceSubType() {
		return deviceSubType;
	}

	public void setDeviceSubType(String deviceSubType) {
		this.deviceSubType = deviceSubType;
	}

	public String getDeviceSubTypeName() {
		return DeviceSubType.getValByKey(getDeviceSubType());
	}

	public void setDeviceSubTypeName(String deviceSubTypeName) {
		this.deviceSubTypeName = deviceSubTypeName;
	}

	public String getPlayUrl() {
		return playUrl;
	}

	public void setPlayUrl(String playUrl) {
		this.playUrl = playUrl;
	}
}
