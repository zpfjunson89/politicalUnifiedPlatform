package com.renhang.iot.project.mapper.iot;
import com.renhang.iot.project.entity.iot.MDeviceFaultInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 设备故障记录表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Mapper
public interface MDeviceFaultInfoMapper extends BaseMapper<MDeviceFaultInfo> {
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
    List<MDeviceFaultInfo> getDeviceFaultInfoList(QueryParam param);

}
