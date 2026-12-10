package com.renhang.iot.project.web.redirect;

import com.renhang.iot.common.util.DateUtils;
import com.renhang.iot.common.util.JsonEnhancer;
import com.renhang.iot.common.util.TokenObtainUtils;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.entity.vo.TokenUserVo;
import com.renhang.iot.project.service.system.SUserInfoService;
import com.renhang.iot.project.web.BaseController;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


/**
 * <p>
 * 跳转 前端控制器
 * </p>
 *
 * @author zhangpenghui
 * @since 2018-06-21
 */
@Controller
@RequestMapping("/iot/redirect")
public class RedirectController extends BaseController {

    private final Logger logger = LoggerFactory.getLogger(getClass());
    @Autowired
    private TokenObtainUtils tokenObtainUtils;
    @Autowired
    private SUserInfoService usersService;
    /**
     * 跳转到用户管理页面
     *
     * @return
     */
    @RequestMapping(value = "/userInfo", method = RequestMethod.GET)
    public String userInfo() {
    	logger.info("跳转到用户管理页面========");
        return "iot/system/userInfo";
    }
    /**
     * 跳转到日志管理页面
     *
     * @return
     */
    @RequestMapping(value = "/logInfo", method = RequestMethod.GET)
    public String logInfo() {
    	logger.info("跳转到日志管理页面========");
        return "iot/system/logInfo";
    }
    /**
	    * 跳转到角色管理页面
	    *
	    * @return
	  */
	@RequestMapping(value = "/roleInfo", method = RequestMethod.GET)
	public String roleInfo() {
		logger.info("跳转到角色管理页面========");
	    return "iot/system/roleInfo";
	}
	/**
	 * 账号退出
	 *
	 * @param request
	 * @return
	*/
	 @RequestMapping(value = "/logout", method = RequestMethod.GET)
	 public String logout(HttpServletRequest request) {
		 logger.info("账号退出========");
	     return "login";
	 }
	 /**
	     * 跳转到系统信息
	     *
	     * @return
	  */
	  @RequestMapping(value = "/sysInfo", method = RequestMethod.GET)
	  public String sysInfo(Model model, HttpServletRequest request) {
		  logger.info("跳转到系统管理========");
	      return "iot/system/sysInfo";
	  }

	  /**
	   * 跳转到组织机构管理（A1）
	   *
	   * @return
	   */
	  @RequestMapping(value = "/deptInfo", method = RequestMethod.GET)
	  public String deptInfo() {
		  logger.info("跳转到组织机构管理========");
	      return "iot/system/deptInfo";
	  }

	  /**
	   * 跳转到人员档案（A1）
	   *
	   * @return
	   */
	  @RequestMapping(value = "/personArchiveInfo", method = RequestMethod.GET)
	  public String personArchiveInfo() {
		  logger.info("跳转到人员档案========");
	      return "iot/system/personArchiveInfo";
	  }
    
	  /**
	     * 跳转到资源管理
	     *
	     * @return
	  */
	  @RequestMapping(value = "/resourcesInfo", method = RequestMethod.GET)
	  public String resourcesInfo(Model model, HttpServletRequest request) {
		  logger.info("跳转到资源管理========");
	      return "iot/system/resourcesInfo";
	   }
	  /**
	     * 跳转到个人中心
	     *
	     * @return
	  */
	  @RequestMapping(value = "/personInfo", method = RequestMethod.GET)
	  public String personInfo(Model model, HttpServletRequest request) {
		  logger.info("跳转到个人中心========");
	      return "iot/system/personInfo";
	   }
    
