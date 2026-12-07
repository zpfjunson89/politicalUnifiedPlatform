package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MDeviceSensorData;
import com.renhang.iot.project.entity.param.QueryParam;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 传感器数据表（原始数据层） 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-06-02
 */
public interface MDeviceSensorDataService extends IService<MDeviceSensorData> {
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
    List<MDeviceSensorData> getDeviceSensorDataList(QueryParam param);
}
