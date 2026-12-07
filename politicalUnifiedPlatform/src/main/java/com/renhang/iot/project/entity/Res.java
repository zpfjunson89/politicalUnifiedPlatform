package com.renhang.iot.project.entity;


/**
 * @author zhangpenghui
 * @date 17/12/8 15:58
 * @since v1.0.0
 */
public class Res<T> {

    private Integer code;

    private String messages;

    private T data;
    private T data1;

    private Long count;

    public Res() {
    }

    public Res(Integer code, String messages) {
        this.code = code;
        this.messages = messages;
    }

    public Res(Integer code, String messages, T data) {
        this.code = code;
        this.messages = messages;
        this.data = data;
    }

    public Res(T data, long recordsTotal) {
        this.data = data;
        this.count = recordsTotal;
    }

    public Res(T data, T data1) {
        this.data = data;
        this.data1 = data1;
    }

    public Integer getCode() {
        return code;
    }

    public Res<T> setCode(Integer code) {
        this.code = code;
        return this;
    }

    public String getMessages() {
        return messages;
    }

    public Res<T> setMessages(String messages) {
        this.messages = messages;
        return this;
    }

    public T getData() {
        return data;
    }

    public Res<T> setData(T data) {
        this.data = data;
        return this;
    }

    public T getData1() {
        return data1;
    }

    public void setData1(T data1) {
        this.data1 = data1;
    }

    public Long getCount() {
        return count;
    }

    public Res<T> setCount(Long count) {
        this.count = count;
        return this;
    }

    @Override
    public String toString() {
        return "Res{" +
                "code=" + code +
                ", messages='" + messages + '\'' +
                ", data=" + data +
                ", count=" + count +
                '}';
    }
}
