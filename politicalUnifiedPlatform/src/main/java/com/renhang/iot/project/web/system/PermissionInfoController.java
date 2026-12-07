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
import com.renhang.iot.project.entity.system.SPermissionInfo;
import com.renhang.iot.project.service.system.SPermissionInfoService;
import com.renhang.iot.project.web.BaseController;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

/**
 * <p>
 * 系统权限表 前端控制器
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-09
 */
@Controller
@RequestMapping("/iot/permissionInfo")
public class PermissionInfoController extends BaseController {

    private final Logger logger = LoggerFactory.getLogger(getClass());

    @Autowired
    private SPermissionInfoService permissionInfoService;
    /**
     * 查询权限列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    @LogInfo(name="查权限列表",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/getPermissionInfoList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getPermissionInfoList(@RequestBody(required = false) QueryParam param) {
        try {
            // 查询总记录数
            long count = permissionInfoService.count(param);
            // 查询列表
            List<SPermissionInfo> list = permissionInfoService.getPermissionInfoList(param);
            return SUCCESS(new Res(list, count));
        } catch (Exception e) {
        	e.printStackTrace();
            return FAILED();
        }
    }

    /**
     * 保存权限
     *
     * @param menu
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="保存权限",logType = LogInfoOperationType.insert)
	@RequestMapping(value = "/saveOrUpdatePermissionInfo", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> saveOrUpdatePermissionInfo(@RequestBody SPermissionInfo info) {
        try {
            if (info.getId() == null) {
            	permissionInfoService.save(info);
            } else {
            	permissionInfoService.update(info, new QueryWrapper<SPermissionInfo>().eq("id", info.getId()));
            }
            return SUCCESS();
        } catch (Exception e) {
            logger.error("保存权限失败，params: {}, error: {}", JsonEnhancer.toJson(info), e.getMessage());
            return FAILED();
        }
    }

    /**
     * 删除权限
     *
     * @param id
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="删除权限",logType = LogInfoOperationType.delete)
	@RequestMapping(value = "/deletePermissionInfo/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Res> deletePermissionInfo(@PathVariable("id") Long id) {
        try {
            if (null == id) {
                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
                        ResultEnum.PARAM_ERROR.getMessages() + "|权限ID不能为空");
            }
            permissionInfoService.removeById(id);
            return SUCCESS();
        } catch (Exception e) {
            logger.error("删除权限失败，menu id {}, errors: {}", id, e.getMessage());
            return FAILED();
        }
    }

   
    
    
    
}
