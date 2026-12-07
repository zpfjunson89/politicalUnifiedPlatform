package com.renhang.iot.queue.impl;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.queue.Consumer;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;


/**
 * Redis实现消费者==消息通知
 *
 * @author zhangpenghui
 * @date 18/6/24 14:22
 * @since v1.0.0
 */
@Component("redisInfoMessageOutConsumer")
public class RedisInfoMessageOutConsumer implements Consumer {
	
    /**
     * 消费抓取结果
     *
     * @param message
     */
	@Async("iotCoreExecutor")
	@Override
    public void onMessage(String message,String falg) {
		if(StringUtils.isBlank(message)){
			return;
		}
    	
    }



	@Override
	@Async("iotCoreExecutor")
	public void onMessage(String message) {

	}
}
