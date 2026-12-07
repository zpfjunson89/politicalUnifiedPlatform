package com.renhang.iot.project.mapper.iot;

import com.renhang.iot.project.entity.iot.MInspectionPlanInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 巡检计划表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-29
 */
@Mapper
public interface MInspectionPlanInfoMapper extends BaseMapper<MInspectionPlanInfo> {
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
    List<MInspectionPlanInfo> getInspectionPlanInfoList(QueryParam param);
}
