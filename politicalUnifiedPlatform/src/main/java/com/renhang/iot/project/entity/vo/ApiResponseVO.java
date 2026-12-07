package com.renhang.iot.project.entity.vo;

/**
 * 开放api返回值
 */
public class ApiResponseVO<T> {

    private String message;

    private String code;

    private T data;

    public ApiResponseVO() {
    }
    public ApiResponseVO(T data) {
        this.data = data;
    }
    public ApiResponseVO(String code,T data) {
        this.code = code;
        this.data = data;
    }
    public ApiResponseVO(String code,T data,String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }


    public String getMessage() {
        return message;
    }

    public ApiResponseVO<T> setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getCode() {
        return code;
    }

    public ApiResponseVO<T> setCode(String code) {
        this.code = code;
        return this;
    }

    public T getData() {
        return data;
    }

    public ApiResponseVO<T> setData(T data) {
        this.data = data;
        return this;
    }

    @Override
    public String toString() {
        return "ApiResponse{" +
                ", message='" + message + '\'' +
                ", message='" + code + '\'' +
                ", data=" + data +
                '}';
    }
}
