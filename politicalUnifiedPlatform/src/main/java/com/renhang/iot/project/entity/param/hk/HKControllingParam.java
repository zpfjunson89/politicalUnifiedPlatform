package com.renhang.iot.project.entity.param.hk;


public class HKControllingParam {
	
	public HKControllingParam() {
		super();
	}

	//监控点唯一标识
    private String cameraIndexCode;
    
    private String  action;
	 private String  command;
    
    

	private int  speed;
	private int  presetIndex;
	public String getCameraIndexCode() {
		return cameraIndexCode;
	}
	public void setCameraIndexCode(String cameraIndexCode) {
		this.cameraIndexCode = cameraIndexCode;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public String getCommand() {
		return command;
	}
	public void setCommand(String command) {
		this.command = command;
	}
	public int getSpeed() {
		return speed;
	}
	public void setSpeed(int speed) {
		this.speed = speed;
	}
	public int getPresetIndex() {
		return presetIndex;
	}
	public void setPresetIndex(int presetIndex) {
		this.presetIndex = presetIndex;
	}
	
   
}
