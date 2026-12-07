package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.LevelPriorityEnum;
import com.renhang.iot.project.entity.enums.EventSourceEnum;
import com.renhang.iot.project.entity.enums.EventTypeEnum;
import com.renhang.iot.project.entity.enums.WorkOrderStatusEnum;
import com.renhang.iot.project.entity.enums.WorkOrderTypeEnum;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 工单主表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-28
 */
@TableName("m_work_order_info")
public class MWorkOrderInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键
     */
    @TableId(value = "id", type = IdType.INPUT)
    private String id;

     /**
     * 工单编号（如：GD-20240528-0001）
     */
    @TableField("order_no")
    private String orderNo;

    /**
     * 工单名称
     */
    @TableField("order_name")
    private String orderName;

    /**
     * 工单类型：EMERGENCY-应急，ROUTINE-日常，REPAIR-维修，INSPECTION-巡检
     */
    @TableField("order_type")
    private String orderType;
    @TableField(exist=false)
    private String orderTypeName;

    /**
     * 来源类型：ALGORITHM-算法，MANUAL-人工，HOTLINE-热线，GRID-网格，SENSOR-传感器
     */
    @TableField("source_type")
    private String sourceType;
    @TableField(exist=false)
    private String sourceTypeName;
    /**
     * 来源ID
     */
    @TableField("source_id")
    private String sourceId;

    /**
     * 关联预案ID
     */
    @TableField("plan_id")
    private String planId;
      

   /**
    * 事件类型
    */
    @TableField("event_type")
    private String eventType;
    @TableField(exist=false)
    private String eventTypeName;

   /**
    * 应急等级：RED-红色，ORANGE-橙色，YELLOW-黄色，BLUE-蓝色
    */
    @TableField("emergency_level")
    private String emergencyLevel;
    @TableField(exist=false)
    private String emergencyLevelName;

    /**
     * 优先级：1-最高，2-高，3-中，4-低，5-最低
     */
    @TableField("priority")
    private String priority;
    @TableField(exist=false)
    private String priorityName;

    /**
     * 工单描述
     */
    @TableField("description")
    private String description;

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
     * 状态：00-待派单，01-待接单，02-处置中，03-待核查，08-已结案，09-已撤销
     */
    @TableField("status")
    private String status;
    @TableField(exist=false)
    private String statusName;

      /**
     * 处理部门
     */
    @TableField("handler_department")
    private String handlerDepartment;

    /**
     * 处理人
     */
    @TableField("handler_person_name")
    private String handlerPersonName;
    @TableField("handler_person_id")
    private String handlerPersonId;

      /**
     * 处理人联系电话
     */
      @TableField("handler_phone")
    private String handlerPhone;

      /**
     * 期望完成时间
     */
      @TableField("expect_handle_time")
    private Date expectHandleTime;

    /**
     * 实际完成时间
     */
    @TableField("actual_handle_time")
    private Date actualHandleTime;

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
     * 结案时间
     */
    @TableField("close_time")
    private Date closeTime;

    /**
     * 结案备注
     */
      @TableField("close_remark")
    private String closeRemark;

    /**
     * 创建人
     */
    @TableField("create_by")
    private String createBy;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private Date createTime;

      /**
     * 更新人
     */
    @TableField("update_by")
    private String updateBy;

      /**
     * 更新时间
     */
      @TableField("update_time")
    private Date updateTime;
      
      /**
       * 基本信息签名数据
       */
    @TableField("sign_data_content")
    private String signDataContent;
    
    /**
     * 运维照片
     */
    @TableField("handle_photos")
    private String handlePhotos;
   

	/**
       * 工单处理流程
       */
    @TableField(exist=false)
    private List<MWorkOrderProcessRecord> processList;
    /**
     * 预案
     */
    @TableField(exist=false)
    private MEmergencyPlanInfo planInfo;
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    
    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }
    
    public String getOrderName() {
        return orderName;
    }

      public void setOrderName(String orderName) {
          this.orderName = orderName;
      }
    
    public String getOrderType() {
        return orderType;
    }

      public void setOrderType(String orderType) {
          this.orderType = orderType;
      }
    
    public String getSourceType() {
        return sourceType;
    }

      public void setSourceType(String sourceType) {
          this.sourceType = sourceType;
      }
    
    public String getSourceId() {
        return sourceId;
    }

      public void setSourceId(String sourceId) {
          this.sourceId = sourceId;
      }
    
    public String getPlanId() {
        return planId;
    }

      public void setPlanId(String planId) {
          this.planId = planId;
      }
    
    public String getEventType() {
        return eventType;
    }

      public void setEventType(String eventType) {
          this.eventType = eventType;
      }
    
    public String getEmergencyLevel() {
        return emergencyLevel;
    }

      public void setEmergencyLevel(String emergencyLevel) {
          this.emergencyLevel = emergencyLevel;
      }
    
    public String getPriority() {
        return priority;
    }

      public void setPriority(String priority) {
          this.priority = priority;
      }
    
    public String getDescription() {
        return description;
    }

      public void setDescription(String description) {
          this.description = description;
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
    
    public String getStatus() {
        return status;
    }

      public void setStatus(String status) {
          this.status = status;
      }
    
    public String getHandlerDepartment() {
        return handlerDepartment;
    }

      public void setHandlerDepartment(String handlerDepartment) {
          this.handlerDepartment = handlerDepartment;
      }

    
    public String getHandlerPhone() {
        return handlerPhone;
    }

      public void setHandlerPhone(String handlerPhone) {
          this.handlerPhone = handlerPhone;
      }
    
    public Date getExpectHandleTime() {
        return expectHandleTime;
    }

      public void setExpectHandleTime(Date expectHandleTime) {
          this.expectHandleTime = expectHandleTime;
      }
    
    public Date getActualHandleTime() {
        return actualHandleTime;
    }

      public void setActualHandleTime(Date actualHandleTime) {
          this.actualHandleTime = actualHandleTime;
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
    
    public Date getCloseTime() {
        return closeTime;
    }

      public void setCloseTime(Date closeTime) {
          this.closeTime = closeTime;
      }
    
    public String getCloseRemark() {
        return closeRemark;
    }

      public void setCloseRemark(String closeRemark) {
          this.closeRemark = closeRemark;
      }
    
    public String getCreateBy() {
        return createBy;
    }

      public void setCreateBy(String createBy) {
          this.createBy = createBy;
      }
    
    public Date getCreateTime() {
        return createTime;
    }

      public void setCreateTime(Date createTime) {
          this.createTime = createTime;
      }
    
    public String getUpdateBy() {
        return updateBy;
    }

      public void setUpdateBy(String updateBy) {
          this.updateBy = updateBy;
      }
    
    public Date getUpdateTime() {
        return updateTime;
    }

      public void setUpdateTime(Date updateTime) {
          this.updateTime = updateTime;
      }
      public String getSignDataContent() {
  		return signDataContent;
  	}

  	public void setSignDataContent(String signDataContent) {
  		this.signDataContent = signDataContent;
  	}
    @Override
    public String toString() {
        return "MWorkOrderInfo{" +
              "id = " + id +
                  ", orderNo = " + orderNo +
                  ", orderName = " + orderName +
                  ", orderType = " + orderType +
                  ", sourceType = " + sourceType +
                  ", sourceId = " + sourceId +
                  ", planId = " + planId +
                  ", eventType = " + eventType +
                  ", emergencyLevel = " + emergencyLevel +
                  ", priority = " + priority +
                  ", description = " + description +
                  ", locationName = " + locationName +
                  ", longitude = " + longitude +
                  ", latitude = " + latitude +
                  ", status = " + status +
                  ", handlerDepartment = " + handlerDepartment +
                  ", handlerPhone = " + handlerPhone +
                  ", expectHandleTime = " + expectHandleTime +
                  ", actualHandleTime = " + actualHandleTime +
                  ", handleResult = " + handleResult +
                  ", handleRemark = " + handleRemark +
                  ", closeTime = " + closeTime +
                  ", closeRemark = " + closeRemark +
                  ", createBy = " + createBy +
                  ", createTime = " + createTime +
                  ", updateBy = " + updateBy +
                  ", updateTime = " + updateTime +
              "}";
    }

	public String getOrderTypeName() {
		return WorkOrderTypeEnum.getValByKey(getOrderType());
	}

	public void setOrderTypeName(String orderTypeName) {
		this.orderTypeName = orderTypeName;
	}

	public String getSourceTypeName() {
		return EventSourceEnum.getValByKey(getSourceType());
	}

	public void setSourceTypeName(String sourceTypeName) {
		this.sourceTypeName = sourceTypeName;
	}

	public String getEventTypeName() {
		return EventTypeEnum.getValByKey(getEventType());
	}

	public void setEventTypeName(String eventTypeName) {
		this.eventTypeName = eventTypeName;
	}

	public String getEmergencyLevelName() {
		return LevelPriorityEnum.getValByKey(getEmergencyLevel());
	}

	public void setEmergencyLevelName(String emergencyLevelName) {
		this.emergencyLevelName = emergencyLevelName;
	}

	public String getPriorityName() {
		return LevelPriorityEnum.getValByKey(getPriority());
	}

	public void setPriorityName(String priorityName) {
		this.priorityName = priorityName;
	}

	public String getStatusName() {
		return WorkOrderStatusEnum.getValByKey(getStatus());
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public List<MWorkOrderProcessRecord> getProcessList() {
		return processList;
	}

	public void setProcessList(List<MWorkOrderProcessRecord> processList) {
		this.processList = processList;
	}

	public MEmergencyPlanInfo getPlanInfo() {
		return planInfo;
	}

	public void setPlanInfo(MEmergencyPlanInfo planInfo) {
		this.planInfo = planInfo;
	}

	public String getHandlerPersonName() {
		return handlerPersonName;
	}

	public void setHandlerPersonName(String handlerPersonName) {
		this.handlerPersonName = handlerPersonName;
	}

	public String getHandlerPersonId() {
		return handlerPersonId;
	}

	public void setHandlerPersonId(String handlerPersonId) {
		this.handlerPersonId = handlerPersonId;
	}

	public String getHandlePhotos() {
		return handlePhotos;
	}

	public void setHandlePhotos(String handlePhotos) {
		this.handlePhotos = handlePhotos;
	}

}
