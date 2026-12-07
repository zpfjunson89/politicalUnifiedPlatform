package com.renhang.iot.common.util;


import java.util.HashMap;
import org.apache.http.HttpEntity;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import cn.hutool.http.Header;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpStatus;
import cn.hutool.json.JSONUtil;




/**
 * 公共函数 微信小程序或者公众号
 *
 * @author zhangpenghui
 * @date 18/2/6 17:49
 * @since v1.0.0
 */
public class WXInfoUtils {
    
	/**
	 * 获取token
	 */
    public static JSONObject getAccessToken(String baseUrl,String appId,String appSecret) throws Exception {
        String url = baseUrl+"/cgi-bin/token";
        url += "?appid="+appId;//appid
        url += "&secret="+appSecret;//appSecret
        url += "&grant_type=client_credential";
        String res = null;
        CloseableHttpClient httpClient = HttpClientBuilder.create().build();
        // DefaultHttpClient();
        HttpGet httpget = new HttpGet(url);    //GET方式
        CloseableHttpResponse response = null;
        // 配置信息
        RequestConfig requestConfig = RequestConfig.custom()          // 设置连接超时时间(单位毫秒)
                .setConnectTimeout(5000)                    // 设置请求超时时间(单位毫秒)
                .setConnectionRequestTimeout(5000)             // socket读写超时时间(单位毫秒)
                .setSocketTimeout(5000)                    // 设置是否允许重定向(默认为true)
                .setRedirectsEnabled(false).build();           // 将上面的配置信息 运用到这个Get请求里
        httpget.setConfig(requestConfig);                         // 由客户端执行(发送)Get请求
        response = httpClient.execute(httpget);                   // 从响应模型中获取响应实体
        HttpEntity responseEntity = response.getEntity();
        if (responseEntity != null) {
            res = EntityUtils.toString(responseEntity);
        }
        // 释放资源
        if (httpClient != null) {
            httpClient.close();
        }
        if (response != null) {
            response.close();
        }
        JSONObject jo = JSON.parseObject(res);
        return jo;
        
    }
    /**
	 * 公众号通过token获取所有的公众号openid
	 */
    public static JSONObject getWXOfficiaOpenId(String baseUrl,String token) throws Exception {
        String url = baseUrl+"/cgi-bin/user/get";
        url += "?access_token="+token;
        //url += "&next_openid=NEXT_OPENID";
        String res = null;
        CloseableHttpClient httpClient = HttpClientBuilder.create().build();
        // DefaultHttpClient();
        HttpGet httpget = new HttpGet(url);    //GET方式
        CloseableHttpResponse response = null;
        // 配置信息
        RequestConfig requestConfig = RequestConfig.custom()          // 设置连接超时时间(单位毫秒)
                .setConnectTimeout(5000)                    // 设置请求超时时间(单位毫秒)
                .setConnectionRequestTimeout(5000)             // socket读写超时时间(单位毫秒)
                .setSocketTimeout(5000)                    // 设置是否允许重定向(默认为true)
                .setRedirectsEnabled(false).build();           // 将上面的配置信息 运用到这个Get请求里
        httpget.setConfig(requestConfig);                         // 由客户端执行(发送)Get请求
        response = httpClient.execute(httpget);                   // 从响应模型中获取响应实体
        HttpEntity responseEntity = response.getEntity();
        if (responseEntity != null) {
            res = EntityUtils.toString(responseEntity);
        }
        // 释放资源
        if (httpClient != null) {
            httpClient.close();
        }
        if (response != null) {
            response.close();
        }
        JSONObject jo = JSON.parseObject(res);
        return jo;
        
    }
    /**
	 * 公众号通过token和openid获取unionid
	 */
    public static JSONObject getWXUnionId(String baseUrl,String token,String officiaOpenId) throws Exception {
        String url = baseUrl+"/cgi-bin/user/info";
        url += "?access_token="+token;
        url += "&openid="+officiaOpenId;
        url += "&lang=zh_CN";
        String res = null;
        CloseableHttpClient httpClient = HttpClientBuilder.create().build();
        // DefaultHttpClient();
        HttpGet httpget = new HttpGet(url);    //GET方式
        CloseableHttpResponse response = null;
        // 配置信息
        RequestConfig requestConfig = RequestConfig.custom()          // 设置连接超时时间(单位毫秒)
                .setConnectTimeout(5000)                    // 设置请求超时时间(单位毫秒)
                .setConnectionRequestTimeout(5000)             // socket读写超时时间(单位毫秒)
                .setSocketTimeout(5000)                    // 设置是否允许重定向(默认为true)
                .setRedirectsEnabled(false).build();           // 将上面的配置信息 运用到这个Get请求里
        httpget.setConfig(requestConfig);                         // 由客户端执行(发送)Get请求
        response = httpClient.execute(httpget);                   // 从响应模型中获取响应实体
        HttpEntity responseEntity = response.getEntity();
        if (responseEntity != null) {
            res = EntityUtils.toString(responseEntity);
        }
        // 释放资源
        if (httpClient != null) {
            httpClient.close();
        }
        if (response != null) {
            response.close();
        }
        JSONObject jo = JSON.parseObject(res);
        return jo;
        
    }
    
