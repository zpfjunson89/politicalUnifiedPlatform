package com.renhang.iot.common.util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.renhang.iot.common.util.http.HttpClientUtils;
/**
 * 区湖数据工具类
 *
 * @author zhangpenghui
 * @date 18/7/17 16:14
 * @since v1.0.0
 */
@Component
public class DistrictLakeUtils {
	
	private static final Logger logger = LoggerFactory.getLogger(DistrictLakeUtils.class);
	//地址
	private static final String lakeHost="http://172.25.177.164:6007";
	//获取token
    private static final String authToken="/auth/tokens";
    //Token传入方式
    private static final  String  postToken="/api/rest";
   
    private  static String appKey;
    private  static String appSecret;
    private  static String contents;
    @Value("${district.lake.appKey}")
    public  void setAppKey(String appKey) {
    	DistrictLakeUtils.appKey = appKey;
	}
    @Value("${district.lake.appSecret}")
	public  void setAppSecret(String appSecret) {
		DistrictLakeUtils.appSecret = appSecret;
	}
    @Value("${district.lake.contents}")
	public  void setContents(String contents) {
		DistrictLakeUtils.contents = contents;
	}
	/**
     * 获取token
     * @param data
     * @return
     */
    public String getToken() {    
    	String token="";   
        try {
        	if(Constants.taskFalg){
        		String url=lakeHost+authToken+"?appKey="+appKey+"&appSecret="+appSecret;
        		String response = HttpClientUtils.get(url);
        		JSONObject returnObj = JSONObject.parseObject(response);
        		if(returnObj!=null&&"1".equals(returnObj.getString("code"))){
        			JSONObject reObj = returnObj.getJSONObject("data");
        			if(reObj!=null) {
        				 token=reObj.get("token")+"";
        			}
                }
        	}
        } catch (Exception e) {
            logger.error("获取token", e);
        }
        return token;
    }
    /**
     * 获取目录列表
     * @param data
     * @return
     */
    public JSONArray getContentsList(String token,int page,int size) {    
        try {
        	if(Constants.taskFalg){
        		String url=lakeHost+postToken+contents+"?page="+page+"&size="+size;
        		String response = HttpClientUtils.parsmsGet3(url,token,"UTF-8");
        		JSONObject returnObj = JSONObject.parseObject(response);
        		if(returnObj!=null&&"1".equals(returnObj.getString("code"))){
        			JSONObject reObj = returnObj.getJSONObject("data");
        			if(reObj!=null) {
        				JSONArray contentArray=reObj.getJSONArray("content");
        				return contentArray;
        			}
                }
        	}
        } catch (Exception e) {
            logger.error("获取目录列表", e);
        }
        return null;
    }
	
}
