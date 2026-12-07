package com.renhang.iot.project.mapper.iot;

import com.renhang.iot.project.entity.iot.MEmergencyPlanApprovalRecordInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 预案审批记录表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-27
 */
@Mapper
public interface MEmergencyPlanApprovalRecordInfoMapper extends BaseMapper<MEmergencyPlanApprovalRecordInfo> {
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
    List<MEmergencyPlanApprovalRecordInfo> getEmergencyPlanApprovalRecordInfoList(QueryParam param);
}
