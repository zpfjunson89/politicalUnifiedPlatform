package com.renhang.iot.project.entity.vo;



/**
 * 图表统计-舆情数据趋势
 *
 * @author zhangpenghui
 * @date 18/6/20 17:15
 * @since v1.0.0
 */
public class WebsocketVo {

	public WebsocketVo() {
		super();
	}
	
	
	public WebsocketVo(String type, String message) {
		super();
		this.type = type;
		this.message = message;
	}

	//01 篡改弹窗提示
	private String type;
	
	private String message;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	
	

	
	
	
    
}
