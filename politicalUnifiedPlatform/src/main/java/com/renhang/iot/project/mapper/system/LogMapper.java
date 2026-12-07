package com.renhang.iot.project.mapper.system;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.LogEntity;

/**
 * @author SkyHornBeast
 * 创建日期：2019年9月9日
 */
@Mapper
public interface LogMapper extends BaseMapper<LogEntity> {
	
	 /**
     * 查询总记录数
     * @param param
     * @return
     */
    long count(QueryParam param);

    /**
     * 查询日志
     * @param param
     * @return
     */
    List<LogEntity> getLogList(QueryParam param);
}


