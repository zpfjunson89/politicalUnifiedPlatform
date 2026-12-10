package com.renhang.iot.project.web.system;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.renhang.iot.common.util.CommonlyUsedUtils;
import com.renhang.iot.common.util.Constants;
import com.renhang.iot.common.util.JsonEnhancer;
import com.renhang.iot.common.util.StringUtils;
import com.renhang.iot.common.util.TokenObtainUtils;
import com.renhang.iot.common.util.sign.VerifyUtils;
import com.renhang.iot.framwork.annotation.LogInfo;
import com.renhang.iot.framwork.annotation.RepeatSubmit;
import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.enums.LogInfoOperationType;
import com.renhang.iot.project.entity.enums.MenuType;
import com.renhang.iot.project.entity.enums.ResultEnum;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.param.UserBatchOperateParam;
import com.renhang.iot.project.entity.param.UserOtherInfoParam;
import com.renhang.iot.project.entity.param.UserPasswordInfoParam;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.entity.system.SPermissionInfo;
import com.renhang.iot.project.entity.system.SRoleInfo;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.entity.system.SUserMenuInfo;
import com.renhang.iot.project.entity.system.SUserPermissionInfo;
import com.renhang.iot.project.entity.system.SUserRoleInfo;
import com.renhang.iot.project.service.iot.TCommonInfoService;
import com.renhang.iot.project.service.system.SMenuInfoService;
import com.renhang.iot.project.service.system.SPermissionInfoService;
import com.renhang.iot.project.service.system.SUserInfoService;
import com.renhang.iot.project.service.system.SUserMenuInfoService;
import com.renhang.iot.project.service.system.SUserPermissionInfoService;
import com.renhang.iot.project.service.system.SUserRoleInfoService;
import com.renhang.iot.project.web.BaseController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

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
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

