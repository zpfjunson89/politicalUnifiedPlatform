package com.renhang.iot.project.entity.vo;

import com.renhang.iot.project.entity.enums.InspectionTaskStatusEnum;

/**
 * key-value Vo
 */
public class TaskNameCountVo  {

	public TaskNameCountVo() {
		super();
	}
	
	public TaskNameCountVo(String key, String name, String count) {
		super();
		this.key = key;
		this.name = name;
		this.count = count;
	}

	private String key;
	@SuppressWarnings("unused")
	private String name;
    private String count;
    
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public String getName() {
		return InspectionTaskStatusEnum.getValByKey(getKey());
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCount() {
		return count;
	}
	public void setCount(String count) {
		this.count = count;
	}
	
 
}
