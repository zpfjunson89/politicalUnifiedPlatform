package com.renhang.iot.project.entity.param.hk;

public class BackURLsRequestParameters {//获取海康录像回放实体类
    private String cameraIndexCode;//监控点位唯一编号
    private String recordLocation;//存储类型
    private Integer transmode;//传输协议
    private String protocol;//取流协议
    private String beginTime;//录像回放开始时间
    private String endTime;//录像回放结束时间
    private String expand;//封装类型
    private String streamform;//视频流封装格式
    private Integer lockType;//录像锁定类型

    public String getCameraIndexCode() {
        return cameraIndexCode;
    }

    public void setCameraIndexCode(String cameraIndexCode) {
        this.cameraIndexCode = cameraIndexCode;
    }

    public String getRecordLocation() {
        return recordLocation;
    }

    public void setRecordLocation(String recordLocation) {
        this.recordLocation = recordLocation;
    }

    public Integer getTransmode() {
        return transmode;
    }

    public void setTransmode(Integer transmode) {
        this.transmode = transmode;
    }

    public String getProtocol() {
        return protocol;
    }

    public void setProtocol(String protocol) {
        this.protocol = protocol;
    }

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

    public String getExpand() {
        return expand;
    }

    public void setExpand(String expand) {
        this.expand = expand;
    }

    public String getStreamform() {
        return streamform;
    }

    public void setStreamform(String streamform) {
        this.streamform = streamform;
    }

    public Integer getLockType() {
        return lockType;
    }

    public void setLockType(Integer lockType) {
        this.lockType = lockType;
    }
}