/**
 * <p>
 * 系统用户表 前端控制器
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Controller
@RequestMapping("/iot/userInfo")
public class UserInfoController extends BaseController {
		private final Logger logger = LoggerFactory.getLogger(getClass());
	 	@Autowired
	 	private SUserInfoService userInfoService;
	 	@Autowired
	 	private SUserPermissionInfoService userPermissionInfoService;
	 	@Autowired
	 	private SUserMenuInfoService userMenuInfoService;
	 	@Autowired
	 	private SUserRoleInfoService userRoleInfoService;
	 	@Autowired
		private TokenObtainUtils tokenObtainUtils;
	 	@Autowired
		private VerifyUtils verifyUtils;
	 	@Autowired
		private TCommonInfoService commonInfoService;
	 	@Autowired
		private SMenuInfoService menuInfoService;
	 	@Autowired
		private SPermissionInfoService permissionInfoService;
	 	@Autowired
		private CommonlyUsedUtils commonlyUsedUtils;
	 	/**
	     * 查询所有用户信息
	     *
	     * @param param
	     * @return
	     */
	    @SuppressWarnings({ "rawtypes", "unchecked" })
		@RequestMapping(value = "/getUserInfoList", method = RequestMethod.POST)
	    @ResponseBody
	    public ResponseEntity<Res> getUserInfoList(@RequestBody QueryParam param) {
	        try {
	            // 查询总记录数
	            long count = userInfoService.count(param);
	            List<SUserInfo> list = userInfoService.getUserInfoList(param);
	            return SUCCESS(new Res(list, count));
	        } catch (Exception e) {
	            logger.error("查询所有用户失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
	            return FAILED();
	        }
	    }
	    

	    /**
	     * 保存或者更新用户
	     *
	     * @param users
	     * @return
	     */
	    @RepeatSubmit
	    @LogInfo(name="保存或者更新用户",logType = LogInfoOperationType.insertOrUpdate)
	    @SuppressWarnings("rawtypes")
		@RequestMapping(value = "/saveUpdateUserInfo", method = RequestMethod.POST)
	    @ResponseBody
	    public ResponseEntity<Res> saveUpdateUserInfo(
	    		@RequestParam(value="file",required=false) MultipartFile file,
	    		@RequestParam(required=false) String userName,
	    		@RequestParam(required=false) String account,
	    		@RequestParam(required=false) String gender,
	    		@RequestParam(required=false) String authUserId,
	    		@RequestParam(required=false) Long id,
	    		@RequestParam(required=false) String email,
	    		@RequestParam(required=false) String mobile
	    		) {
	        try {
	        	String avater="";
	        	if(file!=null&&!file.isEmpty()){
	        		JSONObject result =saveCommonFile(file,"picture/userInfo/");
	            	if(result!=null) {
	            		 avater=result.get("filePath")+"";
	            	}
	    		}
	        	email=verifyUtils.signEncryptData(email);
	            mobile=verifyUtils.signEncryptData(mobile);
	        	Date toDay=new Date();
	            if (id == null) {//表示新增
	            	SUserInfo users=new SUserInfo(); 
	            	if(StringUtils.isNotBlank(account)){
	            		SUserInfo user = userInfoService.getOne(new QueryWrapper<SUserInfo>().eq("account", account));
	            		if(user!=null){
	            			return FAILED("当前账号"+account+"已存在,不能重复！");
	            		}
	            	}
	            	if(StringUtils.isEmpty(avater)) {
	            		avater="/picture/01.png";
	            	}
	            	//加密数据
		            String eData=verifyUtils.signEncryptData(Constants.DEFAULT_PASSWORD);
	            	users.setPassword(eData);
	            	users.setAccount(account);
	            	users.setUserName(userName);
	            	users.setGender(gender);
	                users.setAvatar(avater);
	                users.setCreateTime(toDay);
	                users.setUpdateTime(toDay);
	                users.setStatus("1");
	                users.setMobile(mobile);
	                users.setEmail(email);
	                users.setAuthUserId(authUserId);
	                userInfoService.save(users);
	                updateUserSignData(users);
	            } else {
	            	SUserInfo oldUser = userInfoService.getById(id);
	            	oldUser.setAccount(account);
	            	oldUser.setUserName(userName);
	            	oldUser.setGender(gender);
	            	oldUser.setUpdateTime(toDay);
	            	oldUser.setMobile(mobile);
	            	oldUser.setEmail(email);
	            	oldUser.setAuthUserId(authUserId);
	            	if(StringUtils.isNotBlank(avater)) {
	            		oldUser.setAvatar(avater);
	            	}
	                userInfoService.updateById(oldUser);
	                updateUserSignData(oldUser);
	            }
	            
	            return SUCCESS();
	        } catch (Exception e) {
	            e.printStackTrace();
	            return FAILED("保存用户失败，请联系后台管理员");
	        }
	    }

	    /**
	     * 启动禁用用户
	     *
	     * @param id
	     * @return
	     */
	    @LogInfo(name="启动禁用用户接口",logType = LogInfoOperationType.update)
	    @SuppressWarnings("rawtypes")
		@RequestMapping(value = "/startDisabledUser", method = RequestMethod.POST)
	    @ResponseBody
	    public ResponseEntity<Res> startDisabledUser(@RequestBody UserOtherInfoParam param) {
	        try {
	            if (null == param.getId()) {
	                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
	                        ResultEnum.PARAM_ERROR.getMessages() + "|用户ID不能为空");
	            }
	            if (StringUtils.isEmpty(param.getStatus())) {
	            	return FAILED(ResultEnum.PARAM_ERROR.getCode(),
	                        ResultEnum.PARAM_ERROR.getMessages() + "|用户状态不能为空");
	            }
	            SUserInfo oldUser = userInfoService.getById(param.getId());
	            if(oldUser==null){
	            	 return FAILED(ResultEnum.PARAM_ERROR.getCode(),
	                         ResultEnum.PARAM_ERROR.getMessages() + "|用户不能为空");
	            }
	            oldUser.setStatus(param.getStatus());
	            oldUser.setUpdateTime(new Date());
	        	userInfoService.updateById(oldUser);
	        	
	            return SUCCESS();
	        } catch (Exception e) {
	            logger.error("启动禁用用户失败，menu id {}, errors: {}", JsonEnhancer.toJson(param), e.getMessage());
	            return FAILED();
	        }
	    }
	    /**
	     * 删除用户
	     *
	     * @param id
	     * @return
	     */
	    @LogInfo(name="删除用户",logType = LogInfoOperationType.delete)
	    @SuppressWarnings("rawtypes")
		@RequestMapping(value = "/deleteUserInfo/{id}", method = RequestMethod.GET)
	    @ResponseBody
	    public ResponseEntity<Res> deleteUserInfo(@PathVariable("id") Long id) {
	        try {
	            if (null == id) {
	                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
	                        ResultEnum.PARAM_ERROR.getMessages() + "|用户ID不能为空");
	            }
	            SUserInfo oldUser = userInfoService.getById(id);
	            if(oldUser==null){
	            	 return FAILED(ResultEnum.PARAM_ERROR.getCode(),
	                         ResultEnum.PARAM_ERROR.getMessages() + "|用户不能为空");
	            }
	            userInfoService.removeById(id);
	            return SUCCESS();
	        } catch (Exception e) {
	            logger.error("删除用户失败，menu id {}, errors: {}", id, e.getMessage());
	            return FAILED();
	        }
	    }
	    /**
	     * 重置密码
	     *
	     * @param id
	     * @return
	     */
	    @LogInfo(name="重置密码",logType = LogInfoOperationType.delete)
	    @SuppressWarnings("rawtypes")
		@RequestMapping(value = "/resetPass/{id}", method = RequestMethod.GET)
	    @ResponseBody
	    public ResponseEntity<Res> resetPass(@PathVariable("id") Long id) {
	        try {
	            if (null == id) {
	                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
	                        ResultEnum.PARAM_ERROR.getMessages() + "|用户ID不能为空");
	            }
	            SUserInfo oldUser = userInfoService.getById(id);
	            if(oldUser==null){
	            	 return FAILED(ResultEnum.PARAM_ERROR.getCode(),
	                         ResultEnum.PARAM_ERROR.getMessages() + "|用户不能为空");
	            }
	            //加密数据
	            String eData=verifyUtils.signEncryptData(Constants.DEFAULT_PASSWORD);
	            oldUser.setPassword(eData);
	            oldUser.setUpdateTime(new Date());
	            userInfoService.updateById(oldUser);
	            updateUserSignData(oldUser);
	            return SUCCESS();
	        } catch (Exception e) {
	            logger.error("重置密码失败，menu id {}, errors: {}", id, e.getMessage());
	            return FAILED();
	        }
	    }
	    
	    
	    
	    /**
	     * 更新用户密码
	     *
	     * @param users
	     * @return
	     */
	    @RepeatSubmit
	    @LogInfo(name="更新用户密码",logType = LogInfoOperationType.insertOrUpdate)
	    @SuppressWarnings("rawtypes")
		@RequestMapping(value = "/saveUpdateUserPassWordInfo", method = RequestMethod.POST)
	    @ResponseBody
	    public ResponseEntity<Res> saveUpdateUserPassWordInfo(HttpServletRequest request,HttpServletResponse response,
	    		@RequestBody UserPasswordInfoParam pp) {
	        try {
	        	if (null == pp.getId()) {
	                  return FAILED(ResultEnum.PARAM_ERROR.getCode(),
	                          ResultEnum.PARAM_ERROR.getMessages() + "|用户ID不能为空");
	            }
	        	SUserInfo oldUser = userInfoService.getById(pp.getId());
	        	if(oldUser==null){
	        		 return FAILED("找不到用户信息");
	        	}
	        	String newPass=pp.getNewPassword();
	        	String oldPass=pp.getOldPassword();
	        	if(newPass.equals(oldPass)){
	        		return FAILED("新密码和原密码一致！");
	        	}
	        	SUserInfo u = userInfoService.getOne(new QueryWrapper<SUserInfo>()
	                    .eq("account", oldUser.getAccount()));
	        	 if (null == u) {
	                 return FAILED("账号输入错误！");
	             }
	        	//加密数据
		        String eData=verifyUtils.signEncryptData(newPass);
	        	oldUser.setPassword(eData);
	            userInfoService.updateById(oldUser);
	            updateUserSignData(oldUser);
	            tokenObtainUtils.deletTokenInCookie(request,response);
	            return SUCCESS();
	        } catch (Exception e) {
	        	e.printStackTrace();
	            logger.error("保存用户失败，params: {}, error: {}", "", e.getMessage());
	            return FAILED();
	        }
	    }
	    /**
	     * 获取用户详情
	     *
	     * @param id
	     * @return
	     */
	    @LogInfo(name="获取用户详情",logType = LogInfoOperationType.delete)
	    @SuppressWarnings("rawtypes")
		@RequestMapping(value = "/getUserInfo/{id}", method = RequestMethod.GET)
	    @ResponseBody
	    public ResponseEntity<Res> getUserInfo(@PathVariable("id") Long id) {
	        try {
	            if (null == id) {
	                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
	                        ResultEnum.PARAM_ERROR.getMessages() + "|用户ID不能为空");
	            }
	            SUserInfo oldUser = userInfoService.getById(id);
	            if(oldUser==null){
	            	 return FAILED(ResultEnum.PARAM_ERROR.getCode(),
	                         ResultEnum.PARAM_ERROR.getMessages() + "|用户不能为空");
	            }
	            //解密
	        	String mobile=oldUser.getMobile();
	        	String email=oldUser.getEmail();
	        	if(StringUtils.isNotBlank(mobile)){
	        		mobile=verifyUtils.verifyDecryptData(mobile);
	        		oldUser.setMobile(mobile);
	        	}
	        	if(StringUtils.isNotBlank(email)){
	        		email=verifyUtils.verifyDecryptData(email);
	        		oldUser.setEmail(email);
	        	}
	            return SUCCESS(oldUser);
	        } catch (Exception e) {
	            logger.error("获取用户详情失败，menu id {}, errors: {}", id, e.getMessage());
	            return FAILED();
	        }
	    }
	    
	    

	    /**
	     * 查询用户个人拥有的权限列表
	     *
	     * @param param
	     * @return
	     */
	    @SuppressWarnings({ "rawtypes", "unchecked" })
	    @LogInfo(name="查询用户个人拥有的权限列表",logType = LogInfoOperationType.query)
		@RequestMapping(value = "/getUserPersonalPermissionInfoList", method = RequestMethod.POST)
	    @ResponseBody
	    public ResponseEntity<Res> getUserPersonalPermissionInfoList(HttpServletRequest request,
	    		@RequestBody(required = false) QueryParam param) {
	        try {
	            // 查询总记录数
	            long count = userPermissionInfoService.count(param);
	            // 查询列表
	            List<SPermissionInfo> list = userPermissionInfoService.getUserPermissionInfoList(param);
	            return SUCCESS(new Res(list, count));
	        } catch (Exception e) {
	        	e.printStackTrace();
	            return FAILED();
	        }
	    }
	    /**
	     * 更新用户个人拥有的权限列表
	     *
	     * @param param
	     * @return
	     */
	    @SuppressWarnings({ "rawtypes", "unchecked"})
	    @LogInfo(name="更新用户个人拥有的权限列表",logType = LogInfoOperationType.query)
		@RequestMapping(value = "/updatUserPersonalPermissionInfoList", method = RequestMethod.POST)
	    @ResponseBody
	    public ResponseEntity<Res> updatUserPersonalPermissionInfoList(@RequestBody(required = false) QueryParam param) {
	        try {
	        	String userId=param.getCondition().get("userId")+"";
	        	List<Integer> permIds=(List<Integer>) param.getCondition().get("permIds");
	        	System.out.println(permIds);
	            // 删除用户权限
	        	RelateInfoDeleteParam pp=new RelateInfoDeleteParam(userId,"");
	        	userPermissionInfoService.deleteUserPermissionInfo(pp);
	            // 新增用户权限
	            if(permIds!=null&&permIds.size()>0) {
	            	for(Integer perId:permIds) {
	            		SUserPermissionInfo tt =new SUserPermissionInfo(perId,Integer.parseInt(userId));
	            		userPermissionInfoService.save(tt);
	            	}
	            }
	            return SUCCESS();
	        } catch (Exception e) {
	        	e.printStackTrace();
	            return FAILED();
	        }
	    }
	    
	    
	    
	    /**
	     * 查询用户个人拥有的菜单列表
	     *
	     * @param param
	     * @return
	     */
	    @SuppressWarnings({ "rawtypes", "unchecked" })
	    @LogInfo(name="查询用户个人拥有的菜单列表",logType = LogInfoOperationType.query)
		@RequestMapping(value = "/getUserPersonalMenuInfoList", method = RequestMethod.POST)
	    @ResponseBody
	    public ResponseEntity<Res> getUserPersonalMenuInfoList(@RequestBody(required = false) QueryParam param) {
	        try {
	            // 查询总记录数
	            long count = userMenuInfoService.count(param);
	            // 查询列表
	            List<SMenuInfo> list = userMenuInfoService.getUserMenuInfoInfoList(param);
	            return SUCCESS(new Res(list, count));
	        } catch (Exception e) {
	        	e.printStackTrace();
	            return FAILED();
	        }
	    }
	    /**
	     * 更新用户个人拥有的菜单列表
	     *
	     * @param param
	     * @return
	     */
	    @SuppressWarnings({ "rawtypes", "unchecked"})
	    @LogInfo(name="更新用户个人拥有的菜单列表",logType = LogInfoOperationType.query)
		@RequestMapping(value = "/updatUserPersonalMenuInfoList", method = RequestMethod.POST)
	    @ResponseBody
	    public ResponseEntity<Res> updatUserPersonalMenuInfoList(@RequestBody(required = false) QueryParam param) {
	        try {
	        	String userId=param.getCondition().get("userId")+"";
	        	List<Integer> menuIds=(List<Integer>) param.getCondition().get("menuIds");
	            // 删除用户菜单
	        	RelateInfoDeleteParam pp=new RelateInfoDeleteParam(userId,"");
	        	userMenuInfoService.deleteUserMenuInfo(pp);
	            // 新增用户菜单
	            if(menuIds!=null&&menuIds.size()>0) {
	            	for(Integer mId:menuIds) {
	            		SUserMenuInfo tt =new SUserMenuInfo(mId,Integer.parseInt(userId));
	            		userMenuInfoService.save(tt);
	            	}
	            }
	            updateUserMenuSignDataContent(userId,menuIds);
	            return SUCCESS();
	        } catch (Exception e) {
	        	e.printStackTrace();
	            return FAILED();
	        }
	    }
	 
	    /**
	     * 查询用户个人拥有的角色列表
	     *
	     * @param param
	     * @return
	     */
	    @SuppressWarnings({ "rawtypes", "unchecked" })
	    @LogInfo(name="查询用户个人拥有的角色列表",logType = LogInfoOperationType.query)
		@RequestMapping(value = "/getUserPersonalRoleInfoList", method = RequestMethod.POST)
	    @ResponseBody
	    public ResponseEntity<Res> getUserPersonalRoleInfoList(@RequestBody(required = false) QueryParam param) {
	        try {
	            // 查询总记录数
	            long count = userRoleInfoService.count(param);
	            // 查询列表
	            List<SRoleInfo> list = userRoleInfoService.getUserRoleInfoList(param);
	            return SUCCESS(new Res(list, count));
	        } catch (Exception e) {
	        	e.printStackTrace();
	            return FAILED();
	        }
	    }
	    /**
	     * 更新用户个人拥有的角色列表
	     *
	     * @param param
	     * @return
	     */
	    @SuppressWarnings({ "rawtypes", "unchecked"})
	    @LogInfo(name="更新用户个人拥有的角色列表",logType = LogInfoOperationType.query)
		@RequestMapping(value = "/updatUserPersonalRoleInfoList", method = RequestMethod.POST)
	    @ResponseBody
	    public ResponseEntity<Res> updatUserPersonalRoleInfoList(@RequestBody(required = false) QueryParam param) {
	        try {
	        	String userId=param.getCondition().get("userId")+"";
	        	List<Integer> roleIds=(List<Integer>) param.getCondition().get("roleIds");
	            // 删除用户角色
	        	RelateInfoDeleteParam pp=new RelateInfoDeleteParam(userId,"");
	        	userRoleInfoService.deleteUserRoleInfo(pp);
	            // 新增用户菜单
	            if(roleIds!=null&&roleIds.size()>0) {
	            	for(Integer rId:roleIds) {
	            		SUserRoleInfo tt =new SUserRoleInfo(rId,Integer.parseInt(userId));
	            		userRoleInfoService.save(tt);
	            	}
	            }
	            updateUserRoleSignDataContent(userId,roleIds);
	            return SUCCESS();
	        } catch (Exception e) {
	        	e.printStackTrace();
	            return FAILED();
	        }
	    }
	 //用户基本信息签名数据
	 private void updateUserSignData(SUserInfo entity) {
		 String account=entity.getAccount();
		 String password=entity.getPassword();
		 String authUserId=entity.getAuthUserId();
		 String reUserData=account+"=@="+password+"=@="+authUserId;
		 String signDataStr=verifyUtils.signData(reUserData);
		 entity.setSignDataContent(signDataStr);
	 }
	//用户菜单签名数据
	 private void updateUserMenuSignDataContent(String userId, List<Integer> menuIds) {
		 SUserInfo info=userInfoService.getById(userId);
		 if(info!=null) {
			 String listStr=JsonEnhancer.listToJson(menuIds);
			 String signDataStr=verifyUtils.signData(listStr);
			 info.setMenuSignDataContent(signDataStr);
			 userInfoService.updateById(info);
		 }
	}
	//用户角色信息签名数据
	 private void updateUserRoleSignDataContent(String userId,List<Integer> roleIds) {
		 SUserInfo info=userInfoService.getById(userId);
		 if(info!=null) {
			 String listStr=JsonEnhancer.listToJson(roleIds);
			 String signDataStr=verifyUtils.signData(listStr);
			 info.setRoleSignDataContent(signDataStr);
			 userInfoService.updateById(info);
		 }
	}

	 /**
	  * 查询指定用户最终拥有的菜单树（个人授权 + 角色授权合并，仅链接菜单）
	  *
	  * @param param condition.userId
	  * @return
	  */
	 @SuppressWarnings("rawtypes")
	 @LogInfo(name="查询指定用户最终菜单树",logType = LogInfoOperationType.query)
	 @RequestMapping(value = "/getUserFinalMenuTreeList", method = RequestMethod.POST)
	 @ResponseBody
	 public ResponseEntity<Res> getUserFinalMenuTreeList(@RequestBody(required = false) QueryParam param) {
		 try {
			 Integer userId = getConditionUserId(param);
			 if (userId == null) {
				 return FAILED("缺少用户ID参数");
			 }
			 Set<Integer> menuIds = commonInfoService.getUserFinalAllMenuList(userId);
			 if (menuIds == null || menuIds.isEmpty()) {
				 return SUCCESS(new ArrayList<SMenuInfo>());
			 }
			 // 获取链接菜单（排除按钮菜单、移动端菜单），与门户侧边栏菜单口径一致
			 List<SMenuInfo> menuList = menuInfoService.getUserMenuOrButtonInfoList(menuIds, MenuType.type_00.getKey(), "pc");
			 // 补一个“管理系统”根节点，保证树结构与门户侧边栏一致
			 menuList.add(new SMenuInfo(1, "管理系统"));
			 List<SMenuInfo> list = menuList.stream()
				 .filter(Objects::nonNull)
				 .collect(Collectors.toMap(
					 SMenuInfo::getId,
					 Function.identity(),
					 (existing, replacement) -> existing
				 ))
				 .values()
				 .stream()
				 .sorted(Comparator.comparingInt(menu -> parseSortValue(menu.getSorted())))
				 .collect(Collectors.toList());
			 return SUCCESS(commonlyUsedUtils.createMenuTree(list));
		 } catch (Exception e) {
			 e.printStackTrace();
			 logger.error("查询指定用户最终菜单树失败，{}", e.getMessage());
			 return FAILED();
		 }
	 }

	 /**
	  * 查询指定用户最终拥有的操作权限列表（个人授权 + 角色授权合并）
	  *
	  * @param param condition.userId
	  * @return
	  */
	 @SuppressWarnings("rawtypes")
	 @LogInfo(name="查询指定用户最终操作权限列表",logType = LogInfoOperationType.query)
	 @RequestMapping(value = "/getUserFinalPermissionList", method = RequestMethod.POST)
	 @ResponseBody
	 public ResponseEntity<Res> getUserFinalPermissionList(@RequestBody(required = false) QueryParam param) {
		 try {
			 Integer userId = getConditionUserId(param);
			 if (userId == null) {
				 return FAILED("缺少用户ID参数");
			 }
			 Set<Integer> permIds = commonInfoService.getUserFinalOperPermissions(userId);
			 if (permIds == null || permIds.isEmpty()) {
				 return SUCCESS(new ArrayList<SPermissionInfo>());
			 }
			 List<SPermissionInfo> list = permissionInfoService.getUserPermissionInfoList(permIds);
			 return SUCCESS(list);
		 } catch (Exception e) {
			 e.printStackTrace();
			 logger.error("查询指定用户最终操作权限失败，{}", e.getMessage());
			 return FAILED();
		 }
	 }

	 /**
	  * 维护账号的所属部门与关联人员（A1 组织与人员分离）
	  *
	  * @param param userId/deptId/personId
	  * @return
	  */
	 @LogInfo(name="维护账号组织与人员",logType = LogInfoOperationType.update)
	 @SuppressWarnings("rawtypes")
	 @RequestMapping(value = "/updateUserDeptAndPerson", method = RequestMethod.POST)
	 @ResponseBody
	 public ResponseEntity<Res> updateUserDeptAndPerson(@RequestBody UserBatchOperateParam param) {
		 try {
			 if (param == null || param.getUserId() == null) {
				 return FAILED(ResultEnum.PARAM_ERROR.getCode(),
						 ResultEnum.PARAM_ERROR.getMessages() + "|用户ID不能为空");
			 }
			 SUserInfo user = userInfoService.getById(param.getUserId());
			 if (user == null) {
				 return FAILED("用户不存在");
			 }
			 user.setDepartmentId(StringUtils.isBlank(param.getDeptId()) ? null : param.getDeptId().trim());
			 user.setPersonId(param.getPersonId());
			 user.setUpdateTime(new Date());
			 userInfoService.updateById(user);
			 return SUCCESS();
		 } catch (Exception e) {
			 logger.error("维护账号组织与人员失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
			 return FAILED();
		 }
	 }

	 /**
	  * 批量更新用户状态（A1 批量操作）
	  *
	  * @param param ids/status
	  * @return
	  */
	 @LogInfo(name="批量更新用户状态",logType = LogInfoOperationType.update)
	 @SuppressWarnings("rawtypes")
	 @RequestMapping(value = "/batchUpdateUserStatus", method = RequestMethod.POST)
	 @ResponseBody
	 public ResponseEntity<Res> batchUpdateUserStatus(@RequestBody UserBatchOperateParam param) {
		 try {
			 if (param == null || param.getIds() == null || param.getIds().isEmpty()) {
				 return FAILED("请选择需要操作的用户");
			 }
			 if (StringUtils.isEmpty(param.getStatus())) {
				 return FAILED("用户状态不能为空");
			 }
			 SUserInfo update = new SUserInfo();
			 update.setStatus(param.getStatus());
			 update.setUpdateTime(new Date());
			 userInfoService.update(update, new QueryWrapper<SUserInfo>().in("id", param.getIds()));
			 return SUCCESS();
		 } catch (Exception e) {
			 logger.error("批量更新用户状态失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
			 return FAILED();
		 }
	 }

	 /**
	  * 批量调整用户所属部门（A1 批量操作）
	  *
	  * @param param ids/deptId
	  * @return
	  */
	 @LogInfo(name="批量调整用户部门",logType = LogInfoOperationType.update)
	 @SuppressWarnings("rawtypes")
	 @RequestMapping(value = "/batchUpdateUserDept", method = RequestMethod.POST)
	 @ResponseBody
	 public ResponseEntity<Res> batchUpdateUserDept(@RequestBody UserBatchOperateParam param) {
		 try {
			 if (param == null || param.getIds() == null || param.getIds().isEmpty()) {
				 return FAILED("请选择需要操作的用户");
			 }
			 if (StringUtils.isEmpty(param.getDeptId())) {
				 return FAILED("请选择目标部门");
			 }
			 SUserInfo update = new SUserInfo();
			 update.setDepartmentId(param.getDeptId().trim());
			 update.setUpdateTime(new Date());
			 userInfoService.update(update, new QueryWrapper<SUserInfo>().in("id", param.getIds()));
			 return SUCCESS();
		 } catch (Exception e) {
			 logger.error("批量调整用户部门失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
			 return FAILED();
		 }
	 }

	 /**
	  * 批量归档用户（软删 is_deleted=1）
	  *
	  * @param param ids
	  * @return
	  */
	 @LogInfo(name="批量归档用户",logType = LogInfoOperationType.delete)
	 @SuppressWarnings("rawtypes")
	 @RequestMapping(value = "/batchArchiveUserInfo", method = RequestMethod.POST)
	 @ResponseBody
	 public ResponseEntity<Res> batchArchiveUserInfo(@RequestBody UserBatchOperateParam param) {
		 try {
			 if (param == null || param.getIds() == null || param.getIds().isEmpty()) {
				 return FAILED("请选择需要归档的用户");
			 }
			 SUserInfo update = new SUserInfo();
			 update.setIsDeleted(1);
			 update.setUpdateTime(new Date());
			 userInfoService.update(update, new QueryWrapper<SUserInfo>().in("id", param.getIds()));
			 return SUCCESS();
		 } catch (Exception e) {
			 logger.error("批量归档用户失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
			 return FAILED();
		 }
	 }

	 /**
	  * 批量恢复用户（is_deleted=0）
	  *
	  * @param param ids
	  * @return
	  */
	 @LogInfo(name="批量恢复用户",logType = LogInfoOperationType.update)
	 @SuppressWarnings("rawtypes")
	 @RequestMapping(value = "/batchRestoreUserInfo", method = RequestMethod.POST)
	 @ResponseBody
	 public ResponseEntity<Res> batchRestoreUserInfo(@RequestBody UserBatchOperateParam param) {
		 try {
			 if (param == null || param.getIds() == null || param.getIds().isEmpty()) {
				 return FAILED("请选择需要恢复的用户");
			 }
			 SUserInfo update = new SUserInfo();
			 update.setIsDeleted(0);
			 update.setUpdateTime(new Date());
			 userInfoService.update(update, new QueryWrapper<SUserInfo>().in("id", param.getIds()));
			 return SUCCESS();
		 } catch (Exception e) {
			 logger.error("批量恢复用户失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
			 return FAILED();
		 }
	 }

	 /**
	  * 从查询条件中提取用户ID
	  */
	 private Integer getConditionUserId(QueryParam param) {
		 if (param == null || param.getCondition() == null || param.getCondition().get("userId") == null
				 || StringUtils.isBlank(param.getCondition().get("userId") + "")) {
			 return null;
		 }
		 try {
			 return Integer.parseInt(param.getCondition().get("userId") + "");
		 } catch (NumberFormatException e) {
			 return null;
		 }
	 }

}
