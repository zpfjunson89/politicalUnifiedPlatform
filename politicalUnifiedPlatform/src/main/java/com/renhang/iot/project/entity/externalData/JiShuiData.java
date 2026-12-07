package com.renhang.iot.project.entity.externalData;

/**
 * 积水监测数据
 * 接口：/swic/getJiShuiJianCe
 * 说明：获取虹口区管网各监测点的实时积水深度数据
 */
public class JiShuiData {
    
    /** 
     * 站点ID 
     * 示例：J001
     * 说明：积水监测点唯一标识，对应物理设备编号
     */
    private String stationId;
    
    /** 
     * 站点名称 
     * 示例：广中路地道
     * 说明：监测点位置名称，用于前端展示
     */
    private String stationName;
    
    /** 
     * 数据采集时间 
     * 格式：yyyy-MM-dd HH:mm:ss
     * 示例：2024-06-01 10:00:00
     * 说明：传感器采集数据的时间点
     */
    private String dateTime;
    
    /** 
     * 积水深度 
     * 单位：厘米（cm）
     * 示例：8.5
     * 说明：当前积水深度，用于判断是否触发告警
     * 阈值：≥5cm为黄色预警，≥10cm为橙色预警，≥15cm为红色预警
     */
    private Double waterLevel;
    
    /** 
     * 积水状态 
     * 取值：0-无积水，1-有积水
     * 示例：1
     * 说明：今日是否有积水的标志位，1表示当前存在积水
     */
    private String jishuiStatus;
    
    // ==================== Getter/Setter ====================
    public String getStationId() { return stationId; }
    public void setStationId(String stationId) { this.stationId = stationId; }
    
    public String getStationName() { return stationName; }
    public void setStationName(String stationName) { this.stationName = stationName; }
    
    public String getDateTime() { return dateTime; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }
    
    public Double getWaterLevel() { return waterLevel; }
    public void setWaterLevel(Double waterLevel) { this.waterLevel = waterLevel; }
    
    public String getJishuiStatus() { return jishuiStatus; }
    public void setJishuiStatus(String jishuiStatus) { this.jishuiStatus = jishuiStatus; }
}