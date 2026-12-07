package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.DataTrue;
import com.renhang.iot.project.entity.enums.LevelPriorityEnum;
import com.renhang.iot.project.entity.enums.EventRuleCategoryEnum;
import com.renhang.iot.project.entity.enums.EventSourceEnum;
import com.renhang.iot.project.entity.enums.EventTypeEnum;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 告警规则配置表（统一管理算法、传感器、设备离线等告警规则）
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-06-02
 */
@TableName("m_event_alert_rule_info")
public class MEventAlertRuleInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键
     */
      @TableId(value = "id", type = IdType.INPUT)
    private String id;

      /**
     * 规则编码
     */
      @TableField("rule_code")
    private String ruleCode;

      /**
     * 规则名称
     */
    @TableField("rule_name")
    private String ruleName;

      /**
     * 规则类别：THRESHOLD-阈值规则，RATE-速率规则，STATUS-状态规则，PATTERN-模式识别
     */
      @TableField("rule_category")
    private String ruleCategory;
      @TableField(exist=false)
      private String ruleCategoryName;

      /**
     * 告警来源：SENSOR-传感器，ALGORITHM-算法，DEVICE_STATUS-设备状态，HOTLINE-热线，GRID-网格
     */
      @TableField("alert_source")
    private String alertSource;
      @TableField(exist=false)
      private String alertSourceName;

      /**
     * 事件类型
     */
      @TableField("event_type")
    private String eventType;
      @TableField(exist=false)
      private String eventTypeName;

      /**
     * 告警等级：RED-红色，ORANGE-橙色，YELLOW-黄色，BLUE-蓝色
     */
      @TableField("alert_level")
    private String alertLevel;
      @TableField(exist=false)
      private String alertLevelName;

      /**
     * 触发条件（JSON格式）
     */
      @TableField("trigger_condition")
    private String triggerCondition;

      /**
     * 是否启用防重复检查：00-否，01-是
     */
      @TableField("duplicate_check_enabled")
    private String duplicateCheckEnabled;
      @TableField(exist=false)
      private String duplicateCheckEnabledName;

      /**
     * 防重复时间窗口（分钟）
     */
      @TableField("duplicate_window_minutes")
    private Integer duplicateWindowMinutes;

      /**
     * 是否启用等级升级：00-否，01-是
     */
      @TableField("escalation_enabled")
    private String escalationEnabled;
      @TableField(exist=false)
      private String escalationEnabledName;

      /**
     * 升级时间阈值（分钟）
     */
      @TableField("escalation_minutes")
    private Integer escalationMinutes;

      /**
     * 升级目标等级
     */
      @TableField("escalation_target_level")
    private String escalationTargetLevel;
      @TableField(exist=false)
      private String escalationTargetLevelName;

      /**
     * 是否自动生成工单：00-否，01-是
     */
    @TableField("auto_create_workorder")
    private String autoCreateWorkorder;
    @TableField(exist=false)
    private String autoCreateWorkorderName;



      /**
     * 工单优先级：1-最高，2-高，3-中，4-低，5-最低
     */
      @TableField("priority")
    private String priority;
      @TableField(exist=false)
      private String priorityName;

      /**
     * 期望完成时间（分钟）
     */
      @TableField("expect_handle_minutes")
    private Integer expectHandleMinutes;

      /**
     * 是否启用通知：00-否，01-是
     */
      @TableField("notify_enabled")
    private String notifyEnabled;
      @TableField(exist=false)
      private String notifyEnabledName;

      /**
     * 通知渠道（逗号分隔）：SMS-短信，WECHAT-微信，SYSTEM-系统
     */
      @TableField("notify_channels")
    private String notifyChannels;
      @TableField(exist=false)
      private String notifyChannelsName;

      /**
     * 是否启用：00-否，01-是
     */
      @TableField("is_enabled")
    private String isEnabled;
      @TableField(exist=false)
      private String isEnabledName;

      /**
     * 排序顺序（数值越小优先级越高）
     */
      @TableField("sort_order")
    private Integer sortOrder;

      /**
     * 规则描述
     */
      @TableField("description")
    private String description;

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
    
    public String getId() {
        return id;
    }

      public void setId(String id) {
          this.id = id;
      }
    
    public String getRuleCode() {
        return ruleCode;
    }

      public void setRuleCode(String ruleCode) {
          this.ruleCode = ruleCode;
      }
    
    public String getRuleName() {
        return ruleName;
    }

      public void setRuleName(String ruleName) {
          this.ruleName = ruleName;
      }
    
    public String getRuleCategory() {
        return ruleCategory;
    }

      public void setRuleCategory(String ruleCategory) {
          this.ruleCategory = ruleCategory;
      }
    
    public String getAlertSource() {
        return alertSource;
    }

      public void setAlertSource(String alertSource) {
          this.alertSource = alertSource;
      }
    
    public String getEventType() {
        return eventType;
    }

      public void setEventType(String eventType) {
          this.eventType = eventType;
      }
    
    public String getAlertLevel() {
        return alertLevel;
    }

      public void setAlertLevel(String alertLevel) {
          this.alertLevel = alertLevel;
      }
    
    public String getTriggerCondition() {
        return triggerCondition;
    }

      public void setTriggerCondition(String triggerCondition) {
          this.triggerCondition = triggerCondition;
      }
    
    public String getDuplicateCheckEnabled() {
        return duplicateCheckEnabled;
    }

      public void setDuplicateCheckEnabled(String duplicateCheckEnabled) {
          this.duplicateCheckEnabled = duplicateCheckEnabled;
      }
    
    public Integer getDuplicateWindowMinutes() {
        return duplicateWindowMinutes;
    }

      public void setDuplicateWindowMinutes(Integer duplicateWindowMinutes) {
          this.duplicateWindowMinutes = duplicateWindowMinutes;
      }
    
    public String getEscalationEnabled() {
        return escalationEnabled;
    }

      public void setEscalationEnabled(String escalationEnabled) {
          this.escalationEnabled = escalationEnabled;
      }
    
    public Integer getEscalationMinutes() {
        return escalationMinutes;
    }

      public void setEscalationMinutes(Integer escalationMinutes) {
          this.escalationMinutes = escalationMinutes;
      }
    
    public String getEscalationTargetLevel() {
        return escalationTargetLevel;
    }

      public void setEscalationTargetLevel(String escalationTargetLevel) {
          this.escalationTargetLevel = escalationTargetLevel;
      }
    
    public String getAutoCreateWorkorder() {
        return autoCreateWorkorder;
    }

      public void setAutoCreateWorkorder(String autoCreateWorkorder) {
          this.autoCreateWorkorder = autoCreateWorkorder;
      }
    
   
    
    public String getPriority() {
        return priority;
    }

      public void setPriority(String priority) {
          this.priority = priority;
      }
    
    public Integer getExpectHandleMinutes() {
        return expectHandleMinutes;
    }

      public void setExpectHandleMinutes(Integer expectHandleMinutes) {
          this.expectHandleMinutes = expectHandleMinutes;
      }
    
    public String getNotifyEnabled() {
        return notifyEnabled;
    }

      public void setNotifyEnabled(String notifyEnabled) {
          this.notifyEnabled = notifyEnabled;
      }
    
    public String getNotifyChannels() {
        return notifyChannels;
    }

      public void setNotifyChannels(String notifyChannels) {
          this.notifyChannels = notifyChannels;
      }
    
    public String getIsEnabled() {
        return isEnabled;
    }

      public void setIsEnabled(String isEnabled) {
          this.isEnabled = isEnabled;
      }
    
    public Integer getSortOrder() {
        return sortOrder;
    }

      public void setSortOrder(Integer sortOrder) {
          this.sortOrder = sortOrder;
      }
    
    public String getDescription() {
        return description;
    }

      public void setDescription(String description) {
          this.description = description;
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
        return "MEventAlertRuleInfo{" +
              "id = " + id +
                  ", ruleCode = " + ruleCode +
                  ", ruleName = " + ruleName +
                  ", ruleCategory = " + ruleCategory +
                  ", alertSource = " + alertSource +
                  ", eventType = " + eventType +
                  ", alertLevel = " + alertLevel +
                  ", triggerCondition = " + triggerCondition +
                  ", duplicateCheckEnabled = " + duplicateCheckEnabled +
                  ", duplicateWindowMinutes = " + duplicateWindowMinutes +
                  ", escalationEnabled = " + escalationEnabled +
                  ", escalationMinutes = " + escalationMinutes +
                  ", escalationTargetLevel = " + escalationTargetLevel +
                  ", autoCreateWorkorder = " + autoCreateWorkorder +
                  ", priority = " + priority +
                  ", expectHandleMinutes = " + expectHandleMinutes +
                  ", notifyEnabled = " + notifyEnabled +
                  ", notifyChannels = " + notifyChannels +
                  ", isEnabled = " + isEnabled +
                  ", sortOrder = " + sortOrder +
                  ", description = " + description +
                  ", remark = " + remark +
                  ", createBy = " + createBy +
                  ", createTime = " + createTime +
                  ", updateBy = " + updateBy +
                  ", updateTime = " + updateTime +
              "}";
    }

	public String getRuleCategoryName() {
		return EventRuleCategoryEnum.getValByKey(getRuleCategory());
	}

	public void setRuleCategoryName(String ruleCategoryName) {
		this.ruleCategoryName = ruleCategoryName;
	}

	public String getAlertSourceName() {
		return EventSourceEnum.getValByKey(getAlertSource());
	}

	public void setAlertSourceName(String alertSourceName) {
		this.alertSourceName = alertSourceName;
	}

	public String getEventTypeName() {
		return EventTypeEnum.getValByKey(getEventType());
	}

	public void setEventTypeName(String eventTypeName) {
		this.eventTypeName = eventTypeName;
	}

	public String getAlertLevelName() {
		return LevelPriorityEnum.getValByKey(getAlertLevel());
	}

	public void setAlertLevelName(String alertLevelName) {
		this.alertLevelName = alertLevelName;
	}

	public String getDuplicateCheckEnabledName() {
		return DataTrue.getValByKey(getDuplicateCheckEnabled());
	}

	public void setDuplicateCheckEnabledName(String duplicateCheckEnabledName) {
		this.duplicateCheckEnabledName = duplicateCheckEnabledName;
	}

	public String getEscalationEnabledName() {
		return DataTrue.getValByKey(getEscalationEnabled());
	}

	public void setEscalationEnabledName(String escalationEnabledName) {
		this.escalationEnabledName = escalationEnabledName;
	}

	public String getEscalationTargetLevelName() {
		return LevelPriorityEnum.getValByKey(getEscalationTargetLevel());
	}

	public void setEscalationTargetLevelName(String escalationTargetLevelName) {
		this.escalationTargetLevelName = escalationTargetLevelName;
	}

	public String getAutoCreateWorkorderName() {
		return DataTrue.getValByKey(getAutoCreateWorkorder());
	}

	public void setAutoCreateWorkorderName(String autoCreateWorkorderName) {
		this.autoCreateWorkorderName = autoCreateWorkorderName;
	}

	public String getPriorityName() {
		return LevelPriorityEnum.getValByKey(getPriority()+"");
	}

	public void setPriorityName(String priorityName) {
		this.priorityName = priorityName;
	}

	public String getNotifyEnabledName() {
		return DataTrue.getValByKey(getNotifyEnabled());
	}

	public void setNotifyEnabledName(String notifyEnabledName) {
		this.notifyEnabledName = notifyEnabledName;
	}

	public String getNotifyChannelsName() {
		return DataTrue.getValByKey(getNotifyChannels());
	}

	public void setNotifyChannelsName(String notifyChannelsName) {
		this.notifyChannelsName = notifyChannelsName;
	}

	public String getIsEnabledName() {
		return DataTrue.getValByKey(getIsEnabled());
	}

	public void setIsEnabledName(String isEnabledName) {
		this.isEnabledName = isEnabledName;
	}
}
