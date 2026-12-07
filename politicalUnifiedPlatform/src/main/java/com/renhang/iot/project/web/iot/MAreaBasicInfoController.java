package com.renhang.iot.project.web.iot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.renhang.iot.common.util.CommonUtils;
import com.renhang.iot.common.util.IdUtils;
import com.renhang.iot.framwork.annotation.LogInfo;
import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.enums.LogInfoOperationType;
import com.renhang.iot.project.entity.enums.ResultEnum;
import com.renhang.iot.project.entity.iot.MAreaBasicInfo;
import com.renhang.iot.project.entity.iot.MDeviceInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.service.iot.IMAreaBasicInfoService;
import com.renhang.iot.project.service.iot.MDeviceInfoService;
import com.renhang.iot.project.web.BaseController;

/**
 * <p>
 * 区域组态相关 前端控制器
 * </p>
 *
 * @author zph123
 * @since 2022-05-18
 */
@Controller
@RequestMapping("/iot/areaInfo")
public class MAreaBasicInfoController extends BaseController {
	 private final Logger logger = LoggerFactory.getLogger(getClass());
	 @Autowired
	 private IMAreaBasicInfoService areaInfoService;
	 @Autowired
	 private MDeviceInfoService deviceInfoService;
	 
	 
    /**
     * 查询区域区域
     *
     * @param param
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="查询基本区域列表",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/getmajarAreaInfoList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getmajarAreaInfoList(@RequestBody(required = false) QueryParam param) {
        try {
            List<MAreaBasicInfo> areaInfoList = areaInfoService.getMAreaBasicInfoList(param);
            return SUCCESS(areaInfoList);
        } catch (Exception e) {
        	e.printStackTrace();
        	logger.error("查询基本区域列表失败");
            return FAILED();
        }
    }
    
    @SuppressWarnings("rawtypes")
    @LogInfo(name="查询树形区域列表",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/getTreeAreaInfoList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getTreeAreaInfoList(@RequestBody(required = false) QueryParam param) {
        try {
            List<MAreaBasicInfo> areaInfoList = areaInfoService.getMAreaBasicInfoList(param);
            areaInfoList = CommonUtils.createTree(areaInfoList);
            return SUCCESS(areaInfoList);
        } catch (Exception e) {
        	e.printStackTrace();
            return FAILED();
        }
    }
    
    /**
     * 修改
     *
     * @param areaInfo
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="更新区域",logType = LogInfoOperationType.insertOrUpdate)
	@RequestMapping(value = "/saveOrUpdateAreaInfo", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> saveOrUpdateAreaInfo(@RequestBody @Validated MAreaBasicInfo areaInfo) {
    	 try {
             if (areaInfo.getId() == null||StringUtils.isBlank(areaInfo.getId())) {
            	 areaInfo.setId(IdUtils.simpleUUID());
            	 areaInfoService.save(areaInfo);
             } else {
            	 areaInfoService.update(areaInfo, new QueryWrapper<MAreaBasicInfo>().eq("id", areaInfo.getId()));
             }
             return SUCCESS();
         } catch (Exception e) {
             e.printStackTrace();
             return FAILED();
         }
    }

    /**
     * 删除区域
     *
     * @param id
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="删除区域",logType = LogInfoOperationType.delete)
	@RequestMapping(value = "/deleteAreaInfo/{id}", method = RequestMethod.GET)
    @ResponseBody
    public ResponseEntity<Res> deleteAreaInfo(@PathVariable("id") String id) {
        try {
            if (null == id) {
                return FAILED(ResultEnum.PARAM_ERROR.getCode(),
                        ResultEnum.PARAM_ERROR.getMessages() + "|区域ID不能为空");
            }
            List<MDeviceInfo> list = deviceInfoService.list(new QueryWrapper<MDeviceInfo>().eq("area_id", id));
            if (null != list && !list.isEmpty()) {
                return FAILED(ResultEnum.PARAM_ERROR.getCode(), "请先删除此区域关联的设备点");
            }
            areaInfoService.removeById(id);
            return SUCCESS();
        } catch (Exception e) {
            return FAILED();
        }
    }
   
    
    
    /**
     * 获取区域关联监控列表
     * @param param
     * @return
     */
    @SuppressWarnings("rawtypes")
    @LogInfo(name="获取区域关联监控列表",logType = LogInfoOperationType.query)
	@RequestMapping(value = "/getAreaRelateDeviceInfoList", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> getAreaRelateDeviceInfoList(@RequestBody(required = false) QueryParam param) {
        try {
        	Map<String,List<MDeviceInfo>>map=new HashMap<String,List<MDeviceInfo>>();
        	List<MDeviceInfo> list = areaInfoService.getAreaRelateDeviceInfoList(param);
            if(list!=null&&list.size()>0) {
            	for(MDeviceInfo ent:list) {
            		String areaName=ent.getAreaName();
            		List<MDeviceInfo> mapList=map.get(areaName);
            		if(mapList==null) {
            			mapList=new ArrayList<MDeviceInfo>();
            		}
            		mapList.add(ent);
            		map.put(areaName, mapList);
            	}
            }
            return SUCCESS(map);
        } catch (Exception e) {
        	e.printStackTrace();
            return FAILED();
        }
    }
    
    
    
    
    
    
    
    
    
    
}

