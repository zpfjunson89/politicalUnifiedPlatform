package com.renhang.iot.project.entity.vo;



/**
 * 图表统计-数据趋势
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class ControlEchartsTimeDataStatisticVo {

	public ControlEchartsTimeDataStatisticVo() {
		super();
	}
	
	
	public ControlEchartsTimeDataStatisticVo(String dateStr, int valueCount) {
		super();
		this.dateStr = dateStr;
		this.valueCount = valueCount;
	}


	private String dateStr;
	
	private int valueCount;

	public String getDateStr() {
		return dateStr;
	}

	public void setDateStr(String dateStr) {
		this.dateStr = dateStr;
	}

	public int getValueCount() {
		return valueCount;
	}

	public void setValueCount(int valueCount) {
		this.valueCount = valueCount;
	}
	

	
	
	
    
}
