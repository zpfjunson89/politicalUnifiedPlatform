package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 角色菜单关联表
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@TableName("S_ROLE_MENU_INFO")
public class SRoleMenuInfo implements Serializable {

    private static final long serialVersionUID = 1L;
    

      public SRoleMenuInfo() {
		super();
	}


	public SRoleMenuInfo(Integer menuId, Integer roleId) {
		super();
		this.menuId = menuId;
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
     * 菜单ID
     */
      @TableField("menu_id")
    private Integer menuId;

   
    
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
    
    public Integer getMenuId() {
        return menuId;
    }

      public void setMenuId(Integer menuId) {
          this.menuId = menuId;
      }
    
   
    @Override
    public String toString() {
        return "SRoleMenuInfo{" +
              "id = " + id +
                  ", roleId = " + roleId +
                  ", menuId = " + menuId +
              "}";
    }
}
