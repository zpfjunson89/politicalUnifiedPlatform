package com.renhang.iot.project.entity.param.hk;

public class VideoIntegrityRequestParameters {
	
	public VideoIntegrityRequestParameters() {
		super();
	}
	
	public VideoIntegrityRequestParameters(String beginTime, String endTime,
			int pageNo, int pageSize) {
		super();
		this.beginTime = beginTime;
		this.endTime = endTime;
		this.pageNo = pageNo;
		this.pageSize = pageSize;
	}


	private String beginTime;//录像回放开始时间
	private String endTime;//录像回放结束时间
	private String[] indexCodes;
    private int pageNo;
    private int pageSize;



	public String getBeginTime() {
		return beginTime;
	}
	public void setBeginTime(String beginTime) {
		this.beginTime = beginTime;
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}
	public int getPageNo() {
		return pageNo;
	}
	public void setPageNo(int pageNo) {
		this.pageNo = pageNo;
	}
	public int getPageSize() {
		return pageSize;
	}
	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public String[] getIndexCodes() {
		return indexCodes;
	}

	public void setIndexCodes(String[] indexCodes) {
		this.indexCodes = indexCodes;
	}
    
}
