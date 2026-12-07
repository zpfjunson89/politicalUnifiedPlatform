package com.renhang.iot.framwork.executor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * @author zhangpenghui
 * @date 18/3/1 11:13
 * @since v1.0.0
 */
@Component
public class ExecutorService {

   
    private static int CORE_POOL_SIZE;
    private static int MAX_POOL_SIZE;
    private static int KEEP_ALIVE_TIME;
    private static int BLOCKING_QUEUE_SIZE;
    @Value("${executor.core.pool.size}")
    public  void setCORE_POOL_SIZE(int cORE_POOL_SIZE) {
    	ExecutorService.CORE_POOL_SIZE = cORE_POOL_SIZE;
	}
    @Value("${executor.max.pool.size}")
	public  void setMAX_POOL_SIZE(int mAX_POOL_SIZE) {
    	ExecutorService.MAX_POOL_SIZE = mAX_POOL_SIZE;
	}
    @Value("${executor.keep.alive.time}")
	public  void setKEEP_ALIVE_TIME(int kEEP_ALIVE_TIME) {
    	ExecutorService.KEEP_ALIVE_TIME = kEEP_ALIVE_TIME;
	}
    @Value("${executor.blocking.queue.size}")
	public  void setBLOCKING_QUEUE_SIZE(int bLOCKING_QUEUE_SIZE) {
    	ExecutorService.BLOCKING_QUEUE_SIZE = bLOCKING_QUEUE_SIZE;
	}

	private final String THREAD_NAME_PREFIX = "iot-core-pool-";

    /**
     * 初始化线程池
     *
     * @return
     */
    @Bean
    public Executor iotCoreExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        // 初始化线程数
        executor.setCorePoolSize(CORE_POOL_SIZE);
        // 最大线程数
        executor.setMaxPoolSize(MAX_POOL_SIZE);
        // 线程空闲时间
        executor.setKeepAliveSeconds(KEEP_ALIVE_TIME);
        // 线程阻塞队列
        executor.setQueueCapacity(BLOCKING_QUEUE_SIZE);
        // 线程名称前缀
        executor.setThreadNamePrefix(THREAD_NAME_PREFIX);
        // 超出阻塞队列最大数的线程执行策略
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        // 初始化线程池
        executor.initialize();

        return executor;
    }
}
