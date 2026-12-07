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
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.service.system.SMenuInfoService;
import com.renhang.iot.project.web.BaseController;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

/**
 * <p>
 * 系统菜单表 前端控制器
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Controller
@RequestMapping("/iot/menuInfo")
public class MenuInfoController extends BaseController {
	private final Logger logger = LoggerFactory.getLogger(getClass());
	@Autowired
    private CommonlyUsedUtils commonlyUsedUtils;
	@Autowired
 	private SMenuInfoService menuInfoService;
	
	
	/**
     * 查询菜单
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/getMenuList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getMenuList(@RequestBody QueryParam param) {
        try {
            // 查询总记录数
            long count = menuInfoService.count(param);
            List<SMenuInfo> list = menuInfoService.getMenuInfoList(param);
            return SUCCESS(new Res(list, count));
        } catch (Exception e) {
            logger.error("查询所菜单失败，params: {}，errors: {}", JsonEnhancer.toJson(param), e.getMessage());
            return FAILED();
        }
    }
	/**
     * 查询树形菜单
     *
     * @param param
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="查询树形菜单",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/getTreeMenuList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getTreeMenuList(@RequestBody(required = false) QueryParam param) {
        try {
            List<SMenuInfo> ttlist = menuInfoService.getMenuInfoList(param);
            ttlist = commonlyUsedUtils.createMenuTree(ttlist);
            return SUCCESS(ttlist);
        } catch (Exception e) {
        	e.printStackTrace();
            return FAILED();
        }
    }
   
    /**
     * 保存菜单
     *
     * @param menu
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="保存菜单",logType = LogInfoOperationType.insert)
	@RequestMapping(value = "/saveOrUpdateMenu", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> saveOrUpdateMenu(@RequestBody SMenuInfo menu) {
        try {
            if (menu.getId() == null) {
                menuInfoService.save(menu);
            } else {
                menuInfoService.update(menu, new QueryWrapper<SMenuInfo>().eq("id", menu.getId()));
            }
            return SUCCESS();
        } catch (Exception e) {
            logger.error("保存菜单失败，params: {}, error: {}", JsonEnhancer.toJson(menu), e.getMessage());
            return FAILED();
        }
    }

    /**
     * 删除菜单
     *
     * @param id
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="删除菜单",logType = LogInfoOperationType.delete)
	@RequestMapping(value = "/deleteMenu/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Res> deleteMenu(@PathVariable("id") String id) {
        try {
            if (null == id) {
                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
                        ResultEnum.PARAM_ERROR.getMessages() + "|菜单ID不能为空");
            }
            menuInfoService.removeById(id);
            return SUCCESS();
        } catch (Exception e) {
            logger.error("删除菜单失败，menu id {}, errors: {}", id, e.getMessage());
            return FAILED();
        }
    }
    
    
    
}
