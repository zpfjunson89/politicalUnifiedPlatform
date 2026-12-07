package com.renhang.iot.project.entity.param;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * 登录参数
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class LoginUser implements Serializable{

		private static final long serialVersionUID = 1L;
		
	  	public LoginUser() {
			super();
		}


	/**
     * 用户ID
     */
    private Long id;

    /**
     * 用户名
     */
    private String account;

    /**
     * 密码
     */
    private String password;

    /**
     * TOKEN令牌
     */
    private String accessToken;
    /**
     * 用户手机号
     */
    private String phoneNumber;


    private String roleName;

    private Boolean hasPeople;
    
    /**
     * avatar
     */
    private String avatar;


    public String getRoleName() {
        return roleName;
    }

    public LoginUser setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }

  
    public Long getId() {
        return id;
    }

    public LoginUser setId(Long id) {
        this.id = id;
        return this;
    }


    public String getPassword() {
        return password;
    }

    public LoginUser setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public LoginUser setAccessToken(String accessToken) {
        this.accessToken = accessToken;
        return this;
    }

 

    public Boolean getHasPeople() {
        return hasPeople;
    }

    public LoginUser setHasPeople(Boolean hasPeople) {
        this.hasPeople = hasPeople;
        return this;
    }

    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        LoginUser loginUser = (LoginUser) o;

        return accessToken != null ? accessToken.equals(loginUser.accessToken) : loginUser.accessToken == null;
    }

    @Override
    public int hashCode() {
        return accessToken != null ? accessToken.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "LoginUser{" +
                ", password='" + password + '\'' +
                ", accessToken='" + accessToken + '\'' +
                '}';
    }

	public String getAvatar() {
		return avatar;
	}

	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}



	public String getPhoneNumber() {
		return phoneNumber;
	}


	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}


	public String getAccount() {
		return account;
	}


	public void setAccount(String account) {
		this.account = account;
	}
}
