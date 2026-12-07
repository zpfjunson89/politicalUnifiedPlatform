package com.renhang.iot.project.entity.enums;

/**
 * 
* @Description: 错误枚举类
* @author  create at 2017年12月22日 下午1:27:29
* @since 2.0.0
 */
public enum AppResultEnum {
	RESULT_CODE_0000 ("0000","处理成功"),
	RESULT_CODE_1002 ("1002","参数错误"),
	RESULT_CODE_1003 ("1003","必填参数不完整"),
	RESULT_CODE_1004 ("1004","无法获取访问来源ip"),
	RESULT_CODE_1005 ("1005","访问IP不在授权ip白名单中"),
	RESULT_CODE_1006 ("1006","访问地址为空"),
	RESULT_CODE_1007 ("1007","token已过期"),
	RESULT_CODE_1008 ("1008","格式错误,反馈时间格式为yyyy-MM-dd HH:mm:ss"),
	RESULT_CODE_1009 ("1009","调用接口失败"),
	RESULT_CODE_1010 ("1010","解析接口失败"),
	
	
	
	RESULT_CODE_9999 ("9999","处理失败");
	
	
	
	
	private String key;
	private String val;
	
	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getVal() {
		return val;
	}

	public void setVal(String val) {
		this.val = val;
	}

	private AppResultEnum(String key,String val){
		this.key=key;
		this.val=val;
	}
}
