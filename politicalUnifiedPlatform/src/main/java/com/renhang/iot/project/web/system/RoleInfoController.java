package com.renhang.iot.project.web.system;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.renhang.iot.common.util.JsonEnhancer;
import com.renhang.iot.framwork.annotation.LogInfo;
import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.enums.LogInfoOperationType;
import com.renhang.iot.project.entity.enums.ResultEnum;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.entity.system.SPermissionInfo;
import com.renhang.iot.project.entity.system.SRoleInfo;
import com.renhang.iot.project.entity.system.SRoleMenuInfo;
import com.renhang.iot.project.entity.system.SRolePermissionInfo;
import com.renhang.iot.project.service.system.SRoleInfoService;
import com.renhang.iot.project.service.system.SRoleMenuInfoService;
import com.renhang.iot.project.service.system.SRolePermissionInfoService;
import com.renhang.iot.project.web.BaseController;

import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

/**
 * <p>
 * 系统角色表 前端控制器
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Controller
@RequestMapping("/iot/roleInfo")
public class RoleInfoController extends BaseController {
	private final Logger logger = LoggerFactory.getLogger(getClass());
 	@Autowired
 	private SRoleInfoService roleInfoService;
 	@Autowired
 	private SRolePermissionInfoService rolePermissionInfoService;
 	@Autowired
 	private SRoleMenuInfoService roleMenuInfoService;

 	/**
     * 查询所有角色信息
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/getRoleInfoList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getRoleInfoList(@RequestBody QueryParam param) {
        try {
            // 查询总记录数
            long count = roleInfoService.count(param);
            List<SRoleInfo> list = roleInfoService.getRoleInfoList(param);
            return SUCCESS(new Res(list, count));
        } catch (Exception e) {
            logger.error("查询所有角色失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
            return FAILED();
        }
    }
    
    
    /**
     * 保存角色
     *
     * @param role
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="保存角色",logType = LogInfoOperationType.insertOrUpdate)
	@RequestMapping(value = "/saveOrUpdateRoleInfo", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> saveOrUpdateRoleInfo(@RequestBody SRoleInfo role) {
        try {
            if (role.getId() == null) {
            	roleInfoService.save(role);
            } else {
            	  SRoleInfo entity=roleInfoService.getById(role.getId());
            	  if(entity!=null){
            		  role.setRoleCode(entity.getRoleCode());
            		  roleInfoService.updateById(role);
            	  }
            }
            return SUCCESS();
        } catch (Exception e) {
            logger.error("保存角色失败，params: {}, error: {}", JsonEnhancer.toJson(role), e.getMessage());
            return FAILED();
        }
    }

    /**
     * 删除角色
     *
     * @param id
     * @return
     */
    @LogInfo(name="删除角色",logType = LogInfoOperationType.delete)
    @SuppressWarnings("rawtypes")
	@RequestMapping(value = "/deleteRoleInfo/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Res> deleteRoleInfo(@PathVariable("id") Long id) {
        try {
            if (null == id) {
                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
                        ResultEnum.PARAM_ERROR.getMessages() + "|角色ID不能为空");
            }
            SRoleInfo role=roleInfoService.getById(id);
            if(role!=null){
            	roleInfoService.removeById(id);
                return SUCCESS();
            }
        } catch (Exception e) {
           e.printStackTrace();
        }
        return FAILED();
    }
    
    
    
	 /**
     * 查询角色个人拥有的权限列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    @LogInfo(name="查询角色个人拥有的权限列表",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/getRolePersonalPermissionInfoList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getRolePersonalPermissionInfoList(HttpServletRequest request,
    		@RequestBody(required = false) QueryParam param) {
        try {
            // 查询总记录数
            long count = rolePermissionInfoService.count(param);
            // 查询列表
            List<SPermissionInfo> list = rolePermissionInfoService.getRolePermissionInfoList(param);
            return SUCCESS(new Res(list, count));
        } catch (Exception e) {
        	e.printStackTrace();
            return FAILED();
        }
    }
    /**
     * 更新角色个人拥有的权限列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes", "unchecked"})
    @LogInfo(name="更新角色个人拥有的权限列表",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/updatRolePersonalPermissionInfoList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> updatRolePersonalPermissionInfoList(@RequestBody(required = false) QueryParam param) {
        try {
        	String roleId=param.getCondition().get("roleId")+"";
        	List<Integer> permIds=(List<Integer>) param.getCondition().get("permIds");
        	System.out.println(permIds);
            // 删除角色权限
        	RelateInfoDeleteParam pp=new RelateInfoDeleteParam(Integer.parseInt(roleId),"");
        	rolePermissionInfoService.deleteRolePermissionInfo(pp);
            // 新增角色权限
            if(permIds!=null&&permIds.size()>0) {
            	for(Integer perId:permIds) {
            		SRolePermissionInfo tt =new SRolePermissionInfo(perId,Integer.parseInt(roleId));
            		rolePermissionInfoService.save(tt);
            	}
            }
            return SUCCESS();
        } catch (Exception e) {
        	e.printStackTrace();
            return FAILED();
        }
    }
    
    
    
    /**
     * 查询角色个人拥有的菜单列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    @LogInfo(name="查询角色个人拥有的菜单列表",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/getRolePersonalMenuInfoList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getRolePersonalMenuInfoList(@RequestBody(required = false) QueryParam param) {
        try {
            // 查询总记录数
            long count = roleMenuInfoService.count(param);
            // 查询列表
            List<SMenuInfo> list = roleMenuInfoService.getRoleMenuInfoList(param);
            return SUCCESS(new Res(list, count));
        } catch (Exception e) {
        	e.printStackTrace();
            return FAILED();
        }
    }
    /**
     * 更新角色拥有的菜单列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes", "unchecked"})
    @LogInfo(name="更新角色拥有的菜单列表",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/updatRolePersonalMenuInfoList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> updatRolePersonalMenuInfoList(@RequestBody(required = false) QueryParam param) {
        try {
        	String roleId=param.getCondition().get("roleId")+"";
        	List<Integer> menuIds=(List<Integer>) param.getCondition().get("menuIds");
            // 删除角色菜单
        	RelateInfoDeleteParam pp=new RelateInfoDeleteParam(Integer.parseInt(roleId),"");
        	roleMenuInfoService.deleteRoleMenuInfo(pp);
            // 新增角色菜单
            if(menuIds!=null&&menuIds.size()>0) {
            	for(Integer mId:menuIds) {
            		SRoleMenuInfo tt =new SRoleMenuInfo(mId,Integer.parseInt(roleId));
            		roleMenuInfoService.save(tt);
            	}
            }
            return SUCCESS();
        } catch (Exception e) {
        	e.printStackTrace();
            return FAILED();
        }
    }
 
}
