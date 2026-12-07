package com.renhang.iot.framwork.annotation;

import com.fasterxml.jackson.annotation.JacksonAnnotationsInside;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.renhang.iot.framwork.hand.SensitiveInfoSerialize;
import com.renhang.iot.project.entity.enums.SensitiveType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 脱敏注解
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@JacksonAnnotationsInside
@JsonSerialize(using = SensitiveInfoSerialize.class)
public @interface Sensitive{
    /**
     * 脱敏数据类型
     */
	 SensitiveType value() default SensitiveType.PHONE;
    /**
     * 前置不需要打码的长度(仅当value为CUSTOM时生效)
     */
    int prefixNoMaskLen() default 0;
    
    /**
     * 后置不需要打码的长度(仅当value为CUSTOM时生效)
     */
    int suffixNoMaskLen() default 0;
    
    /**
     * 用什么打码(仅当value为CUSTOM时生效)
     */
    String maskStr() default "*";
}
