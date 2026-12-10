package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.framwork.annotation.Sensitive;
import com.renhang.iot.project.entity.enums.SensitiveType;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 人员档案表（A1 组织与人员分离）
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-12-09
 */
@TableName("s_person_info")
public class SPersonInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 人员编号
     */
    @TableField("person_no")
    private String personNo;

    /**
     * 姓名
     */
    @TableField("name")
    private String name;

    /**
     * 性别: 1-男 2-女 0-未知
     */
    @TableField("gender")
    private String gender;

    /**
     * 手机号（加密存储）
     */
    @TableField("mobile")
    @Sensitive(SensitiveType.PHONE)
    private String mobile;

    /**
     * 办公电话
     */
    @TableField("phone")
    private String phone;

    /**
     * 邮箱
     */
    @TableField("email")
    private String email;

    /**
     * 证件号（加密存储）
     */
    @TableField("id_card")
    @Sensitive(SensitiveType.ID_CARD)
    private String idCard;

    /**
     * 所属组织ID，关联 S_DEPARTMENT_INFO.id
     */
    @TableField("org_id")
    private String orgId;

    /**
     * 职务
     */
    @TableField("position")
    private String position;

    /**
     * 人员类型: 1-公务员 2-事业 3-聘用 4-其他
     */
    @TableField("person_type")
    private String personType;

    /**
     * 状态: 1-在职 0-离职
     */
    @TableField("status")
    private String status;

    /**
     * 排序号
     */
    @TableField("sort_order")
    private Integer sortOrder;

    /**
     * 是否删除: 1-是 0-否（软删）
     */
    @TableField("is_deleted")
    private Integer isDeleted;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField("update_time")
    private Date updateTime;

    /**
     * 创建人
     */
    @TableField("create_by")
    private String createBy;

    /**
     * 更新人
     */
    @TableField("update_by")
    private String updateBy;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 所属组织名称（联查展示）
     */
    @TableField(exist = false)
    private String orgName;

    /**
     * 关联账号数量（联查展示）
     */
    @TableField(exist = false)
    private Integer accountCount;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPersonNo() {
        return personNo;
    }

    public void setPersonNo(String personNo) {
        this.personNo = personNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getOrgId() {
        return orgId;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getPersonType() {
        return personType;
    }

    public void setPersonType(String personType) {
        this.personType = personType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Integer sortOrder) {
        this.sortOrder = sortOrder;
    }

    public Integer getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Integer isDeleted) {
        this.isDeleted = isDeleted;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public Integer getAccountCount() {
        return accountCount;
    }

    public void setAccountCount(Integer accountCount) {
        this.accountCount = accountCount;
    }

    /**
     * 性别名称（展示用）
     */
    public String getGenderName() {
        if ("1".equals(gender)) {
            return "男";
        } else if ("2".equals(gender)) {
            return "女";
        }
        return "未知";
    }

    /**
     * 人员类型名称（展示用）
     */
    public String getPersonTypeName() {
        if (personType == null) {
            return "";
        }
        switch (personType) {
            case "1":
                return "公务员";
            case "2":
                return "事业";
            case "3":
                return "聘用";
            case "4":
                return "其他";
            default:
                return "";
        }
    }

    /**
     * 状态名称（展示用）
     */
    public String getStatusName() {
        return "1".equals(status) ? "在职" : "离职";
    }

    @Override
    public String toString() {
        return "SPersonInfo{" +
                "id = " + id +
                ", personNo = " + personNo +
                ", name = " + name +
                ", orgId = " + orgId +
                ", status = " + status +
                ", isDeleted = " + isDeleted +
                "}";
    }
}
