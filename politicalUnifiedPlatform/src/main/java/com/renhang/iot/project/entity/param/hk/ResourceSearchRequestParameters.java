package com.renhang.iot.project.entity.param.hk;
//根据条件查询目录下有权限的门禁点列表。
public class ResourceSearchRequestParameters {
	
	public ResourceSearchRequestParameters() {
		super();
	}
	
	public ResourceSearchRequestParameters(String[] regionIndexCodes, boolean isSubRegion, 
			Integer pageNo, Integer pageSize) {
		super();
		this.regionIndexCodes = regionIndexCodes;
		this.isSubRegion = isSubRegion;
		this.pageNo = pageNo;
		this.pageSize = pageSize;
	}
	
	public ResourceSearchRequestParameters(String regionIndexCode, Integer pageNo, Integer pageSize) {
		super();
		this.regionIndexCode = regionIndexCode;
		this.pageNo = pageNo;
		this.pageSize = pageSize;
	}

	//区域编号,可以为空;
    private String regionIndexCode;

	//区域编号,可以为空;
    private String[] regionIndexCodes;
    
    //true时，搜索regionIndexCodes及其子孙区域的资源；false时，只搜索 regionIndexCodes的资源
    private boolean isSubRegion;
    
    //当前页码
    private Integer pageNo;
    //分页大小
    private Integer pageSize;

	public String[] getRegionIndexCodes() {
		return regionIndexCodes;
	}
	public void setRegionIndexCodes(String[] regionIndexCodes) {
		this.regionIndexCodes = regionIndexCodes;
	}
	public boolean isSubRegion() {
		return isSubRegion;
	}
	public void setSubRegion(boolean isSubRegion) {
		this.isSubRegion = isSubRegion;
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

	public String getRegionIndexCode() {
		return regionIndexCode;
	}

	public void setRegionIndexCode(String regionIndexCode) {
		this.regionIndexCode = regionIndexCode;
	}
	
    

    
    
    
}
