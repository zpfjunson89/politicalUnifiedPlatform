package com.renhang.iot.project.web.system;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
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
import com.renhang.iot.project.entity.system.SRoleDataScopeDept;
import com.renhang.iot.project.entity.system.SRoleMenuInfo;
import com.renhang.iot.project.entity.system.SRolePermissionInfo;
import com.renhang.iot.project.mapper.system.SRoleDataScopeDeptMapper;
import com.renhang.iot.project.service.system.SRoleInfoService;
import com.renhang.iot.project.service.system.SRoleMenuInfoService;
import com.renhang.iot.project.service.system.SRolePermissionInfoService;
import com.renhang.iot.project.web.BaseController;

import jakarta.servlet.http.HttpServletRequest;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
 	@Autowired
 	private SRoleDataScopeDeptMapper roleDataScopeDeptMapper;

 	/**
 	 * 查询角色数据范围（A2 数据权限）
 	 *
 	 * @param id 角色ID
 	 * @return {roleId, dataScope, deptIds}
 	 */
 	@SuppressWarnings("rawtypes")
 	@LogInfo(name="查询角色数据范围",logType = LogInfoOperationType.query)
 	@RequestMapping(value = "/getRoleDataScope/{id}", method = RequestMethod.GET)
 	@ResponseBody
 	public ResponseEntity<Res> getRoleDataScope(@PathVariable("id") Integer id) {
 		try {
 			SRoleInfo role = roleInfoService.getById(id);
 			if (role == null) {
 				return FAILED("角色不存在");
 			}
 			Map<String, Object> data = new HashMap<>();
 			data.put("roleId", id);
 			data.put("dataScope", role.getDataScope() == null ? "1" : role.getDataScope());
 			List<SRoleDataScopeDept> list = roleDataScopeDeptMapper.selectList(
 					new QueryWrapper<SRoleDataScopeDept>().eq("role_id", id));
 			List<String> deptIds = new ArrayList<>();
 			if (list != null) {
 				for (SRoleDataScopeDept item : list) {
 					if (item.getDeptId() != null) {
 						deptIds.add(item.getDeptId());
 					}
 				}
 			}
 			data.put("deptIds", deptIds);
 			return SUCCESS(data);
 		} catch (Exception e) {
 			logger.error("查询角色数据范围失败，id: {}，errors: {}", id, e.getMessage());
 			return FAILED();
 		}
 	}

 	/**
 	 * 保存角色数据范围（A2 数据权限）
 	 *
 	 * @param body roleId/dataScope/deptIds
 	 * @return
 	 */
 	@SuppressWarnings({ "unchecked", "rawtypes" })
 	@LogInfo(name="保存角色数据范围",logType = LogInfoOperationType.insertOrUpdate)
 	@RequestMapping(value = "/saveRoleDataScope", method = RequestMethod.POST)
 	@ResponseBody
 	public ResponseEntity<Res> saveRoleDataScope(@RequestBody Map<String, Object> body) {
 		try {
 			if (body == null || body.get("roleId") == null) {
 				return FAILED("角色ID不能为空");
 			}
 			Integer roleId;
 			try {
 				roleId = Integer.parseInt(body.get("roleId") + "");
 			} catch (NumberFormatException e) {
 				return FAILED("角色ID格式错误");
 			}
 			SRoleInfo role = roleInfoService.getById(roleId);
 			if (role == null) {
 				return FAILED("角色不存在");
 			}
 			String dataScope = body.get("dataScope") == null ? "1" : body.get("dataScope") + "";
 			List<String> deptIds = (List<String>) body.get("deptIds");
 			if ("4".equals(dataScope) && (deptIds == null || deptIds.isEmpty())) {
 				return FAILED("自定义数据范围至少选择一个部门");
 			}
 			role.setDataScope(dataScope);
 			role.setUpdateTime(new Date());
 			roleInfoService.updateById(role);
 			// 全量替换自定义部门
 			roleDataScopeDeptMapper.delete(
 					new QueryWrapper<SRoleDataScopeDept>().eq("role_id", roleId));
 			if ("4".equals(dataScope)) {
 				Date now = new Date();
 				for (String deptId : deptIds) {
 					if (deptId == null || deptId.isEmpty()) {
 						continue;
 					}
 					SRoleDataScopeDept item = new SRoleDataScopeDept();
 					item.setRoleId(roleId);
 					item.setDeptId(deptId);
 					item.setCreateTime(now);
 					roleDataScopeDeptMapper.insert(item);
 				}
 			}
 			return SUCCESS();
 		} catch (Exception e) {
 			logger.error("保存角色数据范围失败，params: {}，errors: {}", JsonEnhancer.toJson(body), e.getMessage());
 			return FAILED();
 		}
 	}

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
