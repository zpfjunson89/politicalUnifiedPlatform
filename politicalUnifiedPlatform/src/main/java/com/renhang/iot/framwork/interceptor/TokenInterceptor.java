package com.renhang.iot.framwork.interceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.renhang.iot.common.util.CommonUtils;
import com.renhang.iot.common.util.TokenAppletUtils;
import com.renhang.iot.common.util.TokenObtainUtils;
import com.renhang.iot.project.entity.vo.ApiResponseVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
 
/**
 * 登录时 验证地址  ----- 拦截器
 * @version 1.0
 * @author:**
 * @date:2020/3/20
 */
@Component
public class TokenInterceptor implements HandlerInterceptor {

	@Autowired
    private ObjectMapper objectMapper;
	@Autowired
    private TokenObtainUtils tokenObtainUtils;
	@Autowired
    private TokenAppletUtils tokenAppletUtils;
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response,Object handler)throws Exception{
		//验证token是否有效
		Boolean fa=false;
		Boolean isMob=isMobile(request);
		System.out.println("访问地址：====="+request.getRequestURI());
		System.out.println("判断是否是手机端：====="+isMob);
		if(isMob) {
			fa=tokenAppletUtils.checkTokenEffective(request);
		}else {
			fa=tokenObtainUtils.checkTokenEffective(request);
		}
		if(fa) {
			 //更新token有效期
			 if(isMob) {
				 tokenAppletUtils.updateTokenEffectiveTime(request);
			 }else {
				 tokenObtainUtils.updateTokenEffectiveTime(request);
			 }
			 return true; 
		}else{
			CommonUtils.renderString(response, objectMapper.writeValueAsString(new ApiResponseVO<String>("201","身份异常，请重新登录")));
			return false;
		 }
	}
	
	private static boolean isMobile(HttpServletRequest request) {
	    String userAgent = request.getHeader("User-Agent");
	    if (userAgent == null) {
	        return false;
	    }
	    String lowerUA = userAgent.toLowerCase();
	    // 识别微信小程序环境（包括 PC 和手机）
	    if (lowerUA.contains("micromessenger")) {
	        return true;  // 所有微信小程序都算作"移动端"
	    }
	    // 原有的移动设备关键词
	    String[] mobileKeywords = {
	        "android", "iphone", "ipad", "ipod", 
	        "blackberry", "windows phone", "opera mini", 
	        "iemobile", "kindle", "silk", "webos"
	    };
	    for (String keyword : mobileKeywords) {
	        if (lowerUA.contains(keyword)) {
	            return true;
	        }
	    }
	    return false;
	}
	
}