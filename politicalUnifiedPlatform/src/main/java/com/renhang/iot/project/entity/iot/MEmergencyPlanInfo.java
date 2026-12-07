package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import com.renhang.iot.project.entity.enums.EmergencyPlanStatus;
import com.renhang.iot.project.entity.enums.EmergencyPlanType;
import com.renhang.iot.project.entity.enums.LevelPriorityEnum;
import com.renhang.iot.project.entity.vo.EmergencyPlanTriggerRuleVo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
@TableName("m_emergency_plan_info")
public class MEmergencyPlanInfo implements Serializable {

    private static final long serialVersionUID = 1L;
    

    public MEmergencyPlanInfo() {
		super();
	}
    

	public MEmergencyPlanInfo(String id, String planCode, String planName, String planType, String emergencyLevel,
			String description, String responsibleDepartment, String responsiblePerson, String contactPhone,
			String steps,  String createBy, Date createTime) {
		super();
		this.id = id;
		this.planCode = planCode;
		this.planName = planName;
		this.planType = planType;
		this.emergencyLevel = emergencyLevel;
		this.description = description;
		this.responsibleDepartment = responsibleDepartment;
		this.responsiblePerson = responsiblePerson;
		this.contactPhone = contactPhone;
		this.steps = steps;
		this.createBy = createBy;
		this.createTime = createTime;
	}


	@TableId(value = "id", type = IdType.INPUT)
    private String id;

    @TableField("plan_code")
    private String planCode;

    @TableField("plan_name")
    private String planName;

    @TableField("plan_type")
    private String planType;
    @TableField(exist=false)
    private String planTypeName;
    

    @TableField("emergency_level")
    private String emergencyLevel;
    @TableField(exist=false)
    private String emergencyLevelName;

    @TableField("description")
    private String description;

    @TableField("responsible_department")
    private String responsibleDepartment;

    @TableField("responsible_person")
    private String responsiblePerson;

    @TableField("contact_phone")
    private String contactPhone;

    @TableField("steps")
    private String steps;


    @TableField("status")
    private String status;
    @TableField(exist=false)
    private String statusName;

    @Version
    @TableField("version")
    private Integer version;

    @TableField("create_by")
    private String createBy;

    @TableField("create_time")
    private Date createTime;

    @TableField("update_by")
    private String updateBy;

    @TableField("update_time")
    private Date updateTime;
    
    @TableField(exist=false)
    private List<EmergencyPlanTriggerRuleVo> ruleList;
    @TableField(exist=false)
    private List<MEmergencyPlanApprovalRecordInfo>recordList;
    
    public String getId() {
        return id;
    }

      public void setId(String id) {
          this.id = id;
      }
    
    public String getPlanCode() {
        return planCode;
    }

      public void setPlanCode(String planCode) {
          this.planCode = planCode;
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
    
    public String getEmergencyLevel() {
        return emergencyLevel;
    }

      public void setEmergencyLevel(String emergencyLevel) {
          this.emergencyLevel = emergencyLevel;
      }
    
    public String getDescription() {
        return description;
    }

      public void setDescription(String description) {
          this.description = description;
      }
    
    public String getResponsibleDepartment() {
        return responsibleDepartment;
    }

      public void setResponsibleDepartment(String responsibleDepartment) {
          this.responsibleDepartment = responsibleDepartment;
      }
    
    public String getResponsiblePerson() {
        return responsiblePerson;
    }

      public void setResponsiblePerson(String responsiblePerson) {
          this.responsiblePerson = responsiblePerson;
      }
    
    public String getContactPhone() {
        return contactPhone;
    }

      public void setContactPhone(String contactPhone) {
          this.contactPhone = contactPhone;
      }
    
    public String getSteps() {
        return steps;
    }

      public void setSteps(String steps) {
          this.steps = steps;
      }
    
    
    public String getStatus() {
        return status;
    }

      public void setStatus(String status) {
          this.status = status;
      }
    
    public Integer getVersion() {
        return version;
    }

      public void setVersion(Integer version) {
          this.version = version;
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
        return "MEmergencyPlanInfo{" +
              "id = " + id +
                  ", planCode = " + planCode +
                  ", planName = " + planName +
                  ", planType = " + planType +
                  ", emergencyLevel = " + emergencyLevel +
                  ", description = " + description +
                  ", responsibleDepartment = " + responsibleDepartment +
                  ", responsiblePerson = " + responsiblePerson +
                  ", contactPhone = " + contactPhone +
                  ", steps = " + steps +
                  ", status = " + status +
                  ", version = " + version +
                  ", createBy = " + createBy +
                  ", createTime = " + createTime +
                  ", updateBy = " + updateBy +
                  ", updateTime = " + updateTime +
              "}";
    }

	public String getPlanTypeName() {
		return EmergencyPlanType.getValByKey(getPlanType());
	}

	public void setPlanTypeName(String planTypeName) {
		this.planTypeName = planTypeName;
	}

	public String getEmergencyLevelName() {
		return LevelPriorityEnum.getValByKey(getEmergencyLevel());
	}

	public void setEmergencyLevelName(String emergencyLevelName) {
		this.emergencyLevelName = emergencyLevelName;
	}

	public String getStatusName() {
		return EmergencyPlanStatus.getValByKey(getStatus());
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}


	public List<EmergencyPlanTriggerRuleVo> getRuleList() {
		return ruleList;
	}


	public void setRuleList(List<EmergencyPlanTriggerRuleVo> ruleList) {
		this.ruleList = ruleList;
	}


	public List<MEmergencyPlanApprovalRecordInfo> getRecordList() {
		return recordList;
	}


	public void setRecordList(List<MEmergencyPlanApprovalRecordInfo> recordList) {
		this.recordList = recordList;
	}
}
