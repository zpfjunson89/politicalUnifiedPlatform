package com.renhang.iot.project.entity.param;

/**
 * 登录参数
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class LoginParam {
    /**
     * 账号
     */
    private String account;

    /**
     * 密码
     */
    private String password;


    public LoginParam() {
    }



    public String getPassword() {
        return password;
    }

    public LoginParam setPassword(String password) {
        this.password = password;
        return this;
    }

    @Override
    public String toString() {
        return "LoginParam{" +
                ", password='" + password + '\'' +
                '}';
    }


	public String getAccount() {
		return account;
	}



	public void setAccount(String account) {
		this.account = account;
	}
}
