package com.renhang.iot.project.mapper.iot;

import com.renhang.iot.project.entity.iot.MInspectionTaskInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.vo.TaskNameCountVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 巡检任务表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-29
 */
@Mapper
public interface MInspectionTaskInfoMapper extends BaseMapper<MInspectionTaskInfo> {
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
     * 统计任务各个状态总记录数
     * @param param
     * @return
     */
    List<TaskNameCountVo> countTaskStatistic(QueryParam param);
}
