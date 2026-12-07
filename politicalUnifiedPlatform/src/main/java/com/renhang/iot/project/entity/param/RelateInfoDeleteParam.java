package com.renhang.iot.project.entity.param;


/**
 * 用户菜单删除参数
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class RelateInfoDeleteParam {
    
	public RelateInfoDeleteParam() {
		super();
	}
	public RelateInfoDeleteParam(String userId, String type) {
		super();
		this.userId = userId;
		this.type = type;
	}
	public RelateInfoDeleteParam(int roleId, String type) {
		super();
		this.roleId = roleId;
		this.type = type;
	}
	public RelateInfoDeleteParam(String userId, int excludeId) {
		super();
		this.userId = userId;
		this.excludeId = excludeId;
	}
	/**
     * 用户id
     */
    private String userId;
	/**
     * 类型
     */
    private String type;
    /**
     * 角色id
     */
    private int roleId;
    /**
     * 排除id
     */
    private int excludeId;
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public int getRoleId() {
		return roleId;
	}
	public void setRoleId(int roleId) {
		this.roleId = roleId;
	}
	public int getExcludeId() {
		return excludeId;
	}
	public void setExcludeId(int excludeId) {
		this.excludeId = excludeId;
	}
	
	
}
