package com.renhang.iot.project.web.auth;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.renhang.iot.common.util.HttpSoupClient;
import com.renhang.iot.common.util.IpUtils;
import com.renhang.iot.common.util.TokenGenerateUtil;
import com.renhang.iot.common.util.XMLFormatUtil;
import com.renhang.iot.framwork.annotation.LogInfo;
import com.renhang.iot.project.entity.enums.LogInfoOperationType;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.entity.vo.TokenUserVo;
import com.renhang.iot.project.service.system.SMenuInfoService;
import com.renhang.iot.project.service.system.SUserInfoService;
import com.renhang.iot.project.web.BaseController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
/**
 * <p>
 * 统一认证相关接口 前端控制器  区政府
 * </p>
 *
 * @author zhangpenghui123
 * @since 2023-09-21
 */
@Controller
@RequestMapping("/district")
public class DistrictAuthenticationController extends BaseController {
    private final Logger logger = LoggerFactory.getLogger(getClass());
    @Autowired
    private SUserInfoService usersService;
    @Autowired
    private SMenuInfoService menuInfoService;
    @Value("${district.platform.service}")
    private String service;
    @Value("${district.platform.login}")
    private String login;
    @Value("${district.platform.checkCookie}")
    private String checkCookie;
    @Value("${district.platform.appId}")
    private String appId;
    @Value("${district.platform.appScret}")
    private String appScret;
    @Value("${district.platform.returnHost}")
    private String returnHost;
    @Value("${district.platform.authLogin}")
    private String authLogin;
    
    @Autowired
	private TokenGenerateUtil tokenGenerateUtil;
    /**
     * xml
     *
     * @param request
     * @return
     */
    @LogInfo(name="区认证中心平台认证-登录接口",logType = LogInfoOperationType.access)
    @RequestMapping(value = "/districtPlatform/authLogin", method = RequestMethod.GET)
    public String authLogin(HttpServletRequest request,HttpServletResponse response) {
    	System.out.println("进入认证接口===============");
    	String loginUrl=login+"?appid="+appId+"&ru="+returnHost+authLogin;
    	try{
    		Boolean cookieExist=false;
    		Cookie cookieInfo=null;
    		 //request获取的Cookie是个数组
    	     Cookie[] cookies = request.getCookies();
    		 if (cookies != null&&cookies.length>0) {
    			for (Cookie cookie : cookies) {
    				String cookieName = cookie.getName();
    				//进行自己的业务逻辑处理
    				if("Reload_UserTokenSign".equals(cookieName)){
    					cookieExist=true;
    					cookieInfo=cookie;
    					break;
    				}
    			}
    		 }
    		 if(cookieExist){//如此存在cookie,则调用认证中心 Web Service 接口检查有效性
    			 String value=cookieInfo.getValue();
    			 System.out.println("value-----"+value);
    			 if(checkIsTokenLive(value)){//有效
     				//登陆成功，接入系统可以利用该 Cookie 的值进一步获取用户信息
     				System.out.println("-----------------登录成功---------");
     				String userid=getUserByToken(value);
     				System.out.println("-----------------userid---------"+userid);
     				SUserInfo user = usersService.getOne(new QueryWrapper<SUserInfo>().eq("auth_user_id", userid));
     	    		if(user==null){
     	    			logger.info("用户信息为空!");
     	    			return "redirect:"+loginUrl; 
     	    		}
     	    		if(!"1".equals(user.getStatus())){
     	    			logger.info("当前账号已被禁用!");
     	    			return "redirect:"+loginUrl; 
     		        }
     	    		QueryParam tt=new QueryParam();
     	    		tt.getCondition().put("userId", userid);
     	    		List<SMenuInfo> mlist=menuInfoService.getMenuInfoList(tt);
     	    		if(mlist!=null&&mlist.size()>0) {
     	    			TokenUserVo vo =new TokenUserVo(user.getId()+"",user.getAccount(),user.getPassword(),user.getUserType());
     			    	String token=tokenGenerateUtil.generateRedisToken(vo);
     			    	tokenGenerateUtil.storeTokenInCookie(token, response);
     			        Date tod=new Date();
     			        user.setLastLoginIp(IpUtils.getRemoteAddr(request));
     			        user.setLastLoginTime(tod);
     			        user.setUpdateTime(tod);
     			        usersService.updateById(user);
     			        return "redirect:"+returnHost+"/selfLogin?token="+token;
     	    		}else {
     	    			logger.info("该用户暂无权限，请联系管理员");
     		        	return "redirect:"+loginUrl; 
     	    		}
     			}else{//无效
     				//如果判断到该 Cookie 无效，则必须将其清除或使其过期
     				cookieInfo.setMaxAge(0);
     				response.addCookie(cookieInfo);
     				return "redirect:"+loginUrl; 
     			}
    		 }else{//如果没有取到，则跳转至认证中心 Cookie 检查页面  然后再跳转到我们的UAICSetCookie.htm页面检测，再跳转
    			 System.out.println("转至认证中心 ===============");
     			String checkCookieUrl=checkCookie+"?appid=" + appId;
 				checkCookieUrl+= "&ru=" + returnHost+authLogin ;
 				return "redirect:"+checkCookieUrl; 
     		}
    	}catch(Exception e){
    		e.printStackTrace();
    	}
    	return "redirect:";
    }

