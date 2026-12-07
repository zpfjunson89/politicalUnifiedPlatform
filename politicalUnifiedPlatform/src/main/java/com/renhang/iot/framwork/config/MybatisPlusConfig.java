package com.renhang.iot.framwork.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.OptimisticLockerInnerInterceptor;

/**
 * MyBatis-Plus 插件配置
 * @author zhangpenghui
 * @date 17/12/18 下午2:24
 * @since v1.0.0
 */
@Configuration
@EnableTransactionManagement
@MapperScan("com.renhang.iot.project.mapper*")
public class MybatisPlusConfig {
	  /**
     * MyBatis-Plus 插件配置
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        
        // 🔑 关键：添加乐观锁插件
        interceptor.addInnerInterceptor(new OptimisticLockerInnerInterceptor());
        
        // 如果你还有其他插件，比如分页插件，也可以在这里添加
        // interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        
        return interceptor;
    }

}
