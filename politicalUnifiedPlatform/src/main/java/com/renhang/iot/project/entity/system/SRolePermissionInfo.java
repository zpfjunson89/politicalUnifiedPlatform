package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 角色权限关联表
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@TableName("S_ROLE_PERMISSION_INFO")
public class SRolePermissionInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      public SRolePermissionInfo() {
		super();
	}


	public SRolePermissionInfo(Integer permId, Integer roleId) {
		super();
		this.permId = permId;
		this.roleId = roleId;
	}


	/**
     * 主键ID
     */
      @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Integer id;

      /**
     * 角色ID
     */
      @TableField("role_id")
    private Integer roleId;

      /**
     * 权限ID
     */
      @TableField("perm_id")
    private Integer permId;

    
    
    public Integer getId() {
        return id;
    }

      public void setId(Integer id) {
          this.id = id;
      }
    
    public Integer getRoleId() {
        return roleId;
    }

      public void setRoleId(Integer roleId) {
          this.roleId = roleId;
      }
    
    public Integer getPermId() {
        return permId;
    }

      public void setPermId(Integer permId) {
          this.permId = permId;
      }
    
  
    @Override
    public String toString() {
        return "SRolePermissionInfo{" +
              "id = " + id +
                  ", roleId = " + roleId +
                  ", permId = " + permId +
              "}";
    }
}
