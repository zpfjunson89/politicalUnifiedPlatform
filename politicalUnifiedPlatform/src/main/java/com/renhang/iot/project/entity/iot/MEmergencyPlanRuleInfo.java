package com.renhang.iot.project.entity.iot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.EventTypeEnum;

import java.io.Serializable;

/**
 * <p>
 * 预案规则表：主要是预案与事件关联（触发规则统一存储在此表）
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
@TableName("m_emergency_plan_rule_info")
public class MEmergencyPlanRuleInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键
     */
    @TableId(value = "id", type = IdType.INPUT)
    private String id;

      /**
     * 预案ID
     */
    @TableField("plan_id")
    private String planId;
    @TableField(exist=false)
    private String planName;
    @TableField(exist=false)
    private String planCode;

    
    @TableField("event_type")
    private String eventType;
    @TableField(exist=false)
    private String eventTypeName;
      /**
     * 触发规则（JSON格式，用于匹配引擎执行）
     */
    @TableField("trigger_rule")
    private String triggerRule;

      /**
     * 匹配优先级（数值越小优先级越高）
     */
    @TableField("priority")
    private Integer priority;

      /**
     * 是否自动推送：0-否，1-是
     */
    @TableField("is_auto_push")
    private Integer isAutoPush;
      
      
      
      
      
    
    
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
    
    public String getEventType() {
        return eventType;
    }

      public void setEventType(String eventType) {
          this.eventType = eventType;
      }
    
    public String getTriggerRule() {
        return triggerRule;
    }

      public void setTriggerRule(String triggerRule) {
          this.triggerRule = triggerRule;
      }
    
    public Integer getPriority() {
        return priority;
    }

      public void setPriority(Integer priority) {
          this.priority = priority;
      }
    
    public Integer getIsAutoPush() {
        return isAutoPush;
    }

      public void setIsAutoPush(Integer isAutoPush) {
          this.isAutoPush = isAutoPush;
      }

    @Override
    public String toString() {
        return "MEmergencyPlanRuleInfo{" +
              "id = " + id +
                  ", planId = " + planId +
                  ", eventType = " + eventType +
                  ", triggerRule = " + triggerRule +
                  ", priority = " + priority +
                  ", isAutoPush = " + isAutoPush +
              "}";
    }

	public String getPlanName() {
		return planName;
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public String getPlanCode() {
		return planCode;
	}

	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}

	public String getEventTypeName() {
		return EventTypeEnum.getValByKey(getEventType());
	}

	public void setEventTypeName(String eventTypeName) {
		this.eventTypeName = eventTypeName;
	}
}
