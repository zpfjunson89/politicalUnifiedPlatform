package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 用户角色关联表
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@TableName("S_USER_ROLE_INFO")
public class SUserRoleInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      public SUserRoleInfo() {
		super();
	}

	public SUserRoleInfo(Integer roleId, Integer userId) {
		super();
		this.roleId = roleId;
		this.userId = userId;
	}

	/**
     * 主键ID
     */
      @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Integer id;

      /**
     * 用户ID
     */
      @TableField("user_id")
    private Integer userId;

      /**
     * 角色ID
     */
      @TableField("role_id")
    private Integer roleId;

    
    
    public Integer getId() {
        return id;
    }

      public void setId(Integer id) {
          this.id = id;
      }
    
    public Integer getUserId() {
        return userId;
    }

      public void setUserId(Integer userId) {
          this.userId = userId;
      }
    
    public Integer getRoleId() {
        return roleId;
    }

      public void setRoleId(Integer roleId) {
          this.roleId = roleId;
      }
    
  
    @Override
    public String toString() {
        return "SUserRoleInfo{" +
              "id = " + id +
                  ", userId = " + userId +
                  ", roleId = " + roleId +
              "}";
    }
}
