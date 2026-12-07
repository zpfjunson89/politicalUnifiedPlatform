package com.renhang.iot.project.entity.vo;

/**
 * 
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class StatisticsVo {
	public StatisticsVo() {
    }
	//id
	private String id;
	//区域
	private String name;
	
    //数值
    private int  value;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}


   
    
    
   
}
