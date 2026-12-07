package com.renhang.iot.project.entity.vo;

import java.util.List;

import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.entity.system.SRoleInfo;

/**
 * @author 
 * @date 2018-11-23
 */
public class TokenUserVo {


	 public TokenUserVo() {
			super();
	 }
	 
	 public TokenUserVo(String id, String account, String password,String userName) {
		super();
		this.id = id;
		this.account = account;
		this.userName = userName;
		this.password = password;
	 }

	 private  String id;
	 private  String account;
	 private  String userName;
	  
	 private  String sex;
	 private  String password;
	 private  String avatar;

	  
    /**
     * 拥有的菜单权限
    */
    private List<SMenuInfo> menuList;
		  
    /**
     * 拥有的角色权限
    */
    private List<SRoleInfo> roleList;
		  
		  
		  
	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

		public String getId() {
			return id;
		}
	
		public void setId(String id) {
			this.id = id;
		}
	

	
		public String getSex() {
			return sex;
		}
	
		public void setSex(String sex) {
			this.sex = sex;
		}
	
		public String getAvatar() {
			return avatar;
		}
	
		public void setAvatar(String avatar) {
			this.avatar = avatar;
		}
	
		public void setPassword(String password) {
			this.password = password;
		}

		public String getPassword() {
			return password;
		}
	
		public String getAccount() {
			return account;
		}
	
		public void setAccount(String account) {
			this.account = account;
		}

		public List<SMenuInfo> getMenuList() {
			return menuList;
		}

		public void setMenuList(List<SMenuInfo> menuList) {
			this.menuList = menuList;
		}

		public List<SRoleInfo> getRoleList() {
			return roleList;
		}

		public void setRoleList(List<SRoleInfo> roleList) {
			this.roleList = roleList;
		}


			

}
