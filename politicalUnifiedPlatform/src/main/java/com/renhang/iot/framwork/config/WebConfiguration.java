package com.renhang.iot.framwork.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

import com.renhang.iot.common.util.Constants;
import com.renhang.iot.framwork.interceptor.RepeatSubmitInterceptor;
import com.renhang.iot.framwork.interceptor.TokenInterceptor;

/**
 * @author zhangpenghui
 * @date 17/12/18 下午2:24
 * @since v1.0.0
 */
@Configuration
public class WebConfiguration  implements WebMvcConfigurer {
	

	@Autowired    
	 private RepeatSubmitInterceptor submitInterceptor;
	 @Autowired    
	 private TokenInterceptor tokenInterceptor;

	 
	/**
	 * 自定义拦截规则
	 */
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		    
			List<String>patterns=new ArrayList<String>();
			patterns.add("/");//统一认证跳转登录页面1
			patterns.add("/authenticationLogin");//统一认证跳转登录页面2
			
			//iot后端
			patterns.add("/selfLogin");//跳转登录页面路径
			patterns.add("/iot/loginInfo/verifyLogin");//后台登录
			patterns.add("/district/**");//区平台统一认证登录
			patterns.add("/iot/redirect/**");//后台相关跳转
			
		
			patterns.add("/*.html");
			patterns.add("/*.htm");
			patterns.add("/**/*.css");
			patterns.add("/**/*.js");
			patterns.add("/**/*.png");
			patterns.add("/**/*.jpg");
			patterns.add("/**/*.jpeg");
			patterns.add("/css/**");
			patterns.add("/favicon.ico");
			patterns.add("/swagger-ui/**");//swagger
			patterns.add("/api-docs/**");//swagger
			
			
		   //验证是否登录
		   registry.addInterceptor(tokenInterceptor).addPathPatterns("/**").excludePathPatterns(patterns);
		   //验证是否频繁提交
		   registry.addInterceptor(submitInterceptor).addPathPatterns("/**").excludePathPatterns(patterns);
		   
	}

	  @Override
	  public void addResourceHandlers(ResourceHandlerRegistry registry) {   
	    	/**
			 * @Description: 对文件的路径进行配置,创建一个虚拟路径/Path/** ，即只要在<img src="/Path/picName.jpg" />便可以直接引用图片
			 *这是图片的物理路径  "file:/+本地图片的地址"
			 * @Date： Create in 14:08 2017/12/20
			 */
		    registry.addResourceHandler("/iot/picture/**").addResourceLocations("file:"+Constants.configPath+"/picture/");
		    registry.addResourceHandler("/iot/file/**").addResourceLocations("file:"+Constants.configPath+"/file/");

	    	registry.addResourceHandler("/**").addResourceLocations("classpath:/static/");
			
   
	   }
	
	 
}  

