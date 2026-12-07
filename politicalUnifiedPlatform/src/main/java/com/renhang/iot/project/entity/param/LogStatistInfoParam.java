package com.renhang.iot.project.entity.param;


/**
 * 统计日志条目数
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class LogStatistInfoParam {
	
    
	public LogStatistInfoParam() {
		super();
	}
	
	
	public LogStatistInfoParam(long deviceTotalDataDay, long deviceTotalDataWeek, long deviceTotalDataMonth,
			long deviceTotalDataYear) {
		super();
		this.deviceTotalDataDay = deviceTotalDataDay;
		this.deviceTotalDataWeek = deviceTotalDataWeek;
		this.deviceTotalDataMonth = deviceTotalDataMonth;
		this.deviceTotalDataYear = deviceTotalDataYear;
	}


	/**
     * 设备统计
     */
    private long deviceTotalDataDay;
    private long deviceTotalDataWeek;
    private long deviceTotalDataMonth;
    private long deviceTotalDataYear;
	public long getDeviceTotalDataDay() {
		return deviceTotalDataDay;
	}
	public void setDeviceTotalDataDay(long deviceTotalDataDay) {
		this.deviceTotalDataDay = deviceTotalDataDay;
	}
	public long getDeviceTotalDataWeek() {
		return deviceTotalDataWeek;
	}
	public void setDeviceTotalDataWeek(long deviceTotalDataWeek) {
		this.deviceTotalDataWeek = deviceTotalDataWeek;
	}
	public long getDeviceTotalDataMonth() {
		return deviceTotalDataMonth;
	}
	public void setDeviceTotalDataMonth(long deviceTotalDataMonth) {
		this.deviceTotalDataMonth = deviceTotalDataMonth;
	}
	public long getDeviceTotalDataYear() {
		return deviceTotalDataYear;
	}
	public void setDeviceTotalDataYear(long deviceTotalDataYear) {
		this.deviceTotalDataYear = deviceTotalDataYear;
	}

	
	

	
	
}
