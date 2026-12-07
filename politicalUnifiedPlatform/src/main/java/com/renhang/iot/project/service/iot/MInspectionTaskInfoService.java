package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MInspectionPlanInfo;
import com.renhang.iot.project.entity.iot.MInspectionTaskInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.vo.TaskNameCountVo;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 巡检任务表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-29
 */
public interface MInspectionTaskInfoService extends IService<MInspectionTaskInfo> {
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
    List<MInspectionTaskInfo> getInspectionTaskInfoList(QueryParam param);
    /**
     * 生成巡检任务（根据计划）
     */
    String generateTasks(MInspectionPlanInfo plan);
    /**
     * 统计任务各个状态总记录数
     * @param param
     * @return
     */
    List<TaskNameCountVo> countTaskStatistic(QueryParam param);
}
