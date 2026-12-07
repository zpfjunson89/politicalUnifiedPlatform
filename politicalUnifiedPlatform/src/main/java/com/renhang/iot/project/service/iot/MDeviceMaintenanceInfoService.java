package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MDeviceMaintenanceInfo;
import com.renhang.iot.project.entity.param.QueryParam;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 设备维护记录表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
public interface MDeviceMaintenanceInfoService extends IService<MDeviceMaintenanceInfo> {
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
    List<MDeviceMaintenanceInfo> getDeviceMantenanceList(QueryParam param);
}
