package com.renhang.iot.project.mapper.iot;

import com.renhang.iot.project.entity.iot.MWorkOrderProcessRecord;
import com.renhang.iot.project.entity.param.QueryParam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 工单处理记录表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-28
 */
@Mapper
public interface MWorkOrderProcessRecordMapper extends BaseMapper<MWorkOrderProcessRecord> {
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
    List<MWorkOrderProcessRecord> getWorkOrderProcessRecordList(QueryParam param);
}
