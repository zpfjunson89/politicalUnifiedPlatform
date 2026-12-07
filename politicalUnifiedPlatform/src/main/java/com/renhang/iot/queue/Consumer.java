package com.renhang.iot.queue;

/**
 * 消费者
 *
 * @author zhangpenghui
 * @date 18/4/14 17:36
 * @since v1.0.0
 */
public interface Consumer {

    /**
     * 消费抓取结果
     *
     * @param message
     */
    void onMessage(String message);
    /**
     * 消费抓取结果
     *
     * @param message
     */
    void onMessage(String message,String falg);
}
