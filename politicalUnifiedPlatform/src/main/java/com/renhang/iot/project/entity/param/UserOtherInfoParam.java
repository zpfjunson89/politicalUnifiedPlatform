package com.renhang.iot.project.entity.param;

import java.util.List;

/**
 * 用户状态查询参数
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class UserOtherInfoParam {
    
    
	 /**
     * 主键
     */
    private Long id;
	/**
     * 状态：1可用，0不可用
     */
    private String status;
    
    private List<String> selectArray;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public List<String> getSelectArray() {
		return selectArray;
	}
	public void setSelectArray(List<String> selectArray) {
		this.selectArray = selectArray;
	}
	
	
	
	
}
