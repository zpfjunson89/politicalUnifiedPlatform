package com.renhang.iot.common.util;
import com.renhang.iot.common.util.redis.RedisCache;
import com.renhang.iot.project.entity.vo.TokenUserVo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.concurrent.TimeUnit;

/**
 * Token 生成工具类
 *
 * @author zph
 */

@Component
public class TokenGenerateUtil {
	
	
    private static Long timeout;
    @Value("${server.servlet.session.timeout}")
	public void setTimeout(Long timeout) {
    	TokenGenerateUtil.timeout = timeout;
	}

    /**
     * token缓存前缀
     */
    private static final String REDIS_PREFIX_AUTH = "auth:";


    /**
     * redis repository
     */
    @Autowired
    private RedisCache redisCache;

    /**
     * 获取用户名
     *
     * @param token Token
     * @return String
     */

    public String getAccountFromToken(String token) {
    	 String userEntityEncoder = new String(Base64.getDecoder().decode(token.getBytes(StandardCharsets.UTF_8)));
		 return userEntityEncoder.split("_")[1];
    }
    /**
     * 获取用户id
     *
     * @param token Token
     * @return String
     */

    public String getUserIdFromToken(String token) {
    	 if (token == null || token.trim().isEmpty()||token.equals("token")) {
    		  return "";
    	 }
    	 String userEntityEncoder = new String(Base64.getDecoder().decode(token.getBytes(StandardCharsets.UTF_8)));
		 return userEntityEncoder.split("_")[0];
    }
    /**
     * 获取用户相关信息
     *
     * @param token Token
     * @return String
     */

    public TokenUserVo getUserInfoFromToken(String token) {
    	 if(StringUtils.isEmpty(token)||token.equals("token")){
    		 return null;
    	 }
    	 String userEntityEncoder = new String(Base64.getDecoder().decode(token.getBytes(StandardCharsets.UTF_8)));
		 String usrId= userEntityEncoder.split("_")[0];//spplet-111
		 String account= userEntityEncoder.split("_")[1];
		 String password= userEntityEncoder.split("_")[2];
		 String userName= userEntityEncoder.split("_")[3];
		 TokenUserVo vo=new TokenUserVo(usrId,account,password,userName);
		 return vo;
    }
    /**
     * 获取过期时间
     *
     * @param token Token
     * @return Date
     */

    public Long getExpiredFromToken(String token) {
    	String userId=getUserIdFromToken(token);
    	Long expireTimes=redisCache.getExpire( REDIS_PREFIX_AUTH + userId);
		return expireTimes;
        
    }
    /**
     * 判断 Token 是否过期
     *
     * @param token Token
     * @return Boolean
     */

    private Boolean isTokenExpired(String token) {
        Long expirationTime = getExpiredFromToken(token);
        return expirationTime>0?false:true;
    }
    /**
     * 更新token的时间
     *
     * @param token
     * @return String
     */

    public String updateTokenTime(String token) {
    	String userId=getUserIdFromToken(token);
        String key = REDIS_PREFIX_AUTH + userId;
        redisCache.setCacheObject(key, token, timeout,TimeUnit.SECONDS);
        return token;
    }

    /**
     * 生成 Token
     *
     * @param userDetails 用户信息
     * @return String
     */

    public String generateRedisToken(TokenUserVo userEntity) {
    	String token = Base64.getEncoder().encodeToString((userEntity.getId()+ "_"+userEntity.getAccount()+ 
    			 "_"+userEntity.getPassword()+"_"+userEntity.getUserName()+ "_" + System.currentTimeMillis()).getBytes(StandardCharsets.UTF_8));
        String key = REDIS_PREFIX_AUTH + userEntity.getId();
        redisCache.setCacheObject(key, token, timeout,TimeUnit.SECONDS);
        return token;
    }

    /**
     * 验证 Token
     *
     * @param token Token
     * @return Boolean
     */

    public Boolean validateToken(String token) {
        final String userId = getUserIdFromToken(token);
        String key = REDIS_PREFIX_AUTH + userId;
        Object data = redisCache.getCacheObject(key);
        String redisToken = data == null ? null : data.toString();
        return StringUtils.isNotEmpty(token) && !isTokenExpired(token) && token.equals(redisToken);
    }

    /**
     * 移除 Token
     *
     * @param token Token
     */

    public void removeToken(String token) {
        final String userId = getUserIdFromToken(token);
        String key = REDIS_PREFIX_AUTH + userId;
        redisCache.deleteObject(key);
    }
    /**
     * request获取Authorization标识
     *
     * @param token Token
     */
    public String getToken(HttpServletRequest request) {
    	String token="";
    	Cookie[] cookies=request.getCookies();
    	if(cookies!=null) {
    		for(Cookie cookie:cookies) {
    			if("Authorization".equals(cookie.getName())){
    				token= cookie.getValue();
    				break;
    			}
    		}
    	}
    	if (token == null || token.isEmpty()) {
            token = request.getParameter("AuthorizationToken");
        }
    	return token;
    }
    /**
     *存储cookie
     */
    public void storeTokenInCookie(String token,HttpServletResponse response){
    	Cookie cookie = new Cookie("Authorization", token);
    	cookie.setPath("/");
    	cookie.setMaxAge(24*60*60); // 设置cookie的有效期为24小时
    	//Cookie中设置了"HttpOnly"属性，那么通过程序(JS脚本、Applet等)将无法读取到Cookie信息，这样能有效的防止XSS攻击。
    	cookie.setHttpOnly(true); // 设置cookie为HttpOnly cookie
    	//cookie.setSecure(true); // 设置cookie为安全cookie,仅HTTPS使用
    	response.addCookie(cookie);
    }
    
    /**
     *删除cookie
     */
    public void deletTokenInCookie(HttpServletRequest request,HttpServletResponse response){
    	Cookie[] cookies=request.getCookies();
    	if(cookies!=null) {
    		for(Cookie cookie:cookies) {
    			if("Authorization".equals(cookie.getName())){
    				String token=cookie.getValue();
    				 removeToken(token);
    				 cookie.setMaxAge(0); // 设置cookie的最大存活时间为0，使其被删除
    				 cookie.setValue(""); 
                     response.addCookie(cookie);
                     break;
    			}
    		}
    	}
    }
    
    /**
     * request获取Authorization标识
     *
     * @param token Token
     */
    public String getAppletToken(HttpServletRequest request) {
    	 // 优先从Header获取
        String token = request.getHeader("Authorization");
        
        // 如果Header中没有，从URL参数获取
        if (token == null || token.isEmpty()) {
            token = request.getParameter("AuthorizationToken");
        }
        return token;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    public static void main(String[] args) {
        
    }
	
}
