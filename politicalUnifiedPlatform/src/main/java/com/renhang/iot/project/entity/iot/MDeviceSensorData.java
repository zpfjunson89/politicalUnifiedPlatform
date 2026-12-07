package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.DataTrue;
import com.renhang.iot.project.entity.enums.DataStatus;
import com.renhang.iot.project.entity.enums.DeviceSubType;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 传感器数据表（原始数据层）
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-06-02
 */
@TableName("m_device_sensor_data")
public class MDeviceSensorData implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键
     */
      @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Integer id;

      /**
     * 设备ID（关联m_device_info）
     */
      @TableField("device_id")
    private String deviceId;

      /**
     * 设备编码
     */
      @TableField("device_code")
    private String deviceCode;

      /**
     * 设备名称
     */
      @TableField("device_name")
    private String deviceName;

      /**
     * 传感器类型
     */
    @TableField("sensor_type")
    private String sensorType;
    @TableField(exist=false)
    private String sensorTypeName;

      /**
     * 数据采集时间
     */
      @TableField("data_time")
    private Date dataTime;

      /**
     * 雨量值（mm）
     */
      @TableField("rain_value")
    private BigDecimal rainValue;

      /**
     * 水位/积水深度（米/cm）
     */
      @TableField("water_level")
    private BigDecimal waterLevel;

      /**
     * 水质参数
     */
      @TableField("water_quality")
    private BigDecimal waterQuality;

      /**
     * 流量（m³/s）
     */
      @TableField("flow_rate")
    private BigDecimal flowRate;

      /**
     * 温度（℃）
     */
      @TableField("temperature")
    private BigDecimal temperature;

      /**
     * 湿度（%）
     */
      @TableField("humidity")
    private BigDecimal humidity;

      /**
     * 数据来源：INTERFACE-接口，MANUAL-手工
     */
    @TableField("data_source")
    private String dataSource;

      /**
     * 数据状态：NORMAL-正常，ABNORMAL-异常
     */
    @TableField("data_status")
    private String dataStatus;
    @TableField(exist=false)
    private String dataStatusName;

      /**
     * 是否触发告警：00-否，01-是
     */
    @TableField("is_alert")
    private String isAlert;
    @TableField(exist=false)
    private String isAlertName;

      /**
     * 创建时间
     */
      @TableField("create_time")
    private Date createTime;
    
    public Integer getId() {
        return id;
    }

      public void setId(Integer id) {
          this.id = id;
      }
    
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
    
    public String getSensorType() {
        return sensorType;
    }

      public void setSensorType(String sensorType) {
          this.sensorType = sensorType;
      }
    
    public Date getDataTime() {
        return dataTime;
    }

      public void setDataTime(Date dataTime) {
          this.dataTime = dataTime;
      }
    
    public BigDecimal getRainValue() {
        return rainValue;
    }

      public void setRainValue(BigDecimal rainValue) {
          this.rainValue = rainValue;
      }
    
    public BigDecimal getWaterLevel() {
        return waterLevel;
    }

      public void setWaterLevel(BigDecimal waterLevel) {
          this.waterLevel = waterLevel;
      }
    
    public BigDecimal getWaterQuality() {
        return waterQuality;
    }

      public void setWaterQuality(BigDecimal waterQuality) {
          this.waterQuality = waterQuality;
      }
    
    public BigDecimal getFlowRate() {
        return flowRate;
    }

      public void setFlowRate(BigDecimal flowRate) {
          this.flowRate = flowRate;
      }
    
    public BigDecimal getTemperature() {
        return temperature;
    }

      public void setTemperature(BigDecimal temperature) {
          this.temperature = temperature;
      }
    
    public BigDecimal getHumidity() {
        return humidity;
    }

      public void setHumidity(BigDecimal humidity) {
          this.humidity = humidity;
      }
    
    public String getDataSource() {
        return dataSource;
    }

      public void setDataSource(String dataSource) {
          this.dataSource = dataSource;
      }
    
    public String getDataStatus() {
        return dataStatus;
    }

      public void setDataStatus(String dataStatus) {
          this.dataStatus = dataStatus;
      }
    
    public String getIsAlert() {
        return isAlert;
    }

      public void setIsAlert(String isAlert) {
          this.isAlert = isAlert;
      }
    
    public Date getCreateTime() {
        return createTime;
    }

      public void setCreateTime(Date createTime) {
          this.createTime = createTime;
      }

    @Override
    public String toString() {
        return "MDeviceSensorData{" +
              "id = " + id +
                  ", deviceId = " + deviceId +
                  ", deviceCode = " + deviceCode +
                  ", deviceName = " + deviceName +
                  ", sensorType = " + sensorType +
                  ", dataTime = " + dataTime +
                  ", rainValue = " + rainValue +
                  ", waterLevel = " + waterLevel +
                  ", waterQuality = " + waterQuality +
                  ", flowRate = " + flowRate +
                  ", temperature = " + temperature +
                  ", humidity = " + humidity +
                  ", dataSource = " + dataSource +
                  ", dataStatus = " + dataStatus +
                  ", isAlert = " + isAlert +
                  ", createTime = " + createTime +
              "}";
    }

	public String getSensorTypeName() {
		return DeviceSubType.getValByKey(getSensorType());
	}

	public void setSensorTypeName(String sensorTypeName) {
		this.sensorTypeName = sensorTypeName;
	}

	public String getDataStatusName() {
		return DataStatus.getValByKey(getDataStatus());
	}

	public void setDataStatusName(String dataStatusName) {
		this.dataStatusName = dataStatusName;
	}

	public String getIsAlertName() {
		return DataTrue.getValByKey(getIsAlert());
	}

	public void setIsAlertName(String isAlertName) {
		this.isAlertName = isAlertName;
	}
}
