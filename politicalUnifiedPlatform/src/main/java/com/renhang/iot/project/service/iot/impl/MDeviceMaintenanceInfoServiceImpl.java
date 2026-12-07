package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.project.entity.iot.MDeviceMaintenanceInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MDeviceMaintenanceInfoMapper;
import com.renhang.iot.project.service.iot.MDeviceMaintenanceInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 设备维护记录表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Service
public class MDeviceMaintenanceInfoServiceImpl extends ServiceImpl<MDeviceMaintenanceInfoMapper, MDeviceMaintenanceInfo> implements MDeviceMaintenanceInfoService {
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
    public List<MDeviceMaintenanceInfo> getDeviceMantenanceList(QueryParam param){
		return baseMapper.getDeviceMantenanceList(param); 
	}
}
