package com.renhang.iot.common.util;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.renhang.iot.common.util.http.HttpClientUtils;

import org.springframework.stereotype.Component;

/**
 * Token 工具类
 *
 * @author zph
 */

@Component
public class MapUtil {
	private static final String user="HK_GJAQJ";
	private static final String password="CC538CF14CC1A8E6";
	//private static final String maphttp="https://10.89.5.20:4431";
	private static final String maphttp="http://10.89.5.20:8081";
	private static final String mapTokenUrl=maphttp+"/token/get_token";
	private static final String mapAddChangeUrl=maphttp+"/token/coord_wgs84tocj";
	private static final String mapServiceUrl=maphttp+"/token/get_token_gis";
	
	/**
     * 通过账号密码获取token
     *
     * @param   （可选）
     * @return 返回值说明 （可选）
     * @throws Exception （可选）
     * @author ZPH create at 2021年12月19日
     * @since 1.0.0
     */
	 public  static String getMapTokenInfo() {
		    String tokenStr="";
	        try {
	        	if(Constants.taskFalg){
	        		JSONObject obj=new JSONObject();
	        		obj.put("user", user);
	        		obj.put("password", password);
	        		obj.put("expiration", 60);
	        		String bodyStr=HttpClientUtils.ajaxPostJson(mapTokenUrl, obj.toString());
	        		System.out.println("bodyStr=="+bodyStr);
		            JSONObject returnObj = JSONObject.parseObject(bodyStr);
		            if(returnObj!=null&&returnObj.getInteger("code")==200){
		            	String dataStr=returnObj.getString("data");
		            	JSONObject dataObj = JSONObject.parseObject(dataStr);
		            	if(dataObj!=null){
		            		tokenStr=dataObj.get("token")+"";
		            	}
		            }
		        }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return tokenStr;
	}
	
	/**
     * 通过token进行wgs1984到城建坐标的坐标转换
     *
     * @param   （可选）
     * @return 返回值说明 （可选）
     * @throws Exception （可选）
     * @author ZPH create at 2021年12月19日
     * @since 1.0.0
     */
	 public  static String getMapAddressByToken(String token,String address) {
		    String newAddress="";
	        try {
	        	if(Constants.taskFalg){
	        		JSONObject obj=new JSONObject();
	        		obj.put("data", address);
	        		String bodyStr=HttpClientUtils.ajaxPostTokenJson2(mapAddChangeUrl, obj.toString(),token);
	        		System.out.println("bodyStr=="+bodyStr);
		            JSONObject returnObj = JSONObject.parseObject(bodyStr);
		            if(returnObj!=null&&returnObj.getInteger("code")==200){
		            	newAddress=returnObj.getString("data");
		            	System.out.println("newAddress=============="+newAddress);
		            }
	        	}
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return newAddress;
	}
	
	/**
     * 地图服务地址
     *
     * @param   （可选）
     * @return 返回值说明 （可选）
     * @throws Exception （可选）
     * @author ZPH create at 2021年12月19日
     * @since 1.0.0
     */
	 public  static String getMapServiceInfo() {
		    String address="";
	        try {
	        	if(Constants.taskFalg){
	        		System.out.println("进入查询地图服务地址==============");
	        		JSONObject obj=new JSONObject();
	        		obj.put("user", user);
	        		obj.put("password", password);
	        		obj.put("expiration", 60);
	        		JSONArray ar = new JSONArray();
	        		ar.add(maphttp+"/server/rest/services/Hosted/HK_ALL_2411_yg/MapServer");
		            obj.put("requesturl",ar);
	        		String bodyStr=HttpClientUtils.ajaxPostJson(mapServiceUrl, obj.toString());
		            JSONObject returnObj = JSONObject.parseObject(bodyStr);
		            if(returnObj!=null&&returnObj.getInteger("code")==200){
		            	JSONArray dataArr=returnObj.getJSONArray("data");
		            	if(dataArr!=null){
		            		 address=dataArr.getString(0);
		            		 System.out.println("address=="+address);
		            	}
		            }
	        	}
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return address;
	    }
	
}
