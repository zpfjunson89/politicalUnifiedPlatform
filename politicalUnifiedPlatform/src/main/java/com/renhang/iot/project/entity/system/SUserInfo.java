package com.renhang.iot.project.entity.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.renhang.iot.framwork.annotation.Sensitive;
import com.renhang.iot.project.entity.enums.SensitiveType;
import com.renhang.iot.project.entity.enums.UserGender;
import com.renhang.iot.project.entity.enums.UserStatus;
import com.renhang.iot.project.entity.enums.UserType;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 系统用户表
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@TableName("S_USER_INFO")
public class SUserInfo implements Serializable {

    private static final long serialVersionUID = 1L;

      /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Integer id;

      /**
     * 用户唯一标识（来自统一认证）
     */
    @TableField("auth_user_id")
    private String authUserId;

      /**
     * 账号
     */
    @TableField("ACCOUNT")
    private String account;

      /**
     * 用户名
     */
      @TableField("user_name")
    private String userName;

      /**
     * 密码（加密存储）
     */
    @TableField("PASSWORD")
    private String password;

      /**
     * 性别: 1-男 2-女 0-未知
     */
    @TableField("gender")
    private String gender;
    @TableField(exist=false)
    private String genderName;
      

    /**
     * 手机号
     */
    @TableField("mobile")
    @Sensitive(SensitiveType.PHONE)
    private String mobile;

     /**
     * 邮箱
     */
    @TableField("email")
    private String email;

      /**
     * 头像地址
     */
    @TableField("avatar")
    private String avatar;

      /**
     * 所属部门ID
     */
    @TableField("department_id")
    private String departmentId;
    @TableField(exist=false)
    private String deptName;

      /**
     * 关联人员ID（A1 组织与人员分离，对应 s_person_info.id）
     */
    @TableField("person_id")
    private Long personId;
    @TableField(exist=false)
    private String personName;
      

    /**
     * 职位
     */
    @TableField("position")
    private String position;

   /**
     * 用户类型: 管理员/普通用户/...
     */
    @TableField("user_type")
    private String userType;
    @TableField(exist=false)
    private String userTypeName;

      /**
     * 状态:  0-停用 1-启用 2-锁定
     */
    @TableField("status")
    private String status;
    @TableField(exist=false)
    private String statusName;

      /**
     * 最后登录时间
     */
    @TableField("last_login_time")
    private Date lastLoginTime;

      /**
     * 最后登录IP
     */
      @TableField("last_login_ip")
    private String lastLoginIp;

      /**
     * 登录失败次数
     */
      @TableField("login_fail_count")
    private Integer loginFailCount;

      /**
     * 用户基本信息签名数据
     */
      @TableField("sign_data_content")
    private String signDataContent;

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
      /**
       * 用户所拥有的角色
       */
      @TableField(exist=false)
      private String userRoleName;
      
   /**
    * 角色签名数据
    */
   @TableField("role_sign_data_content")
   private String roleSignDataContent;
   
   /**
    * 菜单签名数据
    */
   @TableField("menu_sign_data_content")
   private String menuSignDataContent;
   
   
   
   /**
    * 通知方式
    */
   @TableField("notify_way")
   private String notifyWay;
   
   /**
    * 微信公众号通知
    */
   @TableField("open_id")
   private String openId;
   
   
    
