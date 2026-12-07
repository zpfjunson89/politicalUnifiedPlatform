package com.renhang.iot.framwork.interceptor;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Set;

@Component
public class PathBlockingFilter extends OncePerRequestFilter {
    
    // 需要拦截的路径集合
    private static final Set<String> BLOCKED_PATHS = Set.of(
        "/js/axios.min.js.map",
        "/.well-known/appspecific/com.chrome.devtools.json",
        "/js/hls.js.map"
    );
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   FilterChain chain) 
            throws ServletException, IOException {
        
        String requestPath = request.getRequestURI();
        String contextPath = request.getContextPath();
        String path = requestPath.substring(contextPath.length());
        // 检查是否需要拦截
        if (BLOCKED_PATHS.contains(path)) {
            logger.info("拦截请求request: " + path);
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("Resource not found");
            return;
        }
        
        chain.doFilter(request, response);
    }
    
}