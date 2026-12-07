package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

/**
 * <p>
 * 用户排除菜单权限和操作权限表
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-04-23
 */
@TableName("s_user_exclude_info")
public class SUserExcludeInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 用户排除菜单和操作表
     */
      @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

      /**
     * 用户ID
     */
      @TableField("user_id")
    private Integer userId;

      /**
     * 被排除的ID
     */
      @TableField("exclude_id")
    private Integer excludeId;

      /**
     * 排除类型 00菜单 01操作
     */
      @TableField("exclude_type")
    private String excludeType;
    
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
    
    public Integer getExcludeId() {
        return excludeId;
    }

      public void setExcludeId(Integer excludeId) {
          this.excludeId = excludeId;
      }
    
    public String getExcludeType() {
        return excludeType;
    }

      public void setExcludeType(String excludeType) {
          this.excludeType = excludeType;
      }

    @Override
    public String toString() {
        return "SUserExcludeInfo{" +
              "id = " + id +
                  ", userId = " + userId +
                  ", excludeId = " + excludeId +
                  ", excludeType = " + excludeType +
              "}";
    }
}