	@SuppressWarnings({ "rawtypes" })
	private String getUserByToken(String reloadToken) throws Exception {
		logger.info("getUserByToken reloadToken: {}, appid: {}, apppwd: {}", reloadToken, appId, appScret);
		String soap = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\"" + //
				" xmlns:web=\"http://webservices.reloadwebservice.reloadsoft.com\">\n" + //
				"  <soapenv:Header>\n" + //
				"    <auth soapenv:mustUnderstand=\"0\" xmlns:auth=\"http://webservices.reloadwebservice.reloadsoft.com/\">\n"
				+ //
				"        <intAppID>" + appId + "</intAppID>\n" + //
				"        <strAppPwd>" + appScret + "</strAppPwd>\n" + //
				"    </auth>\n" + //
				"  </soapenv:Header>\n" + //
				"  <soapenv:Body>\n" + //
				"      <web:GetUserByToken>\n" + //
				"         <strToken>" + reloadToken + "</strToken>\n" + //
				"      </web:GetUserByToken>\n" + //
				"  </soapenv:Body>\n" + //
				"</soapenv:Envelope>";

		String res = HttpSoupClient.doPostSoap("http://10.83.251.113/webservice/webservice/publicInterface2", soap, "");
		logger.info("getUserByToken res: {}", res);
		Map map = XMLFormatUtil.xmlToListMap(res);
		ArrayList list = (ArrayList) map.get("Body");

		@SuppressWarnings("unchecked")
		Map<String, String> returnMap = XMLFormatUtil.xmlToMap(((HashMap) list.get(0)).get("return").toString());
		logger.info(JSONUtil.toJsonPrettyStr(returnMap));
		// StringUtil.trimPlus(returnMap.get("UserId"));
		return returnMap.get("UserId");
	}
	
	
    

    private Boolean checkIsTokenLive(String reloadToken) throws Exception {
		logger.info("checkIsTokenLive reloadToken: {}, appid: {}, apppwd: {}", reloadToken, appId, appScret);

		String soap = "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\"" + //
				" xmlns:web=\"http://webservices.reloadwebservice.reloadsoft.com\">\n" + //
				"  <soapenv:Header>\n" + //
				"    <auth soapenv:mustUnderstand=\"0\" xmlns:auth=\"http://webservices.reloadwebservice.reloadsoft.com/\">\n"
				+ //
				"        <intAppID>" + appId + "</intAppID>\n" + //
				"        <strAppPwd>" + appScret + "</strAppPwd>\n" + //
				"    </auth>\n" + //
				"  </soapenv:Header>\n" + //
				"  <soapenv:Body>\n" + //
				"      <web:CheckIsTokenLive>\n" + //
				"         <strTokenValue>" + reloadToken + "</strTokenValue>\n" + //
				"         <strUniID>?</strUniID>\n" + //
				"      </web:CheckIsTokenLive>\n" + //
				"  </soapenv:Body>\n" + //
				"</soapenv:Envelope>";

		String res = HttpSoupClient.doPostSoap("http://10.83.251.113/webservice/webservice/publicInterface2", soap, "");
		logger.info("checkIsTokenLive res: {}", res);
		System.out.println("checkIsTokenLive res:=============="+ res);
		if (res.contains("true")) {
			return true;
		}

		return false;
	}
    
    
    
    
    
    
}

