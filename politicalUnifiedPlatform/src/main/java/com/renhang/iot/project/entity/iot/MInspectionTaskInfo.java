package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.InspectionTaskResultEnum;
import com.renhang.iot.project.entity.enums.InspectionTaskStatusEnum;
import com.renhang.iot.project.entity.enums.LevelPriorityEnum;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 巡检任务表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-29
 */
@TableName("m_inspection_task_info")
public class MInspectionTaskInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键
     */
      @TableId(value = "id", type = IdType.INPUT)
    private String id;

      /**
     * 关联计划ID
     */
    @TableField("plan_id")
    private String planId;
    @TableField(exist=false)
    private String planName;

      /**
     * 任务编号
     */
      @TableField("task_no")
    private String taskNo;

      /**
     * 任务名称
     */
      @TableField("task_name")
    private String taskName;

      /**
     * 设备ID
     */
      @TableField("device_id")
    private String deviceId;

      /**
     * 设备名称
     */
      @TableField("device_name")
    private String deviceName;

      /**
     * 设备编码
     */
      @TableField("device_code")
    private String deviceCode;

      /**
     * 位置名称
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
     * 期望完成时间
     */
      @TableField("expect_time")
    private Date expectTime;

      /**
     * 实际完成时间
     */
      @TableField("actual_time")
    private Date actualTime;

      /**
     * 处理人
     */
      @TableField("handler_person_id")
    private String handlerPersonId;
      /**
       * 处理人
       */
        @TableField("handler_person_name")
      private String handlerPersonName;

      /**
     * 处理部门
     */
      @TableField("handler_dept")
    private String handlerDept;

      /**
     * 优先级：1-最高，2-高，3-中，4-低，5-最低
     */
      @TableField("priority")
    private String priority;
      @TableField(exist=false)
      private String priorityName;

    /**
     * 状态：00-待执行，01-执行中，02-已完成，03-超时，04-已取消
     */
    @TableField("status")
    private String status;
    @TableField(exist=false)
    private String statusName;

      /**
     * 巡检结果
     */
    @TableField("inspect_result")
    private String inspectResult;
    @TableField(exist=false)
    private String inspectResultName;
    /**
     * 巡检照片
     */
    @TableField("inspect_photos")
    private String inspectPhotos;
    @TableField(exist=false)
    private List<String> inspectPhotoList;

    /**
     * 关联故障记录ID（关联m_device_fault_info）
     */
    @TableField("fault_id")
    private String faultId;
    @TableField(exist=false)
    private MDeviceFaultInfo deviceFaultInfo;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private Date createTime;

    /**
     * 完成时间
     */
    @TableField("complete_time")
    private Date completeTime;
      
      
    /**
      * 设备ID列表
      */
    @TableField(exist=false)
    private String deviceCodes;
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    
    public String getPlanId() {
        return planId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }
    
    public String getTaskNo() {
        return taskNo;
    }
    public void setTaskNo(String taskNo) {
        this.taskNo = taskNo;
    }
    
    public String getTaskName() {
        return taskName;
    }

      public void setTaskName(String taskName) {
          this.taskName = taskName;
      }
    
    public String getDeviceId() {
        return deviceId;
    }

      public void setDeviceId(String deviceId) {
          this.deviceId = deviceId;
      }
    
    public String getDeviceName() {
        return deviceName;
    }

      public void setDeviceName(String deviceName) {
          this.deviceName = deviceName;
      }
    
    public String getDeviceCode() {
        return deviceCode;
    }

      public void setDeviceCode(String deviceCode) {
          this.deviceCode = deviceCode;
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
    
    public Date getExpectTime() {
        return expectTime;
    }

      public void setExpectTime(Date expectTime) {
          this.expectTime = expectTime;
      }
    
    public Date getActualTime() {
        return actualTime;
    }

      public void setActualTime(Date actualTime) {
          this.actualTime = actualTime;
      }
    
    public String getHandlerDept() {
        return handlerDept;
    }

      public void setHandlerDept(String handlerDept) {
          this.handlerDept = handlerDept;
      }
    
    public String getPriority() {
        return priority;
    }

      public void setPriority(String priority) {
          this.priority = priority;
      }
    
    public String getStatus() {
        return status;
    }

      public void setStatus(String status) {
          this.status = status;
      }
    
    public String getInspectResult() {
        return inspectResult;
    }

      public void setInspectResult(String inspectResult) {
          this.inspectResult = inspectResult;
      }
    
    public String getInspectPhotos() {
        return inspectPhotos;
    }

      public void setInspectPhotos(String inspectPhotos) {
          this.inspectPhotos = inspectPhotos;
      }
    
    public String getFaultId() {
        return faultId;
    }

      public void setFaultId(String faultId) {
          this.faultId = faultId;
      }
    
    public String getRemark() {
        return remark;
    }

      public void setRemark(String remark) {
          this.remark = remark;
      }
    
    public Date getCreateTime() {
        return createTime;
    }

      public void setCreateTime(Date createTime) {
          this.createTime = createTime;
      }
    
    public Date getCompleteTime() {
        return completeTime;
    }

      public void setCompleteTime(Date completeTime) {
          this.completeTime = completeTime;
      }

    @Override
    public String toString() {
        return "MInspectionTaskInfo{" +
              "id = " + id +
                  ", planId = " + planId +
                  ", taskNo = " + taskNo +
                  ", taskName = " + taskName +
                  ", deviceId = " + deviceId +
                  ", deviceName = " + deviceName +
                  ", deviceCode = " + deviceCode +
                  ", locationName = " + locationName +
                  ", longitude = " + longitude +
                  ", latitude = " + latitude +
                  ", expectTime = " + expectTime +
                  ", actualTime = " + actualTime +
                  ", handlerDept = " + handlerDept +
                  ", priority = " + priority +
                  ", status = " + status +
                  ", inspectResult = " + inspectResult +
                  ", inspectPhotos = " + inspectPhotos +
                  ", faultId = " + faultId +
                  ", remark = " + remark +
                  ", createTime = " + createTime +
                  ", completeTime = " + completeTime +
              "}";
    }

	public String getPriorityName() {
		return LevelPriorityEnum.getValByKey(getPriority());
	}

	public void setPriorityName(String priorityName) {
		this.priorityName = priorityName;
	}

	public String getStatusName() {
		return InspectionTaskStatusEnum.getValByKey(getStatus());
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public List<String> getInspectPhotoList() {
		return inspectPhotoList;
	}

	public void setInspectPhotoList(List<String> inspectPhotoList) {
		this.inspectPhotoList = inspectPhotoList;
	}

	public MDeviceFaultInfo getDeviceFaultInfo() {
		return deviceFaultInfo;
	}

	public void setDeviceFaultInfo(MDeviceFaultInfo deviceFaultInfo) {
		this.deviceFaultInfo = deviceFaultInfo;
	}

	public String getHandlerPersonId() {
		return handlerPersonId;
	}

	public void setHandlerPersonId(String handlerPersonId) {
		this.handlerPersonId = handlerPersonId;
	}

	public String getHandlerPersonName() {
		return handlerPersonName;
	}

	public void setHandlerPersonName(String handlerPersonName) {
		this.handlerPersonName = handlerPersonName;
	}

	public String getPlanName() {
		return planName;
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public String getDeviceCodes() {
		return deviceCodes;
	}

	public void setDeviceCodes(String deviceCodes) {
		this.deviceCodes = deviceCodes;
	}

	public String getInspectResultName() {
		return InspectionTaskResultEnum.getValByKey(getInspectResult());
	}

	public void setInspectResultName(String inspectResultName) {
		this.inspectResultName = inspectResultName;
	}
}
