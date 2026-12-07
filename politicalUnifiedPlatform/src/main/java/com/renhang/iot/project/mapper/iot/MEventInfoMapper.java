package com.renhang.iot.project.mapper.iot;

import com.renhang.iot.project.entity.iot.MEventInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 事件表（业务抽象层） Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-06-02
 */
@Mapper
public interface MEventInfoMapper extends BaseMapper<MEventInfo> {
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
    List<MEventInfo> getEventInfoList(QueryParam param);
}
