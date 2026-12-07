package com.renhang.iot.project.web.system;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.renhang.iot.common.util.CommonlyUsedUtils;
import com.renhang.iot.common.util.CryptoUtils;
import com.renhang.iot.common.util.DateUtils;
import com.renhang.iot.common.util.IpUtils;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.common.util.TokenObtainUtils;
import com.renhang.iot.common.util.sign.VerifyUtils;
import com.renhang.iot.framwork.annotation.LogInfo;
import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.enums.LogInfoOperationType;
import com.renhang.iot.project.entity.enums.MenuType;
import com.renhang.iot.project.entity.enums.UserStatus;
import com.renhang.iot.project.entity.param.LoginParam;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.entity.system.SPermissionInfo;
import com.renhang.iot.project.entity.system.SRoleInfo;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.entity.vo.TokenUserVo;
import com.renhang.iot.project.service.iot.TCommonInfoService;
import com.renhang.iot.project.service.system.SMenuInfoService;
import com.renhang.iot.project.service.system.SPermissionInfoService;
import com.renhang.iot.project.service.system.SUserInfoService;
import com.renhang.iot.project.service.system.SUserRoleInfoService;
import com.renhang.iot.project.web.BaseController;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 系统控制层
 *
 * @author zhangpenghui
 * @date 18/6/20 16:57
 * @since v1.0.0
 */
@Controller
public class LoginController extends BaseController {
	 private final Logger logger = LoggerFactory.getLogger(getClass());
	
	 @Value("${district.platform.returnHost}")
	 private String returnHost;
	 @Value("${district.platform.login}")
	 private String login;
	 @Value("${district.platform.authLogin}")
	 private String authLogin;
	 @Value("${district.platform.appId}")
	 private String appId;
	 
	 @Autowired
	 private SUserInfoService usersService;
	 @Autowired
	 private TokenObtainUtils tokenObtainUtils;
	 @Autowired
	 private TCommonInfoService commonInfoService;
	 @Autowired
	 private SMenuInfoService menuInfoService;
	 @Autowired
	 private SPermissionInfoService permissionInfoService;
	 @Autowired
	 private CommonlyUsedUtils commonlyUsedUtils;
	 @Autowired
	 private VerifyUtils verifyUtils;
	 @Autowired
	 private SUserRoleInfoService userRoleInfoService;
	 
    /**
     * 跳转到区统一认证登录页面
     *
     * @return
     */
    @LogInfo(name = "跳转到区统一认证登录页面", logType = LogInfoOperationType.view)
    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String loginFisrt() {
    	return "loginAuth";
    }
    /**
     * 跳转到区统一认证登录页面
     *
     * @return
     */
    @LogInfo(name = "跳转到区统一认证登录页面", logType = LogInfoOperationType.view)
    @RequestMapping(value = "/authenticationLogin", method = RequestMethod.GET)
    public String loginSecond() {
    	String loginUrl=login+"?appid="+appId+"&ru="+returnHost+authLogin;
    	return "redirect:"+loginUrl; 
    }
    
    
    
    /**
     * 跳转到账号登录页面
     *
     * @return
     */
    @LogInfo(name = "跳转到账号登录页面", logType = LogInfoOperationType.view)
    @RequestMapping(value = "/selfLogin", method = RequestMethod.GET)
    public String selfLogin(HttpServletRequest request) {
    	if(tokenObtainUtils.checkTokenEffective(request)) {
			 return "redirect:"+returnHost+"/iot/redirect/index";
		}
        return "login";
    }
    
