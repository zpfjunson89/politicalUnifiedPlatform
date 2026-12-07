package com.renhang.iot.project.entity.externalData;

/**
 * 协同办公部门信息实体
 * 来源：区一体化协同办公平台
 */
public class UnificationDepartment {
    
    /** 部门ID */
    private Integer id;
    
    /** 部门名称 */
    private String name;
    
    /** 父部门ID */
    private Integer parentId;
    
    /** 是否有子部门：0-否，1-是 */
    private Integer hasChild;
    
    /** 是否已删除：0-否，1-是 */
    private Integer isDeleted;
    
    // ==================== Getter/Setter ====================
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Integer getParentId() { return parentId; }
    public void setParentId(Integer parentId) { this.parentId = parentId; }
    
    public Integer getHasChild() { return hasChild; }
    public void setHasChild(Integer hasChild) { this.hasChild = hasChild; }
    
    public Integer getIsDeleted() { return isDeleted; }
    public void setIsDeleted(Integer isDeleted) { this.isDeleted = isDeleted; }
}