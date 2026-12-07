package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MDeviceInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.vo.DeviceStatisticVo;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 设备基础信息表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
public interface MDeviceInfoService extends IService<MDeviceInfo> {
	/**
     * 查询总记录数
     * @param param
     * @return
     */
    long count(QueryParam param);

    /**
     * 查询列表
     * @param param
     * @return
     */
    List<MDeviceInfo> getDeviceInfoList(QueryParam param);
    /**
     * 设备数据统计
     *
     * @param param
     * @return
     */
    List<DeviceStatisticVo> countDeviceStatistic();
    
    /**
     * 查询关联用户的设备列表
     * @param param
     * @return
     */
    List<MDeviceInfo> getUserDeviceInfoList(QueryParam param);
    
    /**
     * 查询关联用户的总记录数
     * @param param
     * @return
     */
    long getUserDeviceCount(QueryParam param);
}
