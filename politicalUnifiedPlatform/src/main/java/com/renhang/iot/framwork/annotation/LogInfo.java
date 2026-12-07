

package com.renhang.iot.framwork.annotation;
import java.lang.annotation.*;

import com.renhang.iot.project.entity.enums.LogInfoOperationType;

/**
 * @author  zph
 * 接口日志注解
 * 创建日期：2020-5-24 12:56
 */
@Target({ ElementType.PARAMETER, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LogInfo {
    /**功能的方法名称**/
    public String name() default "";

    /**所属模块名称**/
    public String modelName() default "政法委统一门户管理平台";


    /**日志类型**/
    public LogInfoOperationType logType() default LogInfoOperationType.access;

    /**定义接口类型, system:系统内部接口, xcx:小程序, other:其他接口**/
    public enum InterfaceType{system, xcx,other};

    /**接口类型**/
    public LogInfo.InterfaceType interfaceType() default  LogInfo.InterfaceType.system;

    /**定义接口功能, normal:普通类型, data:数据接口, other:其他接口**/
    public enum InterfaceFunction{normal, data, other};

    /**接口功能**/
    public LogInfo.InterfaceFunction interfaceFunction() default  LogInfo.InterfaceFunction.normal;

    
    /**下面字段要判断返回结果是成功还是失败 start 2020-06-09 **/
    /**要判断响应的数据是josn还是文件流，先预留着，默认json**/
    public enum contentTypeEnum{json, stream}
    public contentTypeEnum contentType() default contentTypeEnum.json;
    /**需要判断的成功的字段名称**/
    public String checkSuccessFieldName() default "";
    /**需要判断的成功的字段值**/
    public String checkSuccessFieldValue() default "";
    /**上面字段要判断返回结果是成功还是失败 end 2020-06-09 **/

   
}
