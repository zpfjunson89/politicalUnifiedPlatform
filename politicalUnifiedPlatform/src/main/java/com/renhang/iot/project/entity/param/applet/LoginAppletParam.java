package com.renhang.iot.project.entity.param.applet;

/**
 * 登录参数
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class LoginAppletParam {
    /**
     * 手机号动态令牌
     */
    private String code;
    
    /**
     * 账号
     */
    private String account;

    /**
     * 密码
     */
    private String password;

    public LoginAppletParam() {
    }
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getAccount() {
		return account;
	}
	public void setAccount(String account) {
		this.account = account;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}


}
