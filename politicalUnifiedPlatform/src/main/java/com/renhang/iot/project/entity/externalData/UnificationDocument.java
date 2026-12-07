package com.renhang.iot.project.entity.externalData;

/**
 * 协同办公文档信息实体
 * 来源：区一体化协同办公平台
 */
public class UnificationDocument {
    
    /** 文档ID */
    private Integer id;
    
    /** 文档名称 */
    private String name;
    
    /** 文档URL */
    private String url;
    
    /** 最后修改时间 */
    private String lastModified;
    
    // ==================== Getter/Setter ====================
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    
    public String getLastModified() { return lastModified; }
    public void setLastModified(String lastModified) { this.lastModified = lastModified; }
}