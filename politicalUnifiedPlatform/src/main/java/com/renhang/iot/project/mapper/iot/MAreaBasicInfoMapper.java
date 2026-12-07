package com.renhang.iot.project.mapper.iot;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.renhang.iot.project.entity.iot.MAreaBasicInfo;
import com.renhang.iot.project.entity.iot.MDeviceInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 * 区域表 Mapper 接口
 * </p>
 *
 * @author zph123
 * @since 2023-11-27
 */
@Mapper
public interface MAreaBasicInfoMapper extends BaseMapper<MAreaBasicInfo> {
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
