package com.renhang.iot.queue;

/**
 * 生产者
 *
 * @author zhangpenghui
 * @date 18/4/14 17:36
 * @since v1.0.0
 */
public interface Producer {

    /**
     * 发布信息
     *
     * @param destination
     * @param message
     */
    void sendMessage(String destination, String message);
}
