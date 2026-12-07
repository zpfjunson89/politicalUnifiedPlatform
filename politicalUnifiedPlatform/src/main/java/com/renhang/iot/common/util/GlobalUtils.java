package com.renhang.iot.common.util;

import java.util.HashMap;
import java.util.Map;



/**
 * 读取工程配置文件内的配置信息，通过该类获取其中的参数
 * 主要读取以下路径文件
 * "classpath:config/bjbx.yml",
 *	"classpath:config/application.yml",
 **	"classpath:config/*.yml",
 **	"classpath:config/*.properties",
 *	"classpath:application.yml",
 *	"classpath:application.properties"
 *后续工程中若有其他方法或参数的固定获取，那么可以采用继承的方式进行扩展
 * @author SkyHornBeast
 * 创建日期：2019年6月20日
 */

public class GlobalUtils {
    private static GlobalUtils global = new GlobalUtils();
    //保存全局属性值
    private static Map<String, String> map = new HashMap<String,String>();
    //显示/隐藏
    public static final String SHOW = "1";
    public static final String HIDE = "0";
    //是/否
    public static final String YES = "1";
    public static final String NO = "0";
    //对/错
    public static final String TRUE = "true";
    public static final String FALSE = "false";
  //数据库密码解密密钥
    private static final String aesKey = "8248a8db3bf9078c1990f7b92a2786bb";
    
    public static GlobalUtils getInstance() {
	return global;
    }
    /**
     * 默认读取一下文件的配置信息
     * "classpath:config/bjbx.yml",
     *	"classpath:config/application.yml",
     **	"classpath:config/*.yml",
     **	"classpath:config/*.properties",
     *	"classpath:application.yml",
     *	"classpath:application.properties"
     * @param key
     * @return
     */
    public static String getConfig(String key) {
	String value = map.get(key);
	if (value == null){
		value = PropertiesUtils.getInstance().getProperty(key);
		map.put(key, value != null ? value : StringUtils.EMPTY);
	}
	return value;
    }
    
    /**
	 * 页面获取常量
	 * @see ${fns:getConst('YES')}
	 */
    public static Object getConst(String field) {
	try {
	    return GlobalUtils.class.getField(field).get(null);
	} catch (Exception e) {
			// 异常代表无配置，这里什么也不做
		}
		return null;
    }
    /**
     * 获得加密密码
     * @return
     */
    public static String getAesKey(){
	return aesKey;
    }
    
    /**
     * 获得项目工程名称
     * @return
     */
    public static String getProjectName(){
	return getConfig("server.servlet.context-path");
    }
    
    /**
     * 获取本管理系统路径
     * @return
     */
    public static String getAdminPath(){
	return getConfig("adminPath");
    }
}


