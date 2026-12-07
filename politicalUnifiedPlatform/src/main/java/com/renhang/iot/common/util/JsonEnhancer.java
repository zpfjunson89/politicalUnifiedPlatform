package com.renhang.iot.common.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * JSON 处理工具类
 *
 * @author zhangpenghui
 * @date 17/12/7 20:19
 * @since v1.0.0
 */
public class JsonEnhancer {
    // 日期格式不许修改
    private static final String DATE_TIME = "yyyy-MM-ddHH:mm:ss";
    private static final String TIME = "HH:mm";
    private static Gson gson = new GsonBuilder().setDateFormat(DATE_TIME).create();
    private static Gson gson2 = new GsonBuilder().serializeNulls().setDateFormat(TIME).create();
    /**
	 * 
	* json字符串转list
	* @author  create at 2017年12月22日 下午2:14:39 
	* @since 2.0.0
	* @param jsonStr
	* @return List<?>
	 */
	public static List<?> jsonToList(String jsonStr) {
		List<?> objList = null;
		if (gson != null) {
			java.lang.reflect.Type type = new com.google.gson.reflect.TypeToken<List<?>>() {}.getType();
			objList = gson.fromJson(jsonStr, type);
		}
		return objList;
	}
    /**
     * 把JSON字符串转换成对象
     *
     * @param json
     * @param o
     * @param <T>
     * @return
     */
    public static <T> T fromJson(String json, Class<T> o) {
        return gson.fromJson(json, o);
    }
    /**
	 * 
	* 类转json
	* @author zph create at 2017年12月22日 下午2:13:20 
	* @since 2.0.0
	* @param ts
	* @return String
	 */
	public static String objectToJson(Object ts) {
		String jsonStr = null;
		if (gson != null) {
			jsonStr = gson.toJson(ts);
		}
		return jsonStr;
	}
	/**
	 * 
	* 方法描述 json串转Map
	* @author  create at 2017年12月22日 下午2:15:08 
	* @since 2.0.0
	* @param jsonStr
	* @return Map<?, ?>
	 */
	public static Map<?, ?> jsonToMap(String jsonStr) {
		Map<?, ?> objMap = null;
		if (gson != null) {
			java.lang.reflect.Type type = new com.google.gson.reflect.TypeToken<Map<?, ?>>() {}.getType();
			objMap = gson.fromJson(jsonStr, type);
		}
		return objMap;
	}
	 /**
     * 将json对象转换为HashMap
     * @param json
     * @return
     */
	@SuppressWarnings("unchecked")
	public static Map<String, Object> parseJSON2Map(String jsonStr){ 
		Map<String, Object> map = new HashMap<String, Object>(); 
		JSONObject json = JSONObject.parseObject(jsonStr); 
		for(Object k : json.keySet()){ 
			Object v = json.get(k); 
			if(v instanceof JSONArray){ 
				List<Map<String, Object>> list = new ArrayList<Map<String,Object>>(); 
				Iterator<Object> it = ((JSONArray)v).iterator(); 
				while(it.hasNext()){ 
					JSONObject json2 = (JSONObject)it.next(); 
					list.add(parseJSON2Map(json2.toString())); 
				} 
				map.put(k.toString(), list); 
			} else { 
				map.put(k.toString(), v); 
			}
		} 
		return map; 
	}  
	/**
	 * 
	* 根据key获取json中value值
	* @author  create at 2017年12月22日 下午2:16:30 
	* @since 2.0.0
	* @param jsonStr
	* @param key
	* @return Object
	 */
	public static Object getJsonValue(String jsonStr, String key) {
		Object rulsObj = null;
		Map<?, ?> rulsMap = jsonToMap(jsonStr);
		if (rulsMap != null && rulsMap.size() > 0) {
			rulsObj = rulsMap.get(key);
		}
		return rulsObj;
	}
    /**
     * 把JSON字符串转换成复杂对象
     *
     * @param json
     * @param type
     * @param <T>
     * @return
     */
    public static <T> T fromJson(String json, Type type) {
        return gson.fromJson(json, type);
    }

    /**
     * 把对象转换成JSON字符串
     *
     * @param o
     * @return
     */
    public static String toJson(Object o) {
        return gson.toJson(o);
    }

    /**
     * 吧对象转换成JSOON字符串(日期格式 HH:mm)
     * @param o
     * @return
     */
    public static String toJson2(Object o) {
        return gson2.toJson(o);
    }

    /**
     * 把JSON字符串转换成对象 (日期格式 HH:mm)
     *
     * @param json
     * @param o
     * @param <T>
     * @return
     */
    public static <T> T fromJson2(String json, Class<T> o) {
        return gson2.fromJson(json, o);
    }

    /**
     * 把JSON字符串转换成复杂对象 (日期格式 HH:mm)
     *
     * @param json
     * @param type
     * @param <T>
     * @return
     */
    public static <T> T fromJson2(String json, Type type) {
        return gson2.fromJson(json, type);
    }
    
    
    /** 
     * List<T> 转 json 保存到数据库 
     */ 
    public static <T> String listToJson(List<T> ts) { 
        String jsons = JSON.toJSONString(ts); 
        return jsons; 
    } 
 
    /** 
     * json 转 List<T> 
     */ 
    public static <T> List<T> jsonToList(String jsonString, Class<T> clazz) { 
        List<T> ts = (List<T>) JSONArray.parseArray(jsonString, clazz); 
        return ts; 
    } 
}
