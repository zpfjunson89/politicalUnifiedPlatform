package com.renhang.iot.project.entity.externalData;

/**
 * 堤防监控摄像头实体
 * 来源：上海海洋管理平台（市堤防处监控系统）
 */
public class DingfangCamera {
    
    /** 
     * 摄像头ID 
     */
    private String cameraId;
    
    /** 
     * 摄像头编码 
     * 按照GB/T 28181标准编码
     */
    private String cameraCode;
    
    /** 
     * 摄像头名称 
     */
    private String cameraName;
    
    /** 
     * 安装位置 
     */
    private String location;
    
    /** 
     * 经度 
     */
    private Double longitude;
    
    /** 
     * 纬度 
     */
    private Double latitude;
    
    /** 
     * 设备类型 
     * 示例：球机、枪机
     */
    private String deviceType;
    
    /** 
     * 设备状态 
     * 示例：ONLINE-在线，OFFLINE-离线
     */
    private String status;
    
    /** 
     * 厂商 
     */
    private String manufacturer;
    
    /** 
     * 型号 
     */
    private String model;
    
    /** 
     * 是否支持云台 
     * 0-不支持，1-支持
     */
    private Integer supportPtz;
    
    /** 
     * 所属区域 
     */
    private String areaName;
    
    // ==================== Getter/Setter ====================
    public String getCameraId() { return cameraId; }
    public void setCameraId(String cameraId) { this.cameraId = cameraId; }
    
    public String getCameraCode() { return cameraCode; }
    public void setCameraCode(String cameraCode) { this.cameraCode = cameraCode; }
    
    public String getCameraName() { return cameraName; }
    public void setCameraName(String cameraName) { this.cameraName = cameraName; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    
    public String getDeviceType() { return deviceType; }
    public void setDeviceType(String deviceType) { this.deviceType = deviceType; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public Integer getSupportPtz() { return supportPtz; }
    public void setSupportPtz(Integer supportPtz) { this.supportPtz = supportPtz; }
    
    public String getAreaName() { return areaName; }
    public void setAreaName(String areaName) { this.areaName = areaName; }
}