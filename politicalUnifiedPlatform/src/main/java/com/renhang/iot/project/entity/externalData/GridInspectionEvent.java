package com.renhang.iot.project.entity.externalData;

/**
 * 网格巡查事件实体
 * 来源：水务专业网格化管理系统
 */
public class GridInspectionEvent {
    
    /** 
     * 事件ID 
     */
    private String eventId;
    
    /** 
     * 网格ID 
     */
    private String gridId;
    
    /** 
     * 网格名称 
     * 示例：虹口第1网格
     */
    private String gridName;
    
    /** 
     * 上报人ID 
     */
    private String reporterId;
    
    /** 
     * 上报人姓名 
     */
    private String reporterName;
    
    /** 
     * 上报时间 
     * 格式：yyyy-MM-dd HH:mm:ss
     */
    private String reportTime;
    
    /** 
     * 事件类型 
     * 示例：FLOATING_OBJECT-漂浮物，EQUIPMENT_FAULT-设备故障
     */
    private String eventType;
    
    /** 
     * 事件描述 
     */
    private String eventDesc;
    
    /** 
     * 地址 
     */
    private String address;
    
    /** 
     * 经度 
     */
    private Double longitude;
    
    /** 
     * 纬度 
     */
    private Double latitude;
    
    /** 
     * 严重程度 
     * 示例：HIGH-高，MEDIUM-中，LOW-低
     */
    private String severity;
    
    /** 
     * 附件列表（JSON数组） 
     */
    private String attachments;
    
    /** 
     * 关联设备信息 
     */
    private String deviceInfo;
    
    /** 
     * 处理状态 
     * 示例：PENDING-待处理，PROCESSING-处理中，COMPLETED-已完成
     */
    private String status;
    
    // ==================== Getter/Setter ====================
    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }
    
    public String getGridId() { return gridId; }
    public void setGridId(String gridId) { this.gridId = gridId; }
    
    public String getGridName() { return gridName; }
    public void setGridName(String gridName) { this.gridName = gridName; }
    
    public String getReporterId() { return reporterId; }
    public void setReporterId(String reporterId) { this.reporterId = reporterId; }
    
    public String getReporterName() { return reporterName; }
    public void setReporterName(String reporterName) { this.reporterName = reporterName; }
    
    public String getReportTime() { return reportTime; }
    public void setReportTime(String reportTime) { this.reportTime = reportTime; }
    
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }
    
    public String getEventDesc() { return eventDesc; }
    public void setEventDesc(String eventDesc) { this.eventDesc = eventDesc; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    
    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }
    
    public String getAttachments() { return attachments; }
    public void setAttachments(String attachments) { this.attachments = attachments; }
    
    public String getDeviceInfo() { return deviceInfo; }
    public void setDeviceInfo(String deviceInfo) { this.deviceInfo = deviceInfo; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}