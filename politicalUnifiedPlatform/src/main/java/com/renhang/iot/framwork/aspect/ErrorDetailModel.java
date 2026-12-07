package com.renhang.iot.framwork.aspect;
import java.io.Serializable;

import com.renhang.iot.common.util.ExceptionUtils;


/**
 * Copyright (C), 2021-2099
 * @Author: lix
 * @Date: 2021/3/19 5:46 下午
 * @Description: 错误详情 ,为了记录详情日志使用的
 * @Version: V1.0.0
 */

public class ErrorDetailModel<T> implements Serializable {
    private static final long serialVersionUID = 726451750502592531L;
    /**
     * 错误详情
     */
    private String errorDetail;
    /**
     * 原始返回结果
     */
    private T result;

    /**
     *  构造方法
     * @param e 异常
     * @param result
     */
    public  ErrorDetailModel(Throwable e, T result){
        this.errorDetail = ExceptionUtils.getStackTraceAsString(e);
        this.result = result;
    }

    /**
     * 异常信息
     * @param errorDetail
     * @param result
     */
    public  ErrorDetailModel(String errorDetail, T result){
        this.errorDetail = errorDetail;
        this.result = result;
    }

	public String getErrorDetail() {
		return errorDetail;
	}

	public void setErrorDetail(String errorDetail) {
		this.errorDetail = errorDetail;
	}

	public T getResult() {
		return result;
	}

	public void setResult(T result) {
		this.result = result;
	}


}
