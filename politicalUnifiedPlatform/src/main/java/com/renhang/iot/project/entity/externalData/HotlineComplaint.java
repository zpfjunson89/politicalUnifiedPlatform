package com.renhang.iot.project.entity.externalData;

/**
 * 热线投诉案件实体
 * 来源：12345、12319等热线系统
 */
public class HotlineComplaint {
    
    /** 
     * 投诉工单ID 
     */
    private String complaintId;
    
    /** 
     * 热线渠道 
     * 示例：12345、12319、110
     */
    private String channel;
    
    /** 
     * 投诉编号 
     */
    private String complaintNo;
    
    /** 
     * 投诉时间 
     * 格式：yyyy-MM-dd HH:mm:ss
     */
    private String complaintTime;
    
    /** 
     * 投诉人姓名 
     */
    private String complaintUser;
    
    /** 
     * 投诉人联系电话 
     */
    private String contactPhone;
    
    /** 
     * 投诉内容 
     */
    private String complaintContent;
    
    /** 
     * 投诉分类 
     * 示例：WATER_QUALITY-水质问题，WATER_LOG-积水，POLLUTION-污染
     */
    private String complaintCategory;
    
    /** 
     * 事发地址 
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
     * 紧急程度 
     * 示例：HIGH-高，MEDIUM-中，LOW-低
     */
    private String urgency;
    
    /** 
     * 处理状态 
     * 示例：PENDING-待处理，PROCESSING-处理中，COMPLETED-已完成
     */
    private String status;
    
    /** 
     * 附件列表 
     */
    private String attachments;
    
    // ==================== Getter/Setter ====================
    public String getComplaintId() { return complaintId; }
    public void setComplaintId(String complaintId) { this.complaintId = complaintId; }
    
    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }
    
    public String getComplaintNo() { return complaintNo; }
    public void setComplaintNo(String complaintNo) { this.complaintNo = complaintNo; }
    
    public String getComplaintTime() { return complaintTime; }
    public void setComplaintTime(String complaintTime) { this.complaintTime = complaintTime; }
    
    public String getComplaintUser() { return complaintUser; }
    public void setComplaintUser(String complaintUser) { this.complaintUser = complaintUser; }
    
    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
    
    public String getComplaintContent() { return complaintContent; }
    public void setComplaintContent(String complaintContent) { this.complaintContent = complaintContent; }
    
    public String getComplaintCategory() { return complaintCategory; }
    public void setComplaintCategory(String complaintCategory) { this.complaintCategory = complaintCategory; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    
    public String getUrgency() { return urgency; }
    public void setUrgency(String urgency) { this.urgency = urgency; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getAttachments() { return attachments; }
    public void setAttachments(String attachments) { this.attachments = attachments; }
}