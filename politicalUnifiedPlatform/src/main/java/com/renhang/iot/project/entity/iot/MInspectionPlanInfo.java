package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.InspectionPlanCycleTypeEnum;
import com.renhang.iot.project.entity.enums.InspectionPlanStatus;
import com.renhang.iot.project.entity.enums.InspectionPlanTypeEnum;
import com.renhang.iot.project.entity.enums.LevelPriorityEnum;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 巡检计划表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-29
 */
@TableName("m_inspection_plan_info")
public class MInspectionPlanInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键
     */
      @TableId(value = "id", type = IdType.INPUT)
    private String id;

      /**
     * 计划名称
     */
      @TableField("plan_name")
    private String planName;

      /**
     * 计划类型：CYCLE-周期计划，TEMPORARY-临时计划
     */
      @TableField("plan_type")
    private String planType;
      @TableField(exist=false)
      private String planTypeName;

      /**
     * 周期类型：DAY-日，WEEK-周，MONTH-月，YEAR-年
     */
      @TableField("cycle_type")
    private String cycleType;
      @TableField(exist=false)
      private String cycleTypeName;

      /**
     * 周期值（如每2天、每3周）
     */
      @TableField("cycle_value")
    private Integer cycleValue;

      /**
     * 周几执行（1-7，逗号分隔）
     */
      @TableField("week_days")
    private String weekDays;

      /**
     * 每月几号执行（逗号分隔）
     */
      @TableField("month_days")
    private String monthDays;

      /**
     * 计划开始时间
     */
      @TableField("start_date")
    private Date startDate;

      /**
     * 计划结束时间
     */
      @TableField("end_date")
    private Date endDate;

      /**
     * 设备ID列表
     */
      @TableField("device_codes")
    private String deviceCodes;

      public String getDeviceCodes() {
		return deviceCodes;
	}

	public void setDeviceCodes(String deviceCodes) {
		this.deviceCodes = deviceCodes;
	}

	/**
     * 设备类型列表
     */
      @TableField("device_types")
    private String deviceTypes;

      /**
     * 区域ID列表
     */
      @TableField("area_ids")
    private String areaIds;

      /**
     * 负责人
     */
      @TableField("responsible_person_id")
    private String responsiblePersonId;
      @TableField("responsible_person_name")
      private String responsiblePersonName;

      /**
     * 负责部门
     */
      @TableField("responsible_dept")
    private String responsibleDept;

      /**
     * 优先级：1-最高，2-高，3-中，4-低，5-最低
     */
      @TableField("priority")
    private String priority;
      @TableField(exist=false)
      private String priorityName;

      /**
     * 状态：00-启用，01-停用，02-待审批
     */
      @TableField("status")
    private String status;
      @TableField(exist=false)
      private String statusName;

      /**
     * 备注
     */
      @TableField("remark")
    private String remark;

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
       * 期望完成时间
       */
   @TableField(exist=false)
   private Date expectTime;
    
    public String getId() {
        return id;
    }

      public void setId(String id) {
          this.id = id;
      }
    
    public String getPlanName() {
        return planName;
    }

      public void setPlanName(String planName) {
          this.planName = planName;
      }
    
    public String getPlanType() {
        return planType;
    }

      public void setPlanType(String planType) {
          this.planType = planType;
      }
    
    public String getCycleType() {
        return cycleType;
    }

      public void setCycleType(String cycleType) {
          this.cycleType = cycleType;
      }
    
    public Integer getCycleValue() {
        return cycleValue;
    }

      public void setCycleValue(Integer cycleValue) {
          this.cycleValue = cycleValue;
      }
    
    public String getWeekDays() {
        return weekDays;
    }

      public void setWeekDays(String weekDays) {
          this.weekDays = weekDays;
      }
    
    public String getMonthDays() {
        return monthDays;
    }

      public void setMonthDays(String monthDays) {
          this.monthDays = monthDays;
      }
    
    public Date getStartDate() {
        return startDate;
    }

      public void setStartDate(Date startDate) {
          this.startDate = startDate;
      }
    
    public Date getEndDate() {
        return endDate;
    }

      public void setEndDate(Date endDate) {
          this.endDate = endDate;
      }

    
    public String getDeviceTypes() {
        return deviceTypes;
    }

      public void setDeviceTypes(String deviceTypes) {
          this.deviceTypes = deviceTypes;
      }
    
    public String getAreaIds() {
        return areaIds;
    }

      public void setAreaIds(String areaIds) {
          this.areaIds = areaIds;
      }
    

    
    public String getResponsibleDept() {
        return responsibleDept;
    }

      public void setResponsibleDept(String responsibleDept) {
          this.responsibleDept = responsibleDept;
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
    
    public String getRemark() {
        return remark;
    }

      public void setRemark(String remark) {
          this.remark = remark;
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

    @Override
    public String toString() {
        return "MInspectionPlanInfo{" +
              "id = " + id +
                  ", planName = " + planName +
                  ", planType = " + planType +
                  ", cycleType = " + cycleType +
                  ", cycleValue = " + cycleValue +
                  ", weekDays = " + weekDays +
                  ", monthDays = " + monthDays +
                  ", startDate = " + startDate +
                  ", endDate = " + endDate +
                  ", deviceCodes = " + deviceCodes +
                  ", deviceTypes = " + deviceTypes +
                  ", areaIds = " + areaIds +
                  ", responsibleDept = " + responsibleDept +
                  ", priority = " + priority +
                  ", status = " + status +
                  ", remark = " + remark +
                  ", createBy = " + createBy +
                  ", createTime = " + createTime +
                  ", updateBy = " + updateBy +
                  ", updateTime = " + updateTime +
              "}";
    }

	public String getPlanTypeName() {
		return InspectionPlanTypeEnum.getValByKey(getPlanType());
	}

	public void setPlanTypeName(String planTypeName) {
		this.planTypeName = planTypeName;
	}

	public String getCycleTypeName() {
		return InspectionPlanCycleTypeEnum.getValByKey(getCycleType());
	}

	public void setCycleTypeName(String cycleTypeName) {
		this.cycleTypeName = cycleTypeName;
	}

	public String getPriorityName() {
		return LevelPriorityEnum.getValByKey(getPriority());
	}

	public void setPriorityName(String priorityName) {
		this.priorityName = priorityName;
	}

	public String getStatusName() {
		return InspectionPlanStatus.getValByKey(getStatus());
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public String getResponsiblePersonId() {
		return responsiblePersonId;
	}

	public void setResponsiblePersonId(String responsiblePersonId) {
		this.responsiblePersonId = responsiblePersonId;
	}

	public String getResponsiblePersonName() {
		return responsiblePersonName;
	}

	public void setResponsiblePersonName(String responsiblePersonName) {
		this.responsiblePersonName = responsiblePersonName;
	}

	public Date getExpectTime() {
		return expectTime;
	}

	public void setExpectTime(Date expectTime) {
		this.expectTime = expectTime;
	}
}
