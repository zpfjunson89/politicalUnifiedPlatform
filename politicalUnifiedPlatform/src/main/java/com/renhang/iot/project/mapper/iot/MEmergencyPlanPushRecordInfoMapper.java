package com.renhang.iot.project.mapper.iot;

import com.renhang.iot.project.entity.iot.MEmergencyPlanPushRecordInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 预案推送记录表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
@Mapper
public interface MEmergencyPlanPushRecordInfoMapper extends BaseMapper<MEmergencyPlanPushRecordInfo> {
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
    List<MEmergencyPlanPushRecordInfo> getEmergencyPlanPushRecordInfoList(QueryParam param);
}
