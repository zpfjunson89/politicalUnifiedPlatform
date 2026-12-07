package com.renhang.iot.project.entity.param;


/**
 * 用户密码查询参数
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class UserPasswordInfoParam {
    
	/**
     * 主键
     */
    private Long id;
	/**
     *旧密码
     */
    private String oldPassword;
	/**
     *新密码
     */
    private String newPassword;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getOldPassword() {
		return oldPassword;
	}
	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
	}
	public String getNewPassword() {
		return newPassword;
	}
	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}
	
	
	
	
}