    /**
     * 验证用户
     *
     * @return
     */
    @SuppressWarnings("rawtypes")
	@LogInfo(name="验证用户登录",logType = LogInfoOperationType.login)
    @ResponseBody
    @RequestMapping(value = "/iot/loginInfo/verifyLogin", method = RequestMethod.POST)
    public ResponseEntity<Res> verifyLogin(@RequestBody LoginParam loginParam, HttpServletRequest request,HttpServletResponse response) {
    	String account=loginParam.getAccount();
    	String password=loginParam.getPassword();
    	if (StringUtils.isEmpty(account)) {
    		return FAILED("账号不能为空");
        }
    	if (StringUtils.isEmpty(password)) {
             return FAILED("密码不能为空");
        }
    	try {
    		//保证从前端传递过来的参数一致
    		account=CryptoUtils.decrypt(account);
    		password=CryptoUtils.decrypt(password);
		} catch (Exception e) {
			e.printStackTrace();
		}
    	SUserInfo u = usersService.getOne(new QueryWrapper<SUserInfo>()
                  .eq("account", account).eq("is_deleted","0").last("LIMIT 1"));
    	if (null == u) {
             return FAILED("账号不存在，请重新登录");
        }
    	Integer count=u.getLoginFailCount();
    	if(count==null) {
    		 count=0;
    	}
    	if(count>=5) {
    		return FAILED("账号密码输入超过5次，请联系后台管理员");
    	}
    	String upassword=u.getPassword();
    	//解密
    	if(StringUtils.isNotBlank(upassword)){
    		 upassword=verifyUtils.verifyDecryptData(upassword);
    	}
    	if(!password.equals(upassword)) {
    		 count++;
    		 u.setLoginFailCount(count);
    		 usersService.updateById(u);
    		 return FAILED("密码不对，请重新登录");
    	}
    	TokenUserVo vo =new TokenUserVo(u.getId()+"",account,u.getPassword(),u.getUserName());
    	String token=tokenObtainUtils.generateRedisToken(vo);
    	tokenObtainUtils.storeTokenInCookie(token, response);
        Date tod=new Date();
        u.setLastLoginTime(tod);
        u.setUpdateTime(tod);
        u.setLastLoginIp(IpUtils.getRemoteAddr(request));
        u.setLoginFailCount(0);
        usersService.updateById(u);
        return SUCCESS(token);
    }
    /**
     * 用户退出
     *
     * @return
     */
    @SuppressWarnings("rawtypes")
	@LogInfo(name="用户退出",logType = LogInfoOperationType.login)
    @ResponseBody
    @RequestMapping(value = "/iot/loginInfo/logout", method = RequestMethod.POST)
    public ResponseEntity<Res> logout(HttpServletRequest request,HttpServletResponse response) {
    	tokenObtainUtils.deletTokenInCookie(request,response);
         return SUCCESS();
    }
    /**
     * 跳转到错误页面
     *
     * @return
     */
    @LogInfo(name = "跳转到错误页面", logType = LogInfoOperationType.view)
    @RequestMapping(value = "/error", method = RequestMethod.GET)
    public String error(Model model) {
        return "errors/404";
    }
    /**
     * 查询当前登录用户信息
     *
     * @param request
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="查询当前登录用户信息",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/iot/loginInfo/getLoginUserInfo", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Res> getLoginUserInfo(HttpServletRequest request, Model model) {
        try {
        	TokenUserVo vo=tokenObtainUtils.getUserInfo(request);
        	if(vo==null) {
        		 return FAILED();
        	}
        	SUserInfo ent = usersService.getById(vo.getId());
        	if(ent==null) {
       		   return FAILED();
        	}
        	//解密
        	String mobile=ent.getMobile();
        	String email=ent.getEmail();
        	if(StringUtils.isNotBlank(mobile)){
        		mobile=verifyUtils.verifyDecryptData(mobile);
        		ent.setMobile(mobile);
        	}
        	if(StringUtils.isNotBlank(email)){
        		email=verifyUtils.verifyDecryptData(email);
        		ent.setEmail(email);
        	}
        	Date cdate=ent.getLastLoginTime();
            if(cdate!=null){
            	long days=DateUtils.pastDays(cdate);
            	if(days>=60){
            		ent.setStatus(UserStatus.status_2.getKey());//2锁定
            	}
            }
            // 查询用户拥有的角色列表
            QueryParam tt=new QueryParam();
            tt.getCondition().put("userId", vo.getId());
            List<SRoleInfo> roleList = userRoleInfoService.getUserRoleInfoList(tt);
            if(roleList!=null&&roleList.size()>0) {
            	String roleNames =roleList.stream()
            			.map(SRoleInfo::getRoleName)
            			.filter(Objects::nonNull)
            			.map(String::valueOf)
            			.collect(Collectors.joining(","));
            	ent.setUserRoleName(roleNames);
            }
            return SUCCESS(ent);
        } catch (Exception e) {
        	e.printStackTrace();
            logger.error("查询当前登录用户信息失败，{}", e.getMessage());
            return FAILED();
        }
    }
    /**
     * 查询当前登录用户和角色对应的树形菜单
     *
     * @param request
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="查询当前登录用户和角色对应树形菜单",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/iot/loginInfo/getUserAndRoleMenuTreeList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getUserAndRoleMenuTreeList(HttpServletRequest request, Model model,
    		@RequestBody(required = false) QueryParam param) {
        try {
        	TokenUserVo vo=tokenObtainUtils.getUserInfo(request);
        	if(vo==null) {
        		 return FAILED();
        	}
        	List<SMenuInfo> list=getUserFinalMenuList(vo,param,true);
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
            logger.error("查询当前登录用户和角色对应的菜单权限失败，{}", e.getMessage());
            return FAILED();
        }
    }
    private List<SMenuInfo> getUserFinalMenuList(TokenUserVo vo, QueryParam param,Boolean flagTree) {
    	List<SMenuInfo> list=new ArrayList<SMenuInfo>();
        try {
        	String userId=vo.getId();
        	Set<Integer> setList=commonInfoService.getUserFinalAllMenuList(Integer.parseInt(userId));
        	//获取所有的链接菜单MenuType.type_00（获取链接菜单，排除按钮菜单）
            List<SMenuInfo>  menuList=menuInfoService.getUserMenuOrButtonInfoList(setList,MenuType.type_00.getKey(),"pc");
            if(flagTree) {
            	SMenuInfo tm=new SMenuInfo(1,"管理系统");
            	menuList.add(tm);
            }
            list=menuList.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(
                    SMenuInfo::getId,
                    Function.identity(),
                    (existing, replacement) -> existing // 去重策略：保留先出现的
                ))
                .values()
                .stream()
                .sorted(Comparator.comparingInt(menu -> parseSortValue(menu.getSorted())))
                .collect(Collectors.toList());
            if(flagTree) {
            	list=commonlyUsedUtils.createMenuTree(list);
            }
        } catch (Exception e) {
        	e.printStackTrace();
            logger.error("查询当前登录用户和角色对应的菜单权限失败，{}", e.getMessage());
        }
        return list;
    }
    /**
     * 查询当前登录用户和角色对应的操作权限
     *
     * @param request
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="查询当前登录用户和角色对应操作权限",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/iot/loginInfo/getUserAndRoleOperList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getUserAndRoleOperList(HttpServletRequest request, Model model,
    		@RequestBody(required = false) QueryParam param) {
        try {
        	TokenUserVo vo=tokenObtainUtils.getUserInfo(request);
        	if(vo==null) {
        		 return FAILED();
        	}
        	List<SPermissionInfo> list=getUserFinalOperList(vo,param);
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
            logger.error("查询当前登录用户和角色对应的操作权限失败，{}", e.getMessage());
            return FAILED();
        }
    }
    private List<SPermissionInfo> getUserFinalOperList(TokenUserVo vo, QueryParam param) {
    	List<SPermissionInfo> list=new ArrayList<SPermissionInfo>();
        try {
        	String userId=vo.getId();
        	Set<Integer> setList=commonInfoService.getUserFinalOperPermissions(Integer.parseInt(userId));
            list=permissionInfoService.getUserPermissionInfoList(setList);
        } catch (Exception e) {
        	e.printStackTrace();
            logger.error("查询当前登录用户和角色对应的菜单权限失败，{}", e.getMessage());
        }
        return list;
    }
}
