package com.renhang.iot.common.util.sign;

import com.alibaba.fastjson.JSONObject;
import com.renhang.iot.common.util.Constants;
import com.renhang.iot.common.util.EncodeUtils;
import com.renhang.iot.common.util.http.HttpClientUtils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
@Component
public class SignUtils {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	   //地址
	private  final String signHost="https://172.25.68.86:5001";
	 //数字签名
	private  final String signData="/api/svs/bss/signData";
	 //数字验签
	private  final String verifySignedData="/api/svs/bss/verifySignedData";
	 
	//加密数据
	private  final String encryptData="/api/svs/bss/encryptData";
	//解密数据
	private  final String decryptData="/api/svs/bss/decryptData";

	   /**
	     * 加密
	     *
	     * @param data
	     * @return
	     */
	    public String encryptData(byte[] data) {    
	    	String b64SignedData="";   
	        try {
	        	if(Constants.taskFalg){
	        		String url=signHost+encryptData;
	        		JSONObject obj=new JSONObject();
	        		obj.put("b64OriginData", EncodeUtils.encodeBase64(data));
	        		obj.put("certAlias", "123456");
	        		String bodyStr=HttpClientUtils.ajaxPostJson(url, obj.toString());
		            JSONObject returnObj = JSONObject.parseObject(bodyStr);
		            if(returnObj!=null&&"0".equals(returnObj.getString("errorCode"))){
		            	 b64SignedData=returnObj.getString("b64EvpData");
		            }
	        	}
	        } catch (Exception e) {
	            logger.error("获取加密异常", e);
	        }
	        return b64SignedData;
	    }

	    /**
	     * 解密
	     *
	     * @param data
	     * @param signData
	     * @return
	     */
	    public  byte[] decryptData(String encryptDataStr) {  
	        try {
	    	if(Constants.taskFalg){
	    		String url=signHost+decryptData;
	    		JSONObject obj=new JSONObject();
	    		obj.put("b64EvpData", encryptDataStr);
	    		String bodyStr=HttpClientUtils.ajaxPostJson(url, obj.toString());
	            JSONObject returnObj = JSONObject.parseObject(bodyStr);
	            System.out.println("returnObj==="+returnObj);
	            if(returnObj!=null&&"0".equals(returnObj.getString("errorCode"))){
	            	 String returnStr=returnObj.getString("b64OriginData");
	            	 byte[]tArray= EncodeUtils.decodeBase64(returnStr);
	            	 return tArray;
	            }
	    	}
	    } catch (Exception e) {
	        logger.error("获取解密异常", e);
	    }
	        return null;
	    }
	  
	
    /**
     * 签名
     *
     * @param data
     * @return
     */
    public String sign(byte[] data) {    
    	String b64SignedData="";   
        try {
        	if(Constants.taskFalg){
        		String url=signHost+signData;
        		JSONObject obj=new JSONObject();
        		obj.put("b64OriginData", EncodeUtils.encodeBase64(data));
        		obj.put("certAlias", "123456");
        		String bodyStr=HttpClientUtils.ajaxPostJson(url, obj.toString());
	            JSONObject returnObj = JSONObject.parseObject(bodyStr);
	            if(returnObj!=null&&"0".equals(returnObj.getString("errorCode"))){
	            	 b64SignedData=returnObj.getString("b64SignedData");
	            	
	            }
        	}
        } catch (Exception e) {
            logger.error("获取签名异常", e);
        }
        return b64SignedData;
    }

    /**
     * 验签
     *
     * @param data
     * @param signData
     * @return
     */
    public boolean verify(byte[] data, String signData) {  
        try {
    	if(Constants.taskFalg){
    		String url=signHost+verifySignedData;
    		JSONObject obj=new JSONObject();
    		obj.put("b64OriginData", EncodeUtils.encodeBase64(data));
    		obj.put("b64SignedData", signData);
    		obj.put("certAlias", "123456");
    		obj.put("b64Cert", "");
    		String bodyStr=HttpClientUtils.ajaxPostJson(url, obj.toString());
            JSONObject returnObj = JSONObject.parseObject(bodyStr);
            if(returnObj!=null&&"0".equals(returnObj.getString("errorCode"))){
            	return true;
            }
    	}
    } catch (Exception e) {
        logger.error("获取验签异常", e);
    }
        return false;
    }
   
    
    
    
    
    
    
    
    
    
    
    
}
