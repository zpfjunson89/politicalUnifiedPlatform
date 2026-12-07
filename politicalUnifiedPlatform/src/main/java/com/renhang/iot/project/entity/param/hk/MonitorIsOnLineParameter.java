package com.renhang.iot.project.entity.param.hk;

public class MonitorIsOnLineParameter {
    private String regionId;//区域编号，可从[查询区域列表v2]@[软件产品-综合安防管理平台-API列表-资源目录-区域信息接口#查询区域列表v2]接口获取返回参数indexCode
    private String includeSubNode;//是否包含下级，1包含，0不包含（若regionId为空，则该参数不起作用）

	private String[] doorIndexCodes;//门禁点唯一标识，最大支持200个门禁点
    private String[] indexCodes;//监控点编码集，最大500，[查询监控点列表]@[软件产品-综合安防管理平台-API列表-视频应用服务-视频资源#查询监控点列表]接口获取返回参数cameraIndexCode
    private int pageNo;//页码，范围 ( 0 , ~ )，不填默认为1
    private int pageSize;//页大小，范围 ( 0 , 1000 ] ，不填默认为10
    private String status;//状态，1-在线，0-离线，-1-未检测

	private Integer controlType;//0: 常开1: 门闭2: 门开3: 常闭

    public MonitorIsOnLineParameter() {
        super();
    }

    public MonitorIsOnLineParameter(String regionId, String includeSubNode,
			String[] indexCodes, int pageNo, int pageSize,String status) {
		super();
		this.regionId = regionId;
		this.includeSubNode = includeSubNode;
		this.indexCodes = indexCodes;
		this.pageNo = pageNo;
		this.pageSize = pageSize;
		this.status = status;
	}

	public Integer getControlType() {
		return controlType;
	}

	public void setControlType(Integer controlType) {
		this.controlType = controlType;
	}

	public String[] getDoorIndexCodes() {
		return doorIndexCodes;
	}

	public void setDoorIndexCodes(String[] doorIndexCodes) {
		this.doorIndexCodes = doorIndexCodes;
	}

	public String getRegionId() {
		return regionId;
	}

	public void setRegionId(String regionId) {
		this.regionId = regionId;
	}

	public String getIncludeSubNode() {
		return includeSubNode;
	}

	public void setIncludeSubNode(String includeSubNode) {
		this.includeSubNode = includeSubNode;
	}

	public String[] getIndexCodes() {
		return indexCodes;
	}

	public void setIndexCodes(String[] indexCodes) {
		this.indexCodes = indexCodes;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}


}
