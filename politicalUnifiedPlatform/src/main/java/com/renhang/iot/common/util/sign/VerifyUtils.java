package com.renhang.iot.common.util.sign;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.renhang.iot.common.util.Constants;
import com.renhang.iot.common.util.StringUtils;

/**
 * 格尔 解密工具
 *
 * @author zhangpenghui
 * @date 18/7/17 16:14
 * @since v1.0.0
 */
@Component
public class VerifyUtils {
	
	 @Autowired
     private SignUtils signUtils;
	 @Value("${spring.profiles.active}")
	 private String verifyFlag;

	  /**
	     * 解密数据
	     *
	     * @param   （可选）
	     * @return 返回值说明 （可选）
	     * @throws Exception （可选）
	     * @author ZPH create at 2021年12月19日
	     * @since 1.0.0
	     */
	  public   String verifyDecryptData(String encryptDataStr) {
	        try {
	        	if("dev".equals(verifyFlag)){
	        		return encryptDataStr;
	        	}
	        	byte[] ssArry=signUtils.decryptData(encryptDataStr);
	        	if(ssArry==null){
	         		 return "";
	         	}
	        	String convertedStr = new String(ssArry);
	            return convertedStr;
	        } catch (Exception e) {
	        	e.printStackTrace();
	        }
	        return "";
	    }
	
	  /**
	     * 加密数据
	     *
	     * @param   （可选）
	     * @return 返回值说明 （可选）
	     * @throws Exception （可选）
	     * @author ZPH create at 2021年12月19日
	     * @since 1.0.0
	     */
	  public String signEncryptData(String content) {
		    String signData="";
	        try {
	        	if("dev".equals(verifyFlag)){
	        		return content;
	        	}
	         	if(StringUtils.isEmpty(content)){
	         		 return signData;
	         	}
	         	byte[] bytes=content.getBytes("UTF8");
	         	signData=signUtils.encryptData(bytes);
	        } catch (Exception e) {
	        	e.printStackTrace();
	        }
	        return signData;
	    }
	 
	
	 
	 
	 
	 
	 
	  /**
	     * 验签
	     *
	     * @param   （可选）
	     * @return 返回值说明 （可选）
	     * @throws Exception （可选）
	     * @author ZPH create at 2021年12月19日
	     * @since 1.0.0
	     */
	  public Boolean verifyData( String content,String signData) {
	        try {
	        	if("dev".equals(verifyFlag)){
	        		return true;
	        	}
	        	byte[] bytes=content.getBytes("UTF8");
	        	return signUtils.verify(bytes, signData);
	        } catch (Exception e) {
	        	e.printStackTrace();
	        }
	        return false;
	    }
	
	  /**
	     * 签名数据
	     *
	     * @param   （可选）
	     * @return 返回值说明 （可选）
	     * @throws Exception （可选）
	     * @author ZPH create at 2021年12月19日
	     * @since 1.0.0
	     */
	  public String signData( String content) {
		    String signData="";
	        try {
	        	if("dev".equals(verifyFlag)){
	        		return signData;
	        	}
            	if(StringUtils.isEmpty(content)){
            		 return signData;
            	}
            	byte[] bytes=content.getBytes("UTF8");
            	signData=signUtils.sign(bytes);
	        } catch (Exception e) {
	        	e.printStackTrace();
	        }
	        return signData;
	    }
	  
	  
	  
	  
	  
	  
	  
	  public static void main(String[] args) {
		  VerifyUtils verifyUtils=new VerifyUtils();
		  String eData=verifyUtils.signEncryptData(Constants.DEFAULT_PASSWORD);
		  String eData2=verifyUtils.signEncryptData("测试数据abc_1");
  		  System.out.println("11加密==="+eData);
  		  System.out.println("112加密==="+eData2);
	  }
	  
	  
	  
	  
	  
	  
}
