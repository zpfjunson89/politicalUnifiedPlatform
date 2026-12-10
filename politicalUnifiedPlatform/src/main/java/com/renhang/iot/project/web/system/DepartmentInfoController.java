package com.renhang.iot.project.web.system;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.renhang.iot.common.util.CommonlyUsedUtils;
import com.renhang.iot.common.util.JsonEnhancer;
import com.renhang.iot.framwork.annotation.LogInfo;
import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.enums.LogInfoOperationType;
import com.renhang.iot.project.entity.enums.ResultEnum;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SDepartmentInfo;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.service.system.SDepartmentInfoService;
import com.renhang.iot.project.service.system.SUserInfoService;
import com.renhang.iot.project.web.BaseController;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

/**
 * <p>
 * 部门组织架构表 前端控制器
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Controller
@RequestMapping("/iot/departmentInfo")
public class DepartmentInfoController extends BaseController {
	private final Logger logger = LoggerFactory.getLogger(getClass());
	@Autowired
    private CommonlyUsedUtils commonlyUsedUtils;
	@Autowired
 	private SDepartmentInfoService departmentInfoInfoService;
	@Autowired
	private SUserInfoService userInfoService;
	/**
     * 查询树形部门
     *
     * @param param
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="查询树形部门",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/getTreeDepartmentList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getTreeDepartmentList(@RequestBody(required = false) QueryParam param) {
        try {
            List<SDepartmentInfo> ttlist = departmentInfoInfoService.getDepartmentInfoList(param);
            String shFlag=param.getCondition().get("showTree")+"";
            if("showTree".equals(shFlag)) {
            	ttlist = commonlyUsedUtils.createDeptTree(ttlist);
            }
            return SUCCESS(ttlist);
        } catch (Exception e) {
        	e.printStackTrace();
            return FAILED();
        }
    }
   
    /**
     * 保存部门
     *
     * @param menu
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="保存部门",logType = LogInfoOperationType.insert)
	@RequestMapping(value = "/saveOrUpdateDepartment", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> saveOrUpdateDepartment(@RequestBody SDepartmentInfo menu) {
        try {
            if (menu.getId() == null) {
                departmentInfoInfoService.save(menu);
            } else {
                departmentInfoInfoService.update(menu, new QueryWrapper<SDepartmentInfo>().eq("id", menu.getId()));
            }
            return SUCCESS();
        } catch (Exception e) {
            logger.error("保存部门失败，params: {}, error: {}", JsonEnhancer.toJson(menu), e.getMessage());
            return FAILED();
        }
    }

    /**
     * 删除部门
     *
     * @param id
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="删除部门",logType = LogInfoOperationType.delete)
	@RequestMapping(value = "/deleteDepartment/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Res> deleteDepartment(@PathVariable("id") String id) {
        try {
            if (null == id) {
                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
                        ResultEnum.PARAM_ERROR.getMessages() + "|部门ID不能为空");
            }
            // 存在子组织或已关联用户时禁止删除（A1）
            long children = departmentInfoInfoService.count(
                    new QueryWrapper<SDepartmentInfo>().eq("parent_id", id).eq("is_deleted", 0));
            if (children > 0) {
                return FAILED("该组织存在下级组织，请先删除或调整下级组织");
            }
            long users = userInfoService.count(
                    new QueryWrapper<SUserInfo>().eq("department_id", id).eq("is_deleted", 0));
            if (users > 0) {
                return FAILED("该组织已关联用户，请先调整用户所属组织");
            }
            departmentInfoInfoService.removeById(id);
            return SUCCESS();
        } catch (Exception e) {
            logger.error("删除部门失败，menu id {}, errors: {}", id, e.getMessage());
            return FAILED();
        }
    }
}
