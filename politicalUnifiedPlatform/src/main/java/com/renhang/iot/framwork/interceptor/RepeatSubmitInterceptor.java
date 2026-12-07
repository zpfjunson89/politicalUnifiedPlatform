package com.renhang.iot.framwork.interceptor;

import java.lang.reflect.Method;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import com.renhang.iot.common.util.CommonUtils;
import com.renhang.iot.common.util.JsonEnhancer;
import com.renhang.iot.framwork.annotation.RepeatSubmit;


/**
 * 重复数据提交拦截-拦截器
 * @author SkyHornBeast
 * 创建日期：2019年9月4日
 */

@Component
public abstract class RepeatSubmitInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request,HttpServletResponse response, Object handler) throws Exception {
		if (handler instanceof HandlerMethod) {
		    HandlerMethod handlerMethod = (HandlerMethod) handler;
		    Method method = handlerMethod.getMethod();
		    RepeatSubmit annotation = method.getAnnotation(RepeatSubmit.class);
		    if (annotation != null) {
				if (this.isRepeatSubmit(request)) {
					 CommonUtils.renderString(response,JsonEnhancer.toJson("操作太快，不允许重复提交，请稍后再试"));
				     return false;
				}
		    }
		}
		 return true;
    }

    /**
     * 验证是否重复提交由子类实现具体的防重复提交的规则
     * 
     * @param httpServletRequest
     * @return
     * @throws Exception
     */
    public abstract boolean isRepeatSubmit(HttpServletRequest request)
	    throws Exception;
}




