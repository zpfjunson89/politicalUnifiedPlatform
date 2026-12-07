package com.renhang.iot.project.entity.enums;

/**
 * @author zhangpenghui
 * @date 18/6/28 15:30
 * @since v1.0.0
 */
public enum DateType{
    day("日", "day"),
    month("月", "month"),
    year("年", "year");

    private String name;

    private String value;

    DateType(String name, String value) {
        this.name = name;
        this.value = value;
    }

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

   
}
