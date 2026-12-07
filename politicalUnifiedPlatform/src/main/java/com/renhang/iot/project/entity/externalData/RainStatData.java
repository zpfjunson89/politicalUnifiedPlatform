package com.renhang.iot.project.entity.externalData;

/**
 * 雨量统计数据
 * 接口：/swic/getShiShiYuLiangTJ_xy
 * 说明：获取雨量站的多维度统计信息，包含区域、来源、类别等
 */
public class RainStatData {
    
    // ==================== 基础信息 ====================
    
    /** 
     * 站点ID 
     * 示例：R001
     */
    private String stationId;
    
    /** 
     * 站点名称 
     * 示例：虹口站
     */
    private String stationName;
    
    /** 
     * 数据采集时间 
     * 格式：yyyy-MM-dd HH:mm:ss
     */
    private String dateTime;
    
    // ==================== 雨量数据 ====================
    
    /** 
     * 雨量值 
     * 单位：毫米（mm）
     */
    private Double rainValue;
    
    // ==================== 地理信息 ====================
    
    /** 
     * 区域 
     * 示例：虹口区
     * 说明：监测点所属行政区域
     */
    private String quyu;
    
    /** 
     * 街镇 
     * 示例：北外滩街道
     * 说明：监测点所属街道/镇
     */
    private String jz;
    
    /** 
     * 水利片 
     * 示例：苏州河水利片
     * 说明：监测点所属水利分区
     */
    private String slp;
    
    // ==================== 分类信息 ====================
    
    /** 
     * 来源单位 
     * 示例：市排水管理处
     * 说明：数据来源单位
     */
    private String dataSource;
    
    /** 
     * 类别 
     * 示例：自动站
     * 说明：监测站类别
     */
    private String sqtype;
    
    /** 
     * 类型 
     * 示例：雨量站
     * 说明：监测点类型
     */
    private String type;
    
    // ==================== 坐标信息 ====================
    
    /** 
     * 标注级别 
     * 说明：地图标注级别
     */
    private Double bzjb;
    
    /** 
     * X坐标（经纬度） 
     * 说明：经度
     */
    private Double xx;
    
    /** 
     * Y坐标（经纬度） 
     * 说明：纬度
     */
    private Double yy;
    
    /** 
     * X坐标（2000坐标系） 
     * 说明：国家2000坐标系经度
     */
    private Double xx2000;
    
    /** 
     * Y坐标（2000坐标系） 
     * 说明：国家2000坐标系纬度
     */
    private Double yy2000;
    
    /** 
     * 是否正在降雨 
     * 取值：0-否，1-是
     * 说明：当前是否正在降雨
     */
    private Double isRaining;
    
    // ==================== Getter/Setter ====================
    public String getStationId() { return stationId; }
    public void setStationId(String stationId) { this.stationId = stationId; }
    
    public String getStationName() { return stationName; }
    public void setStationName(String stationName) { this.stationName = stationName; }
    
    public String getDateTime() { return dateTime; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }
    
    public Double getRainValue() { return rainValue; }
    public void setRainValue(Double rainValue) { this.rainValue = rainValue; }
    
    public String getQuyu() { return quyu; }
    public void setQuyu(String quyu) { this.quyu = quyu; }
    
    public String getJz() { return jz; }
    public void setJz(String jz) { this.jz = jz; }
    
    public String getSlp() { return slp; }
    public void setSlp(String slp) { this.slp = slp; }
    
    public String getDataSource() { return dataSource; }
    public void setDataSource(String dataSource) { this.dataSource = dataSource; }
    
    public String getSqtype() { return sqtype; }
    public void setSqtype(String sqtype) { this.sqtype = sqtype; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public Double getBzjb() { return bzjb; }
    public void setBzjb(Double bzjb) { this.bzjb = bzjb; }
    
    public Double getXx() { return xx; }
    public void setXx(Double xx) { this.xx = xx; }
    
    public Double getYy() { return yy; }
    public void setYy(Double yy) { this.yy = yy; }
    
    public Double getXx2000() { return xx2000; }
    public void setXx2000(Double xx2000) { this.xx2000 = xx2000; }
    
    public Double getYy2000() { return yy2000; }
    public void setYy2000(Double yy2000) { this.yy2000 = yy2000; }
    
    public Double getIsRaining() { return isRaining; }
    public void setIsRaining(Double isRaining) { this.isRaining = isRaining; }
}