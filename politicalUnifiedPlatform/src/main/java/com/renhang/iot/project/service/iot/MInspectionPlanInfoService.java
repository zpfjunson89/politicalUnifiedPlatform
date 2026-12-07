package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MInspectionPlanInfo;
import com.renhang.iot.project.entity.param.QueryParam;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 巡检计划表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-29
 */
public interface MInspectionPlanInfoService extends IService<MInspectionPlanInfo> {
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
