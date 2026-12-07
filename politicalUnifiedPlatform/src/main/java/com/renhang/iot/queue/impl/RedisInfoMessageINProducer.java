package com.renhang.iot.queue.impl;
import com.renhang.iot.common.exception.PermissionDeniedException;
import com.renhang.iot.common.util.redis.RedisCache;
import com.renhang.iot.project.entity.enums.ResultEnum;
import com.renhang.iot.queue.Producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Redis实现生产者
 *
 * @author zhangpenghui
 * @date 18/6/24 14:16
 * @since v1.0.0
 */
@Component("redisInfoMessageINProducer")
public class RedisInfoMessageINProducer implements Producer {

	@Autowired
    private RedisCache redisCache;
    /**
     * 发布信息
     *
     * @param destination
     * @param message
     */
    @Override
    public void sendMessage(String destination, String message) {
        long record =redisCache.setMessage(destination,message);
        if (record <= 0) {
            throw new PermissionDeniedException(ResultEnum.SYSTEM_ERROR.getCode(),
                    "任务发布失败：队列 " + destination + " 内容 " + message);
        }
    }
}
