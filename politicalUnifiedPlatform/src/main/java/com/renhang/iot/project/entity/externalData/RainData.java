package com.renhang.iot.project.entity.externalData;

/**
 * 实时雨量数据
 * 接口：/swic/getShiShiYuLiang
 * 说明：获取虹口区各雨量监测站的实时降雨量数据
 */
public class RainData {
    
    /** 
     * 站点ID 
     * 示例：R001
     * 说明：雨量监测站唯一标识
     */
    private String stationId;
    
    /** 
     * 站点名称 
     * 示例：虹口站
     * 说明：雨量站位置名称
     */
    private String stationName;
    
    /** 
     * 数据采集时间 
     * 格式：yyyy-MM-dd HH:mm:ss
     * 示例：2024-06-01 10:00:00
     * 说明：雨量计采集数据的时间点
     */
    private String dateTime;
    
    /** 
     * 雨量值 
     * 单位：毫米（mm）
     * 示例：25.5
     * 说明：当前时段的累计降雨量
     * 阈值：1小时≥20mm为黄色预警，≥50mm为橙色预警，≥100mm为红色预警
     */
    private Double rainValue;
    
    // ==================== Getter/Setter ====================
    public String getStationId() { return stationId; }
    public void setStationId(String stationId) { this.stationId = stationId; }
    
    public String getStationName() { return stationName; }
    public void setStationName(String stationName) { this.stationName = stationName; }
    
    public String getDateTime() { return dateTime; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }
    
    public Double getRainValue() { return rainValue; }
    public void setRainValue(Double rainValue) { this.rainValue = rainValue; }
}