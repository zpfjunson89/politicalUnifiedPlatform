package com.renhang.iot.queue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import java.util.concurrent.Executor;

/**
 * Redis消息队列监听器
 *
 * @author zhuzhongpei
 * @date 18/6/24 14:24
 * @since v1.0.0
 */
@Component
public class RedisMessageQueueListener {
    
    private final Logger logger = LoggerFactory.getLogger(getClass());
    
    @Autowired
    @Qualifier("redisInfoMessageOutConsumer")
    private Consumer consumer;
 

    @Autowired
    @Qualifier("iotCoreExecutor")
    private Executor executor;


    public void listenerMqttWeatherMessage(){
    	logger.info("=========weather============");
        executor.execute(() -> {
            while (true) {
				/*
				 * String message1 = redisCache.removeMessage(Constants.MQTT_MESSAGE_WEATHER);
				 * consumer.onMessage(message1,MqttMessageEnum.CODE_0001.getKey());
				 */
            }
        });
    }
   
   
}
