package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 部门组织架构表
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@TableName("S_DEPARTMENT_INFO")
public class SDepartmentInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键ID
     */
      @TableId(value = "id", type = IdType.INPUT)
    private String id;

      /**
     * 父部门ID
     */
      @TableField("parent_id")
    private String parentId;

      /**
     * 部门名称
     */
      @TableField("name")
    private String name;

      /**
     * 部门编码
     */
      @TableField("code")
    private String code;

      /**
     * 部门类型: 水务中心/堤防处/应急管理局/城运中心
     */
      @TableField("dept_type")
    private String deptType;

      /**
     * 部门负责人ID
     */
      @TableField("manager_id")
    private Integer managerId;

      /**
     * 排序号
     */
      @TableField("sort_order")
    private Integer sortOrder;

      /**
     * 状态: 1-启用 0-停用
     */
      @TableField("status")
    private String status;

      /**
     * 是否有子部门: 1-有 0-无
     */
      @TableField("has_child")
    private Integer hasChild;
      
      /**
       * 子节点
       */
      @TableField(exist = false)
      private List<SDepartmentInfo> children = new ArrayList<SDepartmentInfo>();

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
     * 备注
     */
      @TableField("remark")
    private String remark;
      
      
    @TableField(exist = false)
    private Integer userCount;
    
    public String getId() {
        return id;
    }

      public void setId(String id) {
          this.id = id;
      }
    
    public String getParentId() {
        return parentId;
    }

      public void setParentId(String parentId) {
          this.parentId = parentId;
      }
    
    public String getName() {
        return name;
    }

      public void setName(String name) {
          this.name = name;
      }
    
    public String getCode() {
        return code;
    }

      public void setCode(String code) {
          this.code = code;
      }
    
    public String getDeptType() {
        return deptType;
    }

      public void setDeptType(String deptType) {
          this.deptType = deptType;
      }
    
    public Integer getManagerId() {
        return managerId;
    }

      public void setManagerId(Integer managerId) {
          this.managerId = managerId;
      }
    
    public Integer getSortOrder() {
        return sortOrder;
    }

      public void setSortOrder(Integer sortOrder) {
          this.sortOrder = sortOrder;
      }
    
    public String getStatus() {
        return status;
    }

      public void setStatus(String status) {
          this.status = status;
      }
    
    public Integer getHasChild() {
        return hasChild;
    }

      public void setHasChild(Integer hasChild) {
          this.hasChild = hasChild;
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
    
    public String getRemark() {
        return remark;
    }

      public void setRemark(String remark) {
          this.remark = remark;
      }

    @Override
    public String toString() {
        return "SDepartmentInfo{" +
              "id = " + id +
                  ", parentId = " + parentId +
                  ", name = " + name +
                  ", code = " + code +
                  ", deptType = " + deptType +
                  ", managerId = " + managerId +
                  ", sortOrder = " + sortOrder +
                  ", status = " + status +
                  ", hasChild = " + hasChild +
                  ", isDeleted = " + isDeleted +
                  ", createTime = " + createTime +
                  ", updateTime = " + updateTime +
                  ", remark = " + remark +
              "}";
    }

	public List<SDepartmentInfo> getChildren() {
		return children;
	}

	public void setChildren(List<SDepartmentInfo> children) {
		this.children = children;
	}

	public Integer getUserCount() {
		return userCount;
	}

	public void setUserCount(Integer userCount) {
		this.userCount = userCount;
	}
}