    public String getNotifyWay() {
    	return notifyWay;
	}
	public void setNotifyWay(String notifyWay) {
		this.notifyWay = notifyWay;
	}
	public String getOpenId() {
		return openId;
	}
	public void setOpenId(String openId) {
		this.openId = openId;
	}
	public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
          this.id = id;
    }
    
    public String getAuthUserId() {
        return authUserId;
    }

    public void setAuthUserId(String authUserId) {
          this.authUserId = authUserId;
    }
    
    public String getAccount() {
        return account;
    }

      public void setAccount(String account) {
          this.account = account;
      }
    
    public String getUserName() {
        return userName;
    }

      public void setUserName(String userName) {
          this.userName = userName;
      }
    
    public String getPassword() {
        return password;
    }

      public void setPassword(String password) {
          this.password = password;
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
    
    public String getEmail() {
        return email;
    }

      public void setEmail(String email) {
          this.email = email;
      }
    
    public String getAvatar() {
        return avatar;
    }

      public void setAvatar(String avatar) {
          this.avatar = avatar;
      }
    
    public String getDepartmentId() {
        return departmentId;
    }

      public void setDepartmentId(String departmentId) {
          this.departmentId = departmentId;
      }
    
    public String getPosition() {
        return position;
    }

      public void setPosition(String position) {
          this.position = position;
      }
    
    public String getUserType() {
        return userType;
    }

      public void setUserType(String userType) {
          this.userType = userType;
      }
    
    public String getStatus() {
        return status;
    }

      public void setStatus(String status) {
          this.status = status;
      }
    
    public Date getLastLoginTime() {
        return lastLoginTime;
    }

      public void setLastLoginTime(Date lastLoginTime) {
          this.lastLoginTime = lastLoginTime;
      }
    
    public String getLastLoginIp() {
        return lastLoginIp;
    }

      public void setLastLoginIp(String lastLoginIp) {
          this.lastLoginIp = lastLoginIp;
      }
    
    public Integer getLoginFailCount() {
        return loginFailCount;
    }

      public void setLoginFailCount(Integer loginFailCount) {
          this.loginFailCount = loginFailCount;
      }
    
    public String getSignDataContent() {
        return signDataContent;
    }

      public void setSignDataContent(String signDataContent) {
          this.signDataContent = signDataContent;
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
        return "SUserInfo{" +
              "id = " + id +
                  ", authUserId = " + authUserId +
                  ", account = " + account +
                  ", userName = " + userName +
                  ", password = " + password +
                  ", gender = " + gender +
                  ", mobile = " + mobile +
                  ", email = " + email +
                  ", avatar = " + avatar +
                  ", departmentId = " + departmentId +
                  ", position = " + position +
                  ", userType = " + userType +
                  ", status = " + status +
                  ", lastLoginTime = " + lastLoginTime +
                  ", lastLoginIp = " + lastLoginIp +
                  ", loginFailCount = " + loginFailCount +
                  ", signDataContent = " + signDataContent +
                  ", isDeleted = " + isDeleted +
                  ", createTime = " + createTime +
                  ", updateTime = " + updateTime +
                  ", createBy = " + createBy +
                  ", updateBy = " + updateBy +
                  ", remark = " + remark +
              "}";
    }
	public String getRoleSignDataContent() {
		return roleSignDataContent;
	}
	public void setRoleSignDataContent(String roleSignDataContent) {
		this.roleSignDataContent = roleSignDataContent;
	}
	public String getMenuSignDataContent() {
		return menuSignDataContent;
	}
	public void setMenuSignDataContent(String menuSignDataContent) {
		this.menuSignDataContent = menuSignDataContent;
	}
	public String getGenderName() {
		return UserGender.getValByKey(getGender());
	}
	public void setGenderName(String genderName) {
		this.genderName = genderName;
	}
	public String getUserTypeName() {
		return UserType.getValByKey(getUserType());
	}
	public void setUserTypeName(String userTypeName) {
		this.userTypeName = userTypeName;
	}
	public String getStatusName() {
		return UserStatus.getValByKey(getStatus());
	}
	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}
	public String getDeptName() {
		return deptName;
	}
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	public Long getPersonId() {
		return personId;
	}
	public void setPersonId(Long personId) {
		this.personId = personId;
	}
	public String getPersonName() {
		return personName;
	}
	public void setPersonName(String personName) {
		this.personName = personName;
	}
	public String getUserRoleName() {
		return userRoleName;
	}
	public void setUserRoleName(String userRoleName) {
		this.userRoleName = userRoleName;
	}
	
}
