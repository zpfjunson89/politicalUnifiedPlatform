package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.project.entity.iot.MInspectionPlanInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MInspectionPlanInfoMapper;
import com.renhang.iot.project.service.iot.MInspectionPlanInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 巡检计划表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-29
 */
@Service
public class MInspectionPlanInfoServiceImpl extends ServiceImpl<MInspectionPlanInfoMapper, MInspectionPlanInfo> implements MInspectionPlanInfoService {
	
	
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
    public List<MInspectionPlanInfo> getInspectionPlanInfoList(QueryParam param){
		return baseMapper.getInspectionPlanInfoList(param); 
	}
	
}
