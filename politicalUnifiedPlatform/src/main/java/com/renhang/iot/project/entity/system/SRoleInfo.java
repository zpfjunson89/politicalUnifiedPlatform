package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.project.entity.enums.RoleType;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 系统角色表
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@TableName("S_ROLE_INFO")
public class SRoleInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键ID
     */
      @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Integer id;

      /**
     * 角色编码
     */
      @TableField("role_code")
    private String roleCode;

      /**
     * 角色名称
     */
      @TableField("role_name")
    private String roleName;

      /**
     * 角色类型: 水务中心/堤防处/应急管理局/城运中心
     */
      @TableField("role_type")
    private String roleType;
      @TableField(exist=false)
      private String roleTypeName;

      /**
     * 数据权限范围: 1-全部 2-本部门 3-本部门及子部门 4-自定义
     */
      @TableField("data_scope")
    private String dataScope;

      /**
     * 状态: 1-启用 0-停用
     */
      @TableField("status")
    private String status;

      /**
     * 排序号
     */
      @TableField("sort_order")
    private Long sortOrder;

      /**
     * 是否系统内置: 1-是 0-否
     */
      @TableField("is_system")
    private Integer isSystem;

      /**
     * 是否删除: 1-是 0-否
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
    @TableField(exist = false)
    private Integer userCount;
    
    public Integer getId() {
        return id;
    }

      public void setId(Integer id) {
          this.id = id;
      }
    
    public String getRoleCode() {
        return roleCode;
    }

      public void setRoleCode(String roleCode) {
          this.roleCode = roleCode;
      }
    
    public String getRoleName() {
        return roleName;
    }

      public void setRoleName(String roleName) {
          this.roleName = roleName;
      }
    
    public String getRoleType() {
        return roleType;
    }

      public void setRoleType(String roleType) {
          this.roleType = roleType;
      }
    
    public String getDataScope() {
        return dataScope;
    }

      public void setDataScope(String dataScope) {
          this.dataScope = dataScope;
      }
    
    public String getStatus() {
        return status;
    }

      public void setStatus(String status) {
          this.status = status;
      }
    
    public Long getSortOrder() {
        return sortOrder;
    }

      public void setSortOrder(Long sortOrder) {
          this.sortOrder = sortOrder;
      }
    
    public Integer getIsSystem() {
        return isSystem;
    }

      public void setIsSystem(Integer isSystem) {
          this.isSystem = isSystem;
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

    @Override
    public String toString() {
        return "SRoleInfo{" +
              "id = " + id +
                  ", roleCode = " + roleCode +
                  ", roleName = " + roleName +
                  ", roleType = " + roleType +
                  ", dataScope = " + dataScope +
                  ", status = " + status +
                  ", sortOrder = " + sortOrder +
                  ", isSystem = " + isSystem +
                  ", isDeleted = " + isDeleted +
                  ", createTime = " + createTime +
                  ", updateTime = " + updateTime +
                  ", createBy = " + createBy +
                  ", updateBy = " + updateBy +
                  ", remark = " + remark +
              "}";
    }

	public String getRoleTypeName() {
		return RoleType.getValByKey(getRoleType());
	}

	public void setRoleTypeName(String roleTypeName) {
		this.roleTypeName = roleTypeName;
	}

	/**
	 * 数据范围名称（A2 数据权限，展示用）
	 */
	public String getDataScopeName() {
		if (dataScope == null) {
			return "全部数据";
		}
		switch (dataScope) {
			case "2":
				return "本部门";
			case "3":
				return "本部门及子部门";
			case "4":
				return "自定义部门";
			case "1":
			default:
				return "全部数据";
		}
	}

	public Integer getUserCount() {
		return userCount;
	}

	public void setUserCount(Integer userCount) {
		this.userCount = userCount;
	}
}
