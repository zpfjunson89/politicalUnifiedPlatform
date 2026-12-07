package com.renhang.iot.project.entity.vo;

/**
 * 触发规则
 */
public class EmergencyPlanTriggerRuleVo  {

	private String id;
    private String planId;
    private String planName;
    private String planCode;
    private String eventType;
    private String eventTypeName;
    private String triggerRule;
    private String operator;
    private Double threshold;
    private String unit;
    private String description;
    private Integer priority;
    private Integer isAutoPush;
	public String getEventType() {
		return eventType;
	}
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}
	public String getOperator() {
		return operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}
	public Double getThreshold() {
		return threshold;
	}
	public void setThreshold(Double threshold) {
		this.threshold = threshold;
	}
	public String getUnit() {
		return unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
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
	public String getEventTypeName() {
		return eventTypeName;
	}
	public void setEventTypeName(String eventTypeName) {
		this.eventTypeName = eventTypeName;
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
	
 
}
