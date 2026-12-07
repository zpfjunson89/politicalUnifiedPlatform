package com.renhang.iot.project.mapper.iot;

import com.renhang.iot.project.entity.iot.MDeviceInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.vo.DeviceStatisticVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 设备基础信息表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Mapper
public interface MDeviceInfoMapper extends BaseMapper<MDeviceInfo> {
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
     * 监控设备数据统计
     *
     * @param param
     * @return
     */
    List<DeviceStatisticVo>  countDeviceStatistic();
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
