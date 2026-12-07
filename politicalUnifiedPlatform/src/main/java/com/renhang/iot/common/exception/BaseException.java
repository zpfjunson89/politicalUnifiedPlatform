
package com.renhang.iot.common.exception;
/**
 * @author zhangpenghui
 * @date 18/5/22 16:19
 * @since v1.0.0
 */
public class BaseException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private Integer code;

    private String messages;

    public BaseException() {
    }

    public BaseException(Integer code, String messages) {
        this.code = code;
        this.messages = messages;
    }

    public Integer getCode() {
        return code;
    }

    public BaseException setCode(Integer code) {
        this.code = code;
        return this;
    }

    public String getMessages() {
        return messages;
    }

    public BaseException setMessages(String messages) {
        this.messages = messages;
        return this;
    }

    @Override
    public String toString() {
        return "BaseException{" +
                "code='" + code + '\'' +
                ", messages='" + messages + '\'' +
                '}';
    }
}
