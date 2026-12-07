package com.renhang.iot.project.entity.enums;

import org.springframework.http.HttpStatus;

/**
 * @author zhangpenghui
 * @date 17/12/7 20:06
 * @since v1.0.0
 */
public enum ResultEnum {
    SUCCESS(HttpStatus.OK.value(), "成功"),
    PARAM_ERROR(HttpStatus.BAD_REQUEST.value(), "参数不合法"),
    NAME_OR_PWD_ERROR(HttpStatus.UNAUTHORIZED.value(), "用户名或密码不正确"),
    SYSTEM_ERROR(HttpStatus.INTERNAL_SERVER_ERROR.value(), "系统异常，请联系管理员"),
    NO_PERMISSIONS(HttpStatus.UNAUTHORIZED.value(), "没有权限"),
    UN_AVAILABLE(HttpStatus.UNAUTHORIZED.value(), "服务已被停用，请联系运营商"),
    FORBIDDEN(HttpStatus.UNAUTHORIZED.value(), "用户已被停用，请联系管理员");
    private Integer code;

    private String messages;

    ResultEnum(Integer code, String message) {
        this.code = code;
        this.messages = message;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessages() {
        return messages;
    }

    public void setMessages(String messages) {
        this.messages = messages;
    }
}
