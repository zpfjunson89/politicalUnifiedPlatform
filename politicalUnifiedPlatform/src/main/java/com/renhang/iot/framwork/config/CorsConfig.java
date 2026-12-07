package com.renhang.iot.framwork.config;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpMethod;
import com.renhang.iot.common.util.StringUtils;

/**
 * 跨域配置
 *
 * @author zhangpenghui
 */

@WebFilter("/*")
public class CorsConfig implements Filter {

    public CorsConfig() {
    }
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain) throws IOException, ServletException {
    	HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        // 响应标头指定 指定可以访问资源的URI路径
        String origin = request.getHeader("Origin");
        if(StringUtils.isBlank(origin)){
        	response.setHeader("Access-Control-Allow-Origin", "*");
        }else{
        	response.setHeader("Access-Control-Allow-Origin", origin);
        }
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, PUT, OPTIONS, DELETE");
        response.setHeader("Access-Control-Max-Age", "3600");
        //  设置  受支持请求标头（自定义  可以访问的请求头  例如：Token）
        response.setHeader("Access-Control-Allow-Headers", "x-requested-with,Authorization,token,Origin,Content-Type,Accept");
        // 指示的请求的响应是否可以暴露于该页面。当true值返回时它可以被暴露
        response.setHeader("Access-Control-Allow-Credentials", "true");

        /**
         * 发送两次请求
         * 第一次是 request.getMethod()=OPTIONS
         * 第二次 request.getMethod()=GET/POST。。。
         * 如果是OPTIONS请求则放行
         */
        if (HttpMethod.OPTIONS.toString().equals(request.getMethod())){
        	response.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        chain.doFilter(servletRequest,servletResponse);     
    }

    @Override
    public void init(FilterConfig filterConfig) {
    }

    @Override
    public void destroy() {
    }
}
