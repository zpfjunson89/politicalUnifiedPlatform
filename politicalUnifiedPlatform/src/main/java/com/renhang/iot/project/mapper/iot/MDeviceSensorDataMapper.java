package com.renhang.iot.project.mapper.iot;

import com.renhang.iot.project.entity.iot.MDeviceSensorData;
import com.renhang.iot.project.entity.param.QueryParam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 传感器数据表（原始数据层） Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-06-02
 */
@Mapper
public interface MDeviceSensorDataMapper extends BaseMapper<MDeviceSensorData> {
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
