package com.renhang.iot.project.entity.param;


/**
 * 用户密码查询参数
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class RoleMenuInfoParam {
	
    
	public RoleMenuInfoParam() {
		super();
	}
	
	public RoleMenuInfoParam(Integer roleId) {
		super();
		this.roleId = roleId;
	}




	public RoleMenuInfoParam(Integer roleId, String type) {
		super();
		this.roleId = roleId;
		this.type = type;
	}




	/**
     * 角色id
     */
    private Integer roleId;
    /**
     * 菜单类型 01 菜单 02 按钮
     */
    private String type;

	
	
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Integer getRoleId() {
		return roleId;
	}
	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}



	
	
	
}
