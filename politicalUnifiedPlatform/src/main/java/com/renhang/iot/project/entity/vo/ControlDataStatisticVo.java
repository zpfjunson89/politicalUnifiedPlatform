package com.renhang.iot.project.entity.vo;


/**
 * 综合看板概览信息
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class ControlDataStatisticVo {
	public ControlDataStatisticVo() {
		super();
	}
	public ControlDataStatisticVo(int deviceTotalData, int deviceLostlineData, int deviceOnlineData, 
			int sentimentTotal,int sentimentNegativeData, int sentimentNeutralData, int sentimentFrontData,int daySentimentTotal) {
		super();
		this.deviceTotalData = deviceTotalData;
		this.deviceLostlineData = deviceLostlineData;
		this.deviceOnlineData = deviceOnlineData;
		this.sentimentTotal = sentimentTotal;
		this.sentimentNegativeData = sentimentNegativeData;
		this.sentimentNeutralData = sentimentNeutralData;
		this.sentimentFrontData = sentimentFrontData;
		this.daySentimentTotal = daySentimentTotal;
	}
	
	public ControlDataStatisticVo(int deviceTotalData, int deviceLostlineData, int deviceOnlineData,
			int sentimentNegativeData,int sentimentNeutralData, int monthSentimentTotal, int monthSentimentNegativeData, int daySentimentTotal,
			int daySentimentNegativeData) {
		super();
		this.deviceTotalData = deviceTotalData;
		this.deviceLostlineData = deviceLostlineData;
		this.deviceOnlineData = deviceOnlineData;
		this.sentimentNegativeData = sentimentNegativeData;
		this.sentimentNeutralData = sentimentNeutralData;
		this.monthSentimentTotal = monthSentimentTotal;
		this.monthSentimentNegativeData = monthSentimentNegativeData;
		this.daySentimentTotal = daySentimentTotal;
		this.daySentimentNegativeData = daySentimentNegativeData;
	}

	//设备总数
	private int deviceTotalData;
	//离线数
	private int deviceLostlineData;
	//在线数
	private int deviceOnlineData;

	//舆情总数
	private int sentimentTotal;
	//舆情负面
	private int sentimentNegativeData;
	//舆情中性
	private int sentimentNeutralData;
	//舆情正面
	private int sentimentFrontData;
	//当日舆情数
	private int daySentimentTotal;
	//当月舆情数
	private int monthSentimentTotal;
	//当月负面舆情
	private int monthSentimentNegativeData;
	//当日负面舆情
	private int daySentimentNegativeData;
	
	public int getDeviceTotalData() {
		return deviceTotalData;
	}
	public void setDeviceTotalData(int deviceTotalData) {
		this.deviceTotalData = deviceTotalData;
	}
	public int getDeviceLostlineData() {
		return deviceLostlineData;
	}
	public void setDeviceLostlineData(int deviceLostlineData) {
		this.deviceLostlineData = deviceLostlineData;
	}
	public int getDeviceOnlineData() {
		return deviceOnlineData;
	}
	public void setDeviceOnlineData(int deviceOnlineData) {
		this.deviceOnlineData = deviceOnlineData;
	}
	public int getSentimentTotal() {
		return sentimentTotal;
	}
	public void setSentimentTotal(int sentimentTotal) {
		this.sentimentTotal = sentimentTotal;
	}
	public int getSentimentNegativeData() {
		return sentimentNegativeData;
	}
	public void setSentimentNegativeData(int sentimentNegativeData) {
		this.sentimentNegativeData = sentimentNegativeData;
	}
	public int getSentimentNeutralData() {
		return sentimentNeutralData;
	}
	public void setSentimentNeutralData(int sentimentNeutralData) {
		this.sentimentNeutralData = sentimentNeutralData;
	}
	public int getSentimentFrontData() {
		return sentimentFrontData;
	}
	public void setSentimentFrontData(int sentimentFrontData) {
		this.sentimentFrontData = sentimentFrontData;
	}
	public int getDaySentimentTotal() {
		return daySentimentTotal;
	}
	public void setDaySentimentTotal(int daySentimentTotal) {
		this.daySentimentTotal = daySentimentTotal;
	}
	public int getMonthSentimentTotal() {
		return monthSentimentTotal;
	}
	public void setMonthSentimentTotal(int monthSentimentTotal) {
		this.monthSentimentTotal = monthSentimentTotal;
	}
	public int getMonthSentimentNegativeData() {
		return monthSentimentNegativeData;
	}
	public void setMonthSentimentNegativeData(int monthSentimentNegativeData) {
		this.monthSentimentNegativeData = monthSentimentNegativeData;
	}
	public int getDaySentimentNegativeData() {
		return daySentimentNegativeData;
	}
	public void setDaySentimentNegativeData(int daySentimentNegativeData) {
		this.daySentimentNegativeData = daySentimentNegativeData;
	}
	
		
	
}