	  /**
	     * 跳转到菜单管理页面
	     *
	     * @return
	     */
	    @RequestMapping(value = "/menuInfo", method = RequestMethod.GET)
	    public String menuInfo() {
	    	logger.info("跳转到菜单管理页面========");
	        return "iot/system/menuInfo";
	    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    /**
     * 跳转到菜单授权管理页面
     *
     * @return
	 */
	@RequestMapping(value = "/menuAuthorizeInfo", method = RequestMethod.GET)
	public String menuAuthorizeInfo() {
	     logger.info("跳转到菜单授权管理页面========");
	     return "iot/system/menuAuthorizeInfo";
	}
	 @RequestMapping(value = "/menuAuthorizeUserInfo", method = RequestMethod.GET)
	 public String menuAuthorizeUserInfo() {
	     logger.info("跳转到人员菜单授权管理页面========");
	     return "iot/system/menuAuthorizeUserInfo";
	 }
	 @RequestMapping(value = "/menuAuthorizeRoleInfo", method = RequestMethod.GET)
	 public String menuAuthorizeRoleInfo() {
	     logger.info("跳转到角色菜单授权管理页面========");
	     return "iot/system/menuAuthorizeRoleInfo";
	 }
    
    
	 /**
	     * 跳转到权限授权管理页面
	     *
	     * @return
	 */
	 @RequestMapping(value = "/permissionAuthorizeInfo", method = RequestMethod.GET)
	 public String permissionAuthorizeInfo() {
	     logger.info("跳转到权限授权管理页面========");
	     return "iot/system/permissionAuthorizeInfo";
	 }
	 @RequestMapping(value = "/permissionAuthorizeUserInfo", method = RequestMethod.GET)
	 public String permissionAuthorizeUserInfo() {
	     logger.info("跳转到人员权限授权管理页面========");
	     return "iot/system/permissionAuthorizeUserInfo";
	 }
	 @RequestMapping(value = "/permissionAuthorizeRoleInfo", method = RequestMethod.GET)
	 public String permissionAuthorizeRoleInfo() {
	     logger.info("跳转到角色权限授权管理页面========");
	     return "iot/system/permissionAuthorizeRoleInfo";
	 }
	 
	 /**
	     * 跳转到角色授权管理页面
	     *
	     * @return
	 */
	@RequestMapping(value = "/roleAuthorizeUserInfo", method = RequestMethod.GET)
	public String roleAuthorizeUserInfo() {
	     logger.info("跳转到角色授权管理页面========");
	     return "iot/system/roleAuthorizeUserInfo";
	}
    /**
	  * 跳转到通知列表
	  *
	  * @return
	  */
    @RequestMapping(value = "/notificationInfo", method = RequestMethod.GET)
	 public String notificationInfo() {
			 logger.info("跳转到通知列表========");
			 return "iot/system/notificationInfo";
	 }
    
    
    
	 /**
	     * 跳转到首页
	     *
	     * @return
	     */
	 @RequestMapping(value = "/index", method = RequestMethod.GET)
	 public String index(Model model, HttpServletRequest request) {
		logger.info("跳转到首页========");
		TokenUserVo vo=tokenObtainUtils.getUserInfo(request);
		if(vo==null) {
			model.addAttribute("message",  JsonEnhancer.toJson("无登录用户信息,重新登录"));
			return "login";
		}
		SUserInfo ent = usersService.getById(vo.getId());
		if(ent==null) {
			model.addAttribute("message",  JsonEnhancer.toJson("无登录用户信息,重新登录"));
			return "login";
		}
		Date cdate=ent.getLastLoginTime();
        if(cdate!=null){
	       	long days=DateUtils.pastDays(cdate);
	       	if(days>=60){
	       		model.addAttribute("message",  JsonEnhancer.toJson("已经超过60天没有登录，请重新修改密码"));
	       		return "redirect:/iot/system/indexForPersonInfo";
	       	}
       }
	    return "index";
	 }
	    /**
	     * 跳转到门户工作台首页
	     *
	     * @return
	     */
	 @RequestMapping(value = "/home", method = RequestMethod.GET)
	 public String home(Model model, HttpServletRequest request) {
		 logger.info("跳转到门户工作台首页========");
		 TokenUserVo vo = tokenObtainUtils.getUserInfo(request);
		 if (vo == null) {
			 model.addAttribute("message", JsonEnhancer.toJson("无登录用户信息,重新登录"));
			 return "login";
		 }
		 model.addAttribute("currentUser", vo);
		 return "home";
	 }


	 
	  
	
     
     
}

