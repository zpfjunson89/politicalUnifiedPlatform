package com.renhang.iot.project.entity.vo;



/**
 * 图表统计-工单数据趋势
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class ControlEchartsDataStatisticVo {

	public ControlEchartsDataStatisticVo() {
		super();
	}
	
	public ControlEchartsDataStatisticVo(String[] xData, Integer[] yData) {
		super();
		this.xData = xData;
		this.yData = yData;
	}

	public ControlEchartsDataStatisticVo(String[] legendData,
			String[] xData, Integer[] yData) {
		super();
		this.legendData = legendData;
		this.xData = xData;
		this.yData = yData;
	}

	private String[] legendData;
	
	private String[] xData;
	
	private Integer[] yData;

	public String[] getLegendData() {
		return legendData;
	}

	public void setLegendData(String[] legendData) {
		this.legendData = legendData;
	}

	public String[] getxData() {
		return xData;
	}

	public void setxData(String[] xData) {
		this.xData = xData;
	}

	public Integer[] getyData() {
		return yData;
	}

	public void setyData(Integer[] yData) {
		this.yData = yData;
	}

	
	
    
}
