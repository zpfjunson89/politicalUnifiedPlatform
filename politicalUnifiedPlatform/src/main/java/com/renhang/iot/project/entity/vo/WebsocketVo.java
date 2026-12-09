package com.renhang.iot.project.entity.vo;



/**
 * WebSocket 消息对象（验签告警、系统通知）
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
