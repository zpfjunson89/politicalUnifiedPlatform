package com.renhang.iot.project.entity.externalData;

/**
 * 最大1小时雨量数据
 * 接口：/swic/getYuLiangMax1Hour
 * 说明：获取指定时间段内各站点的最大1小时累计雨量
 */
public class MaxRainData {
    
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
     * 统计开始时间 
     * 格式：yyyy-MM-dd HH:mm:ss
     * 示例：2024-06-01 09:00:00
     * 说明：最大雨量统计周期的开始时间
     */
    private String startTime;
    
    /** 
     * 统计结束时间 
     * 格式：yyyy-MM-dd HH:mm:ss
     * 示例：2024-06-01 10:00:00
     * 说明：最大雨量统计周期的结束时间
     */
    private String endTime;
    
    /** 
     * 累计雨量值 
     * 单位：毫米（mm）
     * 示例：45.0
     * 说明：统计周期内的最大1小时累计雨量
     */
    private Double rainValue;
    
    // ==================== Getter/Setter ====================
    public String getStationId() { return stationId; }
    public void setStationId(String stationId) { this.stationId = stationId; }
    
    public String getStationName() { return stationName; }
    public void setStationName(String stationName) { this.stationName = stationName; }
    
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
    
    public Double getRainValue() { return rainValue; }
    public void setRainValue(Double rainValue) { this.rainValue = rainValue; }
}