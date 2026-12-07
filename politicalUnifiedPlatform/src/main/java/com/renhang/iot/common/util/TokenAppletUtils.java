package com.renhang.iot.common.util;

import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.renhang.iot.project.entity.vo.TokenUserVo;
/**
 * Token H获取工具类
 *
 * @author zph
 */
@Component
public class TokenAppletUtils {
	@Autowired
    private  TokenGenerateUtil tokenGenerateUtil;
	 /**
     * 生成 Token
     *
     * @param userDetails 用户信息
     * @return String
     */

    public String generateRedisToken(TokenUserVo userEntity) {
    	return tokenGenerateUtil.generateRedisToken(userEntity);
    }

    /**
     *根据当前登录获取用户id
     */
    public String getUserId(HttpServletRequest request){
    	//获取当前登录id
    	String token=tokenGenerateUtil.getAppletToken(request);
    	if(StringUtils.isEmpty(token)) {
    		return "";
    	}
        String requestUserId=tokenGenerateUtil.getUserIdFromToken(token);
        if(StringUtils.isEmpty(requestUserId)){
        	 return "";
        }
        String loginUserId=requestUserId.split("applet-")[1];
		return loginUserId;
    }
    /**
     *根据当前登录获取用户信息
     */
    public TokenUserVo getUserInfo(HttpServletRequest request){
    	String token=tokenGenerateUtil.getAppletToken(request);
    	if(StringUtils.isEmpty(token)) {
    		return null;
    	}
    	//获取当前登录用户角色
    	TokenUserVo vo=tokenGenerateUtil.getUserInfoFromToken(token);
    	if(vo==null){
    		return null;
    	}
    	String requestUserId=vo.getId();
    	if(StringUtils.isEmpty(requestUserId)){
        	 return null;
        }
        System.out.println("requestUserId======"+requestUserId);
    	String loginUserId=requestUserId.split("applet-")[1];
        vo.setId(loginUserId);
		return vo;
    }
    /**
     *验证token是否存在
     */
    public Boolean checkTokenExist(HttpServletRequest request){
    	//获取当前登录用户角色
    	String token =tokenGenerateUtil.getAppletToken(request);
    	if(StringUtils.isBlank(token)){
    		return false;
    	}
		return true;
    }
    /**
     *根据当前token是否有效
     */
    public Boolean checkTokenEffective(HttpServletRequest request){
    	//获取当前登录用户角色
    	String token =tokenGenerateUtil.getAppletToken(request);
    	if(StringUtils.isBlank(token)){
    		return false;
    	}
    	return tokenGenerateUtil.validateToken(token);
    }
    /**
     *更新当前token是否有效时间
     */
    public Boolean updateTokenEffectiveTime(HttpServletRequest request){
    	String token =tokenGenerateUtil.getAppletToken(request);
    	if(StringUtils.isBlank(token)){
    		return false;
    	}
    	 tokenGenerateUtil.updateTokenTime(token);
    	 return true;
    }
    /**
     *删除当前token
     */
    public Boolean deleteToken(HttpServletRequest request){
    	String token =tokenGenerateUtil.getAppletToken(request);
    	if(StringUtils.isBlank(token)){
    		return false;
    	}
    	 tokenGenerateUtil.removeToken(token);
    	 return true;
    }
}
