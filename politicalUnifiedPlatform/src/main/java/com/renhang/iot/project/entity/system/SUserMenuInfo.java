package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 用户关联菜单
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-04-23
 */
@TableName("s_user_menu_info")
public class SUserMenuInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      public SUserMenuInfo() {
		super();
	}

	public SUserMenuInfo(Integer menuId, Integer userId) {
		super();
		this.menuId = menuId;
		this.userId = userId;
	}

	/**
     * 主键
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

      /**
     * 菜单id
     */
      @TableField("menu_id")
    private Integer menuId;

      /**
     * 用户id
     */
      @TableField("user_id")
    private Integer userId;
    
    public Integer getId() {
        return id;
    }

      public void setId(Integer id) {
          this.id = id;
      }
    
    public Integer getMenuId() {
        return menuId;
    }

      public void setMenuId(Integer menuId) {
          this.menuId = menuId;
      }
    
    public Integer getUserId() {
        return userId;
    }

      public void setUserId(Integer userId) {
          this.userId = userId;
      }

    @Override
    public String toString() {
        return "SUserMenuInfo{" +
              "id = " + id +
                  ", menuId = " + menuId +
                  ", userId = " + userId +
              "}";
    }
}
