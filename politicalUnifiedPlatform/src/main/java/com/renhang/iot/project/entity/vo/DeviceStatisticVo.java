package com.renhang.iot.project.entity.vo;


/**
 * 设备统计信息
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class DeviceStatisticVo {

	public DeviceStatisticVo() {
		super();
	}
	//总数
	private String type;
	//总数
	private int totalCount;
	//在线
	private int onLineCount;

	//离线
	private int lostLineCount;
	
	//运维
	private int maintenanceCount;
	//故障数量
	private int faultCount;
	
	public int getMaintenanceCount() {
		return maintenanceCount;
	}
	public void setMaintenanceCount(int maintenanceCount) {
		this.maintenanceCount = maintenanceCount;
	}
	public int getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}
	public int getOnLineCount() {
		return onLineCount;
	}
	public void setOnLineCount(int onLineCount) {
		this.onLineCount = onLineCount;
	}
	public int getLostLineCount() {
		return lostLineCount;
	}
	public void setLostLineCount(int lostLineCount) {
		this.lostLineCount = lostLineCount;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public int getFaultCount() {
		return faultCount;
	}
	public void setFaultCount(int faultCount) {
		this.faultCount = faultCount;
	}
	
	
	
	
	
	
    
}
