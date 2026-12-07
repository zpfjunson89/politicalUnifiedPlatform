package com.renhang.iot.project.web.iot;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.enums.*;
import com.renhang.iot.project.entity.vo.KeyValueVo;
import com.renhang.iot.project.web.BaseController;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

/**
 * <p>
 * 枚举列表 前端控制器
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-25
 */
@Controller
@RequestMapping("/iot/commonInfo")
public class MCommonInfoController extends BaseController {
	private final Logger logger = LoggerFactory.getLogger(getClass());
	
    
    /**
     * 枚举数据状态列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getDataStatusList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getDataStatusList() {
        try {
        	List<KeyValueVo> list = DataStatus.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举数据状态列表失败");
            return FAILED();
        }
    }
    
    /**
     * 枚举布尔值列表（是否）
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getDataTrueList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getDataTrueList() {
        try {
        	List<KeyValueVo> list = DataTrue.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举布尔值列表失败");
            return FAILED();
        }
    }
    
    
    
    
    
    /**
     * 枚举用户类型列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getUserTypeList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getUserTypeList() {
        try {
        	List<KeyValueVo> list = UserType.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举用户类型列表失败");
            return FAILED();
        }
    }
    
    /**
     * 枚举用户状态列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getUserStatusList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getUserStatusList() {
        try {
        	List<KeyValueVo> list = UserStatus.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举用户状态列表失败");
            return FAILED();
        }
    }
    
    /**
     * 枚举用户性别列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getUserGenderList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getUserGenderList() {
        try {
        	List<KeyValueVo> list = UserGender.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举用户性别列表失败");
            return FAILED();
        }
    }
    
    /**
     * 枚举角色类型列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getRoleTypeList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getRoleTypeList() {
        try {
        	List<KeyValueVo> list = RoleType.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举角色类型列表失败");
            return FAILED();
        }
    }
    
    /**
     * 枚举部门类型列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getDepartmentTypeList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getDepartmentTypeList() {
        try {
        	List<KeyValueVo> list = DepartmentTypeEnum.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举部门类型列表失败");
            return FAILED();
        }
    }
    
    /**
     * 枚举菜单类型列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getMenuTypeList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getMenuTypeList() {
        try {
        	List<KeyValueVo> list = MenuType.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举菜单类型列表失败");
            return FAILED();
        }
    }
    
    /**
     * 枚举日志操作类型列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getLogInfoOperationTypeList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getLogInfoOperationTypeList() {
        try {
        	List<KeyValueVo> list = new ArrayList<>();
        	for (LogInfoOperationType enums : LogInfoOperationType.values()) {
        		KeyValueVo vo = new KeyValueVo(enums.getKey(), enums.getVal());
        		list.add(vo);
        	}
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举日志操作类型列表失败");
            return FAILED();
        }
    }
    
    /**
     * 枚举日期类型列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getDateTypeList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getDateTypeList() {
        try {
        	List<KeyValueVo> list = new ArrayList<>();
        	for (DateType enums : DateType.values()) {
        		KeyValueVo vo = new KeyValueVo(enums.getValue(), enums.getName());
        		list.add(vo);
        	}
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举日期类型列表失败");
            return FAILED();
        }
    }
    
    /**
     * 枚举用户排除类型列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getUserExcludedTypeList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getUserExcludedTypeList() {
        try {
        	List<KeyValueVo> list = UserExcludedType.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举用户排除类型列表失败");
            return FAILED();
        }
    }
    
    
    
    
    /**
     * 枚举通知等级
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getNotificationPriorityList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getNotificationPriorityList() {
        try {
        	List<KeyValueVo> list = LevelPriorityEnum.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举等级失败");
            return FAILED();
        }
    }
    /**
     * 枚举通知状态
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getNotificationStatusList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getNotificationStatusList() {
        try {
        	List<KeyValueVo> list = NotifyStatusEnum.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举通知状态失败");
            return FAILED();
        }
    }
    /**
     * 枚举通知类型
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getNotificationTypeList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getNotificationTypeList() {
        try {
        	List<KeyValueVo> list = NotifyTypeEnum.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举通知类型失败");
            return FAILED();
        }
    }
    
    /**
     * 枚举通知渠道列表
     *
     * @param param
     * @return
     */
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/getNotifiChannelList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getNotifiChannelList() {
        try {
        	List<KeyValueVo> list = NotifyChannelEnum.getSimpleList();
            return SUCCESS(list);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("枚举通知渠道列表失败");
            return FAILED();
        }
    }
    
    
}