    /**
  	 * 小程序获取openid和session_key（如果没有绑定公众号，那只有这个了）
  	 */
      public static JSONObject getCode2session(String baseUrl,String code,String appId,String appSecret) throws Exception {
        String url = baseUrl+"/sns/jscode2session";
        url += "?appid="+appId;//自己的appid
        url += "&secret="+appSecret;//自己的appSecret
        url += "&js_code=" + code;
        url += "&grant_type=authorization_code";
        url += "&connect_redirect=1";
        String res = null;
        CloseableHttpClient httpClient = HttpClientBuilder.create().build();
        // DefaultHttpClient();
        HttpGet httpget = new HttpGet(url);    //GET方式
        CloseableHttpResponse response = null;
        // 配置信息
        RequestConfig requestConfig = RequestConfig.custom()          // 设置连接超时时间(单位毫秒)
                .setConnectTimeout(5000)                    // 设置请求超时时间(单位毫秒)
                .setConnectionRequestTimeout(5000)             // socket读写超时时间(单位毫秒)
                .setSocketTimeout(5000)                    // 设置是否允许重定向(默认为true)
                .setRedirectsEnabled(false).build();           // 将上面的配置信息 运用到这个Get请求里
        httpget.setConfig(requestConfig);                         // 由客户端执行(发送)Get请求
        response = httpClient.execute(httpget);                   // 从响应模型中获取响应实体
        HttpEntity responseEntity = response.getEntity();
        if (responseEntity != null) {
            res = EntityUtils.toString(responseEntity);
        }
        // 释放资源
        if (httpClient != null) {
            httpClient.close();
        }
        if (response != null) {
            response.close();
        }
        JSONObject jo = JSON.parseObject(res);
        return jo;

    }
      /**
    	 * 小程序获取openid和session_key（如果没有绑定公众号，那只有这个了）
    	 */
        public static JSONObject getPhoneByCode(String baseUrl,String code,String token) throws Exception {
          String result = null;
          // 接口调用凭证：accessToken
          String url = baseUrl+"/wxa/business/getuserphonenumber?access_token=" + token;
          HashMap<String, Object> requestParam = new HashMap<>();
          // 手机号调用凭证
          requestParam.put("code", code);
          // 发送post请求读取调用微信接口获取openid用户唯一标识
          String jsonStr = JSONUtil.toJsonStr(requestParam);
          HttpResponse response = HttpRequest.post(url)
                  .header(Header.CONTENT_ENCODING, "UTF-8")
                  // 发送json数据需要设置contentType
                  .header(Header.CONTENT_TYPE, "application/x-www-form-urlencoded")
                  .body(jsonStr)
                  .execute();
          if (response.getStatus() == HttpStatus.HTTP_OK) {
              result = response.body();
          }
          JSONObject jo = JSON.parseObject(result);
          return jo;

      }
     
        /**
    	 * 小获取小程序 URL Link，适用于短信、邮件、网页、微信内等拉起小程序的业务场景。目前仅针对国内非个人主体的小程序开放
    	 */
        public static JSONObject generateUrllink(String baseUrl,String token,String path,String query) throws Exception {
          String result = null;
          // 接口调用凭证：accessToken
          String url = baseUrl+"/wxa/generate_urllink?access_token=" + token;
          // 构建请求参数（直接从前端传入，或手动构建）
          HashMap<String, Object> requestParam = new HashMap<>();
          // 必需参数：页面路径
          requestParam.put("path", path);
          // 可选参数：页面参数
          requestParam.put("query", query);
          // 可选参数：失效类型（0-永久，1-指定天数，2-指定时间戳）
          requestParam.put("expire_type", 0);
          // 当expire_type=1时，指定N天后失效
          requestParam.put("expire_interval", 1);
          // 关键：指定环境版本
          // "develop" - 开发版
          // "trial" - 体验版  
          // "release" - 正式版（默认）
          requestParam.put("env_version", "release");
          // 发送post请求
          String jsonStr = JSONUtil.toJsonStr(requestParam);
          System.out.println("发送post请求==="+jsonStr);
          HttpResponse response = HttpRequest.post(url)
                  .header(Header.CONTENT_ENCODING, "UTF-8")
                  // 发送json数据需要设置contentType
                  .header(Header.CONTENT_TYPE, "application/json")
                  .body(jsonStr)
                  .execute();
          if (response.getStatus() == HttpStatus.HTTP_OK) {
              result = response.body();
          }
          JSONObject jo = JSON.parseObject(result);
          return jo;

      }
        
        /**
         * 调用微信接口生成加密 URL Scheme
         * @param code 业务参数
         * @return 加密 Scheme 链接 (weixin://dl/business/?t=xxxxx)
         */
    @SuppressWarnings("serial")
	public static String generateEncryptedScheme(String baseUrl,String token,String path,String query) {
            try {
            	 String result = null;
                // 1. 调用微信生成 scheme 接口
                String url = baseUrl+"/wxa/generatescheme?access_token=" + token;
                
                // 2. 构建请求参数
                JSONObject params = new JSONObject();
                params.put("jump_wxa", new JSONObject() {{
                    put("path", path);  // 小程序页面路径
                    put("query", query);  
                    put("env_version", "release");// 传递的参数
                }});
                params.put("is_expire", false);     // false=不设有效期
                params.put("expire_type", 0);       // 0=长期有效（需企业认证）
                
                // 3. 发送请求
                HttpResponse response = HttpRequest.post(url)
                        .header(Header.CONTENT_ENCODING, "UTF-8")
                        // 发送json数据需要设置contentType
                        .header(Header.CONTENT_TYPE, "application/json")
                        .body(params.toString())
                        .execute();
                if (response.getStatus() == HttpStatus.HTTP_OK) {
                     result = response.body();
                }
                JSONObject jo = JSON.parseObject(result);
                System.out.println("jo========"+jo);
                if (jo!=null&&jo.getInteger("errcode") == 0) {
                    // 返回加密 scheme 链接
                    return jo.getString("openlink");  // 格式: weixin://dl/business/?t=TICKET
                } else {
                    return "";
                }
            } catch (Exception e) {
            	e.printStackTrace();
                return "";
            }
        }
        
        
        
        
        
        
        
        
        
        
        
        
        
        

}
