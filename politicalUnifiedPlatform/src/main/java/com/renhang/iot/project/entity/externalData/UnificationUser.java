package com.renhang.iot.project.entity.externalData;

/**
 * 协同办公用户信息实体
 * 来源：区一体化协同办公平台
 */
public class UnificationUser {
    
    /** 用户ID */
    private Integer id;
    
    /** 用户账号 */
    private String userid;
    
    /** 用户姓名 */
    private String name;
    
    /** 手机号 */
    private String mobile;
    
    /** 邮箱 */
    private String email;
    
    /** 性别：1-男，2-女 */
    private String gender;
    
    /** 所属部门 */
    private String[] department;
    
    /** 职位 */
    private String position;
    
    /** 头像URL */
    private String avatarImg;
    
    // ==================== Getter/Setter ====================
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getUserid() { return userid; }
    public void setUserid(String userid) { this.userid = userid; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    public String[] getDepartment() { return department; }
    public void setDepartment(String[] department) { this.department = department; }
    
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    
    public String getAvatarImg() { return avatarImg; }
    public void setAvatarImg(String avatarImg) { this.avatarImg = avatarImg; }
}