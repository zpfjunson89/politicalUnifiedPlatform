package com.renhang.iot.project.entity.param.hk;


/**
 * 监控下载
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class MonitorLoadVideoInfoParam {
	

	 /**
    * 开始时间
    */
   private String beginTimeStr;

	  /**
    * 结束时间
    */
   private String endTimeStr;
   
	/**
    * 监控code
    */
   private String cameraIndexCode;
	
	/**
    * 下载记录code
    */
   private String loadCode;
	
	/**
    * 监控所属地
    */
   private String wayName;
	
	/**
    * 设备名称
    */
   private String deviceName;
	
   private String completeStatus;
	
   private String downId;
   
	public String getBeginTimeStr() {
		return beginTimeStr;
	}

	public void setBeginTimeStr(String beginTimeStr) {
		this.beginTimeStr = beginTimeStr;
	}

	public String getEndTimeStr() {
		return endTimeStr;
	}

	public void setEndTimeStr(String endTimeStr) {
		this.endTimeStr = endTimeStr;
	}

	public String getCameraIndexCode() {
		return cameraIndexCode;
	}

	public void setCameraIndexCode(String cameraIndexCode) {
		this.cameraIndexCode = cameraIndexCode;
	}

	public String getWayName() {
		return wayName;
	}

	public void setWayName(String wayName) {
		this.wayName = wayName;
	}

	public String getDeviceName() {
		return deviceName;
	}

	public void setDeviceName(String deviceName) {
		this.deviceName = deviceName;
	}


	public String getCompleteStatus() {
		return completeStatus;
	}

	public void setCompleteStatus(String completeStatus) {
		this.completeStatus = completeStatus;
	}

	public String getLoadCode() {
		return loadCode;
	}

	public void setLoadCode(String loadCode) {
		this.loadCode = loadCode;
	}

	public String getDownId() {
		return downId;
	}

	public void setDownId(String downId) {
		this.downId = downId;
	}
	
	
	

	
	
}
