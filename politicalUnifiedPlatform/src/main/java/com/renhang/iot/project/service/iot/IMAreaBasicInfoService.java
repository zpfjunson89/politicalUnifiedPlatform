package com.renhang.iot.project.service.iot;

import java.util.List;

import com.renhang.iot.project.entity.iot.MAreaBasicInfo;
import com.renhang.iot.project.entity.iot.MDeviceInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 区域表 服务类
 * </p>
 *
 * @author zph123
 * @since 2023-11-27
 */
public interface IMAreaBasicInfoService extends IService<MAreaBasicInfo> {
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
    List<MAreaBasicInfo> getMAreaBasicInfoList(QueryParam param);
    /**
     * 获取关联监控列表
     * @param param
     * @return
     */
    List<MDeviceInfo> getAreaRelateDeviceInfoList(QueryParam param);
}
