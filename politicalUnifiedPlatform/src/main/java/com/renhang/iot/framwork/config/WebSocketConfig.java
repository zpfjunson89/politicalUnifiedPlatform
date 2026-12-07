package com.renhang.iot.framwork.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.server.standard.ServerEndpointExporter;

/**
 * @author 47081
 * @version 1.0
 * @description websocket配置
 * @date 2020/6/28
 */
@Configuration
@EnableWebSocket
public class WebSocketConfig{
    /**
     * 用于扫描带有@ServerEndpoint的注解成为websocket
     *
     * @return
     */
    @Bean
    public ServerEndpointExporter serverEndpointExporter() {
        return new ServerEndpointExporter();
    }
}
