package com.renhang.iot.framwork.initialization;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * 容器初始化完成之后处理器
 *
 * @author zhangpenghui
 * @date 2021/4/14 15:58
 * @since v1.0.0
 */
@Component
public class InitializationRunner implements CommandLineRunner { 

	@Override
	public void run(String... args) throws Exception {
		//初始化监控列表信息
		System.out.println("初始化信息==============");
	}


	
	
	
}
