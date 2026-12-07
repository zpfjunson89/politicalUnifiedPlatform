package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.project.entity.iot.MDeviceSensorData;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MDeviceSensorDataMapper;
import com.renhang.iot.project.service.iot.MDeviceSensorDataService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 传感器数据表（原始数据层） 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-06-02
 */
@Service
public class MDeviceSensorDataServiceImpl extends ServiceImpl<MDeviceSensorDataMapper, MDeviceSensorData> implements MDeviceSensorDataService {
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
    public List<MDeviceSensorData> getDeviceSensorDataList(QueryParam param){
		return baseMapper.getDeviceSensorDataList(param); 
	}
}
