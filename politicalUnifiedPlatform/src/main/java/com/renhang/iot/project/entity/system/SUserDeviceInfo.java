package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@TableName("S_USER_DEVICE_INFO")
public class SUserDeviceInfo implements Serializable {

    public SUserDeviceInfo() {
		super();
	}

	public SUserDeviceInfo(String userId, String deviceCode) {
		super();
		this.userId = userId;
		this.deviceCode = deviceCode;
	}

	private static final long serialVersionUID = 1L;

    @TableId(value = "ID", type = IdType.AUTO)
    private Integer id;

    @TableField("DEVICE_CODE")
    private String deviceCode;

    @TableField("USER_ID")
    private String userId;

    @TableField("TYPE")
    private String type;

    @TableField("SUB_TYPE")
    private String subType;
    
    @TableField(exist=false)
    private String deviceId;
    
    public Integer getId() {
        return id;
    }

      public void setId(Integer id) {
          this.id = id;
      }
    
    public String getDeviceCode() {
        return deviceCode;
    }

      public void setDeviceCode(String deviceCode) {
          this.deviceCode = deviceCode;
      }
    
    public String getUserId() {
        return userId;
    }

      public void setUserId(String userId) {
          this.userId = userId;
      }
    
    public String getType() {
        return type;
    }

      public void setType(String type) {
          this.type = type;
      }
    
    public String getSubType() {
        return subType;
    }

      public void setSubType(String subType) {
          this.subType = subType;
      }

    @Override
    public String toString() {
        return "SUserDeviceInfo{" +
              "id = " + id +
                  ", deviceCode = " + deviceCode +
                  ", userId = " + userId +
                  ", type = " + type +
                  ", subType = " + subType +
              "}";
    }

	public String getDeviceId() {
		return deviceId;
	}

	public void setDeviceId(String deviceId) {
		this.deviceId = deviceId;
	}
}
