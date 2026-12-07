package com.renhang.iot.project.service.system.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.LogEntity;
import com.renhang.iot.project.mapper.system.LogMapper;
import com.renhang.iot.project.service.system.ILogService;

/**
 * @author SkyHornBeast
 * 创建日期：2019年9月9日
 */
@Service
public class LogServiceImpl extends ServiceImpl<LogMapper, LogEntity> implements ILogService{
    /**
     * 保存日志
     * @param entity
     */
	@Override
	@Transactional()
    public void insertLog(LogEntity entity) {
		baseMapper.insert(entity);
    }
    /**
     * 查询总记录数
     *
     * @param param
     * @return
     */
    @Override
    @Transactional(readOnly = true)
    public long count(QueryParam param) {
        return baseMapper.count(param);
    }

    /**
     * 查询角色
     *
     * @param param
     * @return
     */
    @Override
    @Transactional(readOnly = true)
    public List<LogEntity> getLogList(QueryParam param) {
        return baseMapper.getLogList(param);
    }
}


