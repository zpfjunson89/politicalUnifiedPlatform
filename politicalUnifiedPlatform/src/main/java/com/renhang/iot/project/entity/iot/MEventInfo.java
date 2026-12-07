package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.DeviceSubType;
import com.renhang.iot.project.entity.enums.LevelPriorityEnum;
import com.renhang.iot.project.entity.enums.EventSourceEnum;
import com.renhang.iot.project.entity.enums.EventTypeEnum;
import com.renhang.iot.project.entity.enums.EventStatusEnum;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 事件表（业务抽象层）
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-06-02
 */
@TableName("m_event_info")
public class MEventInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.INPUT)
    private String id;

    /**
     * 事件编号
     */
    @TableField("event_no")
    private String eventNo;

    /**
     * 事件类型
     */
    @TableField("event_type")
    private String eventType;
    @TableField(exist=false)
    private String eventTypeName;

    /**
     * 事件来源：SENSOR-传感器，ALGORITHM-算法，HOTLINE-热线，GRID-网格 DEVICE_STATUS-设备状态  MANUAL-人工
     */
    @TableField("event_source")
    private String eventSource;
    @TableField(exist=false)
    private String eventSourceName;

   /**
     * 事件等级
    */
    @TableField("event_level")
    private String eventLevel;
    @TableField(exist=false)
    private String eventLevelName;

    /**
     * 关联设备ID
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
     * 设备类型
    */
    @TableField("device_type")
    private String deviceType;
    @TableField(exist=false)
    private String deviceTypeName;

    /**
     * 区域ID
     */
    @TableField("area_id")
    private String areaId;

      /**
     * 区域名称
     */
      @TableField("area_name")
    private String areaName;

    /**
     * 事发位置名称
     */
    @TableField("location_name")
    private String locationName;

    /**
     * 经度
     */
    @TableField("longitude")
    private String longitude;

    /**
     * 纬度
     */
    @TableField("latitude")
    private String latitude;

      /**
     * 事件数据（JSON格式）
     */
    @TableField("event_data")
    private String eventData;

    /**
     * 事件描述
     */
    @TableField("event_desc")
    private String eventDesc;

    /**
     * 发生时间
     */
    @TableField("occur_time")
    private Date occurTime;

    /**
     * 事件结束时间（持续告警时更新）
     */
    @TableField("end_time")
    private Date endTime;

    /**
     * 事件期间最大值
     */
    @TableField("max_value")
    private BigDecimal maxValue;

    /**
     * 触发次数
     */
    @TableField("trigger_count")
    private Integer triggerCount;

    /**
     * 触发的规则ID
     */
    @TableField("rule_id")
    private String ruleId;

    /**
     * 触发的规则编码
     */
    @TableField("rule_code")
    private String ruleCode;

    /**
     * 关联工单ID
     */
    @TableField("work_order_id")
    private String workOrderId;

    /**
     * 状态：00-待处理，01-处理中，02-已处理，03-已关闭，04-误报
     */
    @TableField("status")
    private String status;
    @TableField(exist=false)
    private String statusName;

    /**
     * 处理结果
     */
    @TableField("handle_result")
    private String handleResult;

    /**
     * 处理备注
     */
    @TableField("handle_remark")
    private String handleRemark;

      /**
     * 处理时间
     */
    @TableField("handle_time")
    private Date handleTime;

    /**
     * 关闭时间
     */
    @TableField("close_time")
    private Date closeTime;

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
      
      
    @TableField(exist=false)
    private MEventAlertRuleInfo ruleInfo;
    @TableField(exist=false)
    private MWorkOrderInfo workOrderInfo;

    
    public String getId() {
        return id;
    }

      public void setId(String id) {
          this.id = id;
      }
    
    public String getEventNo() {
        return eventNo;
    }

      public void setEventNo(String eventNo) {
          this.eventNo = eventNo;
      }
    
    public String getEventType() {
        return eventType;
    }

      public void setEventType(String eventType) {
          this.eventType = eventType;
      }
    
    public String getEventSource() {
        return eventSource;
    }

      public void setEventSource(String eventSource) {
          this.eventSource = eventSource;
      }
    
    public String getEventLevel() {
        return eventLevel;
    }

      public void setEventLevel(String eventLevel) {
          this.eventLevel = eventLevel;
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
    
    public String getDeviceType() {
        return deviceType;
    }

      public void setDeviceType(String deviceType) {
          this.deviceType = deviceType;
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
    
    public String getLocationName() {
        return locationName;
    }

      public void setLocationName(String locationName) {
          this.locationName = locationName;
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
    
    public String getEventData() {
        return eventData;
    }

      public void setEventData(String eventData) {
          this.eventData = eventData;
      }
    
    public String getEventDesc() {
        return eventDesc;
    }

      public void setEventDesc(String eventDesc) {
          this.eventDesc = eventDesc;
      }
    
    public Date getOccurTime() {
        return occurTime;
    }

      public void setOccurTime(Date occurTime) {
          this.occurTime = occurTime;
      }
    
    public Date getEndTime() {
        return endTime;
    }

      public void setEndTime(Date endTime) {
          this.endTime = endTime;
      }
    
    public BigDecimal getMaxValue() {
        return maxValue;
    }

      public void setMaxValue(BigDecimal maxValue) {
          this.maxValue = maxValue;
      }
    
    public Integer getTriggerCount() {
        return triggerCount;
    }

      public void setTriggerCount(Integer triggerCount) {
          this.triggerCount = triggerCount;
      }
    
    public String getRuleId() {
        return ruleId;
    }

      public void setRuleId(String ruleId) {
          this.ruleId = ruleId;
      }
    
    public String getRuleCode() {
        return ruleCode;
    }

      public void setRuleCode(String ruleCode) {
          this.ruleCode = ruleCode;
      }
    
    public String getWorkOrderId() {
        return workOrderId;
    }

      public void setWorkOrderId(String workOrderId) {
          this.workOrderId = workOrderId;
      }
    
    public String getStatus() {
        return status;
    }

      public void setStatus(String status) {
          this.status = status;
      }
    
    public String getHandleResult() {
        return handleResult;
    }

      public void setHandleResult(String handleResult) {
          this.handleResult = handleResult;
      }
    
    public String getHandleRemark() {
        return handleRemark;
    }

      public void setHandleRemark(String handleRemark) {
          this.handleRemark = handleRemark;
      }
    
    public Date getHandleTime() {
        return handleTime;
    }

      public void setHandleTime(Date handleTime) {
          this.handleTime = handleTime;
      }
    
    public Date getCloseTime() {
        return closeTime;
    }

      public void setCloseTime(Date closeTime) {
          this.closeTime = closeTime;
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
        return "MEventInfo{" +
              "id = " + id +
                  ", eventNo = " + eventNo +
                  ", eventType = " + eventType +
                  ", eventSource = " + eventSource +
                  ", eventLevel = " + eventLevel +
                  ", deviceId = " + deviceId +
                  ", deviceCode = " + deviceCode +
                  ", deviceName = " + deviceName +
                  ", deviceType = " + deviceType +
                  ", areaId = " + areaId +
                  ", areaName = " + areaName +
                  ", locationName = " + locationName +
                  ", longitude = " + longitude +
                  ", latitude = " + latitude +
                  ", eventData = " + eventData +
                  ", eventDesc = " + eventDesc +
                  ", occurTime = " + occurTime +
                  ", endTime = " + endTime +
                  ", maxValue = " + maxValue +
                  ", triggerCount = " + triggerCount +
                  ", ruleId = " + ruleId +
                  ", ruleCode = " + ruleCode +
                  ", workOrderId = " + workOrderId +
                  ", status = " + status +
                  ", handleResult = " + handleResult +
                  ", handleRemark = " + handleRemark +
                  ", handleTime = " + handleTime +
                  ", closeTime = " + closeTime +
                  ", createTime = " + createTime +
                  ", updateTime = " + updateTime +
              "}";
    }

	public String getEventTypeName() {
		return EventTypeEnum.getValByKey(getEventType());
	}

	public void setEventTypeName(String eventTypeName) {
		this.eventTypeName = eventTypeName;
	}

	public String getEventSourceName() {
		return EventSourceEnum.getValByKey(getEventSource());
	}

	public void setEventSourceName(String eventSourceName) {
		this.eventSourceName = eventSourceName;
	}

	public String getEventLevelName() {
		return LevelPriorityEnum.getValByKey(getEventLevel());
	}

	public void setEventLevelName(String eventLevelName) {
		this.eventLevelName = eventLevelName;
	}

	public String getDeviceTypeName() {
		return DeviceSubType.getValByKey(getDeviceType());
	}

	public void setDeviceTypeName(String deviceTypeName) {
		this.deviceTypeName = deviceTypeName;
	}

	public String getStatusName() {
		return EventStatusEnum.getValByKey(getStatus());
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public MEventAlertRuleInfo getRuleInfo() {
		return ruleInfo;
	}

	public void setRuleInfo(MEventAlertRuleInfo ruleInfo) {
		this.ruleInfo = ruleInfo;
	}

	public MWorkOrderInfo getWorkOrderInfo() {
		return workOrderInfo;
	}

	public void setWorkOrderInfo(MWorkOrderInfo workOrderInfo) {
		this.workOrderInfo = workOrderInfo;
	}

}
