package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.project.entity.iot.MWorkOrderProcessRecord;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MWorkOrderProcessRecordMapper;
import com.renhang.iot.project.service.iot.MWorkOrderProcessRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 工单处理记录表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-28
 */
@Service
public class MWorkOrderProcessRecordServiceImpl extends ServiceImpl<MWorkOrderProcessRecordMapper, MWorkOrderProcessRecord> implements MWorkOrderProcessRecordService {
	/**
     * 查询总记录数
     * @param param
     * @return
     */
	@Override
	@Transactional(readOnly = true)
    public long count(QueryParam param){
		return baseMapper.count(param); 
	}

    /**
     * 查询列表
     * @param param
     * @return
     */
	@Override
	@Transactional(readOnly = true)
    public List<MWorkOrderProcessRecord> getWorkOrderProcessRecordList(QueryParam param){
		return baseMapper.getWorkOrderProcessRecordList(param); 
	}
	
}
