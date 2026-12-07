package com.renhang.iot.project.entity.param.hk;
//根据条件查询目录下有权限的门禁点列表。
public class DoorEventRequestParameters {
	
	public DoorEventRequestParameters() {
		super();
	}
	
	public DoorEventRequestParameters(String[] doorIndexCodes,String startTime, String endTime, Integer pageNo, Integer pageSize, String sort,
			String order) {
		super();
		this.startTime = startTime;
		this.endTime = endTime;
		this.pageNo = pageNo;
		this.pageSize = pageSize;
		this.sort = sort;
		this.order = order;
		this.doorIndexCodes = doorIndexCodes;
	}
	//门禁点唯一标识数组，最大支持10个门禁点
    private String[] doorIndexCodes;
	
	//开始时间
    private String startTime;
    
    //结束时间
    private String endTime;
    
    //当前页码
    private Integer pageNo;
    //分页大小
    private Integer pageSize;
    
    //排序字段,注意：排序字段必须是查询条件，否则返回参数错误
    private String sort;
    //降序升序,降序：desc 升序：asc
    private String order;
    
    

	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}
	public String getSort() {
		return sort;
	}
	public void setSort(String sort) {
		this.sort = sort;
	}
	public String getOrder() {
		return order;
	}
	public void setOrder(String order) {
		this.order = order;
	}
	public Integer getPageNo() {
		return pageNo;
	}
	public void setPageNo(Integer pageNo) {
		this.pageNo = pageNo;
	}
	public Integer getPageSize() {
		return pageSize;
	}
	public void setPageSize(Integer pageSize) {
		this.pageSize = pageSize;
	}
	public String[] getDoorIndexCodes() {
		return doorIndexCodes;
	}

	public void setDoorIndexCodes(String[] doorIndexCodes) {
		this.doorIndexCodes = doorIndexCodes;
	}

    
    
    
}
