package com.renhang.iot.task;
import java.util.Date;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;




/**
 * 异步任务
 *该功能通常用于处理那些非核心任务，比如购物的流水信息、邮件功能、短信功能等，该技术最大程度的实现了与应用程序的解耦
 * @author zhangpenghui
 * @date 18/6/25 16:32
 * @since v1.0.0
 */
@Component
public class AsyncTask {
	private final Logger logger = LoggerFactory.getLogger(getClass());


	 


	
	/**
     * 
     * 异步
     */
	@Async
    public void asyncMHumanMatchSearchPushInfo(){
		logger.info("[{}]异步，信息为：[{}]",new Date());
		try {
			
		} catch (Exception e) {
		    // 处理异常
			e.printStackTrace();
		}
    }
	
}
