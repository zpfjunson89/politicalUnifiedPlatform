package com.renhang.iot.project.entity.param;


/**
 * 设备统计信息
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class DeviceStatisticParam {

	public DeviceStatisticParam() {
		super();
	}
	public DeviceStatisticParam(String type) {
		super();
		this.type = type;
	}
	//设备类型
	private String type;
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	
	
    
}
