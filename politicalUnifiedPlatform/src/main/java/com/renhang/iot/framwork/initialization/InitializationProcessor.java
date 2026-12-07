package com.renhang.iot.framwork.initialization;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.renhang.iot.queue.RedisMessageQueueListener;

import jakarta.annotation.PostConstruct;

/**
 * 容器初始化完成之后处理器
 *
 * @author zhangpenghui
 * @date 18/4/14 15:58
 * @since v1.0.0
 */
@Component
public class InitializationProcessor {
	@Autowired
    private RedisMessageQueueListener redisMessageQueueListener;

    /**
     * Spring容器初始化完成之后回调
     */
    @PostConstruct
    public void afterPropertiesSet() {
        // 耗时任务
        ScheduledThreadPoolExecutor executor = new ScheduledThreadPoolExecutor(5);
        executor.schedule(() -> {
        	//启动监听message消息===mqtt订阅消息后放在redis中，这步骤就是去监听redis，读取redis
        	redisMessageQueueListener.listenerMqttWeatherMessage();    	
        }, 2, TimeUnit.SECONDS);
        executor.shutdown();
    }
}
