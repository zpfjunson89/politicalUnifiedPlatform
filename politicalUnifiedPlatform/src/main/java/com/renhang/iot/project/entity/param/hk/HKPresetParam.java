package com.renhang.iot.project.entity.param.hk;


public class HKPresetParam {
	
	public HKPresetParam() {
		super();
	}

	//监控点唯一标识
    private String cameraIndexCode;
    
    private String  presetName;

    private int  presetIndex;
	public String getCameraIndexCode() {
		return cameraIndexCode;
	}
	public void setCameraIndexCode(String cameraIndexCode) {
		this.cameraIndexCode = cameraIndexCode;
	}
	
	public int getPresetIndex() {
		return presetIndex;
	}
	public void setPresetIndex(int presetIndex) {
		this.presetIndex = presetIndex;
	}
	public String getPresetName() {
		return presetName;
	}
	public void setPresetName(String presetName) {
		this.presetName = presetName;
	}
	
   
}
