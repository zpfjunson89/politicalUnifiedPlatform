package com.renhang.iot.project.entity.externalData;

/**
 * 积水统计数据
 * 接口：/swic/getJiShuiJianCe_xy
 * 说明：获取积水监测点的多维度统计信息
 */
public class JiShuiStatData {
    
    // ==================== 基础信息 ====================
    
    /** 
     * 站点ID 
     * 示例：J001
     */
    private String stationId;
    
    /** 
     * 站点名称 
     * 示例：广中路地道
     */
    private String stationName;
    
    /** 
     * 数据采集时间 
     * 格式：yyyy-MM-dd HH:mm:ss
     */
    private String dateTime;
    
    // ==================== 积水数据 ====================
    
    /** 
     * 积水深度 
     * 单位：厘米（cm）
     * 示例：8.5
     */
    private Double waterLevel;
    
    /** 
     * 分类级别 
     * 示例：黄色预警
     * 说明：根据积水深度自动分类的预警级别
     */
    private String flLevel;
    
    /** 
     * 积水状态 
     * 取值：0-无积水，1-有积水
     */
    private String jishuiStatus;
    
    /** 
     * 站点状态 
     * 说明：监测点设备的运行状态
     */
    private Double state;
    
    // ==================== 来源和分类 ====================
    
    /** 
     * 来源单位 
     * 示例：市排水管理处
     */
    private String dataSource;
    
    /** 
     * 区域 
     * 示例：虹口区
     */
    private String quyu;
    
    /** 
     * 类型 
     * 示例：积水监测点
     */
    private String type;
    
    /** 
     * 类别 
     * 示例：自动监测
     */
    private String sqtype;
    
    // ==================== 坐标信息 ====================
    
    /** 
     * 标注级别 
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
    
    // ==================== Getter/Setter ====================
    public String getStationId() { return stationId; }
    public void setStationId(String stationId) { this.stationId = stationId; }
    
    public String getStationName() { return stationName; }
    public void setStationName(String stationName) { this.stationName = stationName; }
    
    public String getDateTime() { return dateTime; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }
    
    public Double getWaterLevel() { return waterLevel; }
    public void setWaterLevel(Double waterLevel) { this.waterLevel = waterLevel; }
    
    public String getFlLevel() { return flLevel; }
    public void setFlLevel(String flLevel) { this.flLevel = flLevel; }
    
    public String getJishuiStatus() { return jishuiStatus; }
    public void setJishuiStatus(String jishuiStatus) { this.jishuiStatus = jishuiStatus; }
    
    public Double getState() { return state; }
    public void setState(Double state) { this.state = state; }
    
    public String getDataSource() { return dataSource; }
    public void setDataSource(String dataSource) { this.dataSource = dataSource; }
    
    public String getQuyu() { return quyu; }
    public void setQuyu(String quyu) { this.quyu = quyu; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public String getSqtype() { return sqtype; }
    public void setSqtype(String sqtype) { this.sqtype = sqtype; }
    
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
}