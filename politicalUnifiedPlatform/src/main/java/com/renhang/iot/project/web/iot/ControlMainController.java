package com.renhang.iot.project.web.iot;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import com.renhang.iot.framwork.annotation.LogInfo;
import com.renhang.iot.project.entity.Res;
import com.renhang.iot.project.entity.enums.LogInfoOperationType;
import com.renhang.iot.project.entity.vo.DeviceStatisticVo;
import com.renhang.iot.project.service.iot.MDeviceInfoService;
import com.renhang.iot.project.web.BaseController;



/**
 * <p>
 * 综合看板 前端控制器
 * </p>
 *
 * @author zph123
 * @since 2022-05-18
 */
@Controller
@RequestMapping("/iot/controlMain")
public class ControlMainController extends BaseController {
	 @Autowired
	 private MDeviceInfoService deviceInfoService;
	/**
     * 统计-设备数据统计分类列表
     * @param param
     * @return
     */
    @LogInfo(name=" 统计-设备数据统计分类列表",logType = LogInfoOperationType.query)
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/countDeviceTypeStatistic", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> countDeviceTypeStatistic() {
        try {
        	List<DeviceStatisticVo> list=deviceInfoService.countDeviceStatistic();
            return SUCCESS(list);
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }
    /**
     * 统计-设备数据统计总值
     * @param param
     * @return
     */
    @LogInfo(name=" 统计-设备数据统计总值",logType = LogInfoOperationType.query)
    @SuppressWarnings({ "rawtypes"})
	@RequestMapping(value = "/countDeviceStatistic", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<Res> countDeviceStatistic() {
        try {
        	DeviceStatisticVo vo =new DeviceStatisticVo();
        	List<DeviceStatisticVo> list=deviceInfoService.countDeviceStatistic();
        	
        	if(list!=null&&list.size()>0) {
        		list.stream().forEach(entity -> {
        			vo.setTotalCount(vo.getTotalCount() + entity.getTotalCount());
        			vo.setFaultCount(vo.getFaultCount()+entity.getFaultCount());
        			vo.setLostLineCount(vo.getLostLineCount()+entity.getLostLineCount());
        			vo.setMaintenanceCount(vo.getMaintenanceCount()+entity.getMaintenanceCount());
        			vo.setOnLineCount(vo.getOnLineCount()+entity.getOnLineCount());
        		});
        	}
            return SUCCESS(vo);
        } catch (Exception e) {
            e.printStackTrace();
            return FAILED();
        }
    }
    
    
    
    
    
}

