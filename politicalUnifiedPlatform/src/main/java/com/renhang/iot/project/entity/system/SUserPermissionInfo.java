package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 用户关联权限
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-04-23
 */
@TableName("s_user_permission_info")
public class SUserPermissionInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      public SUserPermissionInfo() {
		super();
	}

	public SUserPermissionInfo(Integer permId, Integer userId) {
		super();
		this.permId = permId;
		this.userId = userId;
	}

	/**
     * 主键
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

      /**
     * 权限id
     */
      @TableField("perm_id")
    private Integer permId;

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
    
    public Integer getPermId() {
        return permId;
    }

      public void setPermId(Integer permId) {
          this.permId = permId;
      }
    
    public Integer getUserId() {
        return userId;
    }

      public void setUserId(Integer userId) {
          this.userId = userId;
      }

    @Override
    public String toString() {
        return "SUserPermissionInfo{" +
              "id = " + id +
                  ", permId = " + permId +
                  ", userId = " + userId +
              "}";
    }
}
