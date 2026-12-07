package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.project.entity.iot.MDeviceInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.vo.DeviceStatisticVo;
import com.renhang.iot.project.mapper.iot.MDeviceInfoMapper;
import com.renhang.iot.project.service.iot.MDeviceInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 设备基础信息表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Service
public class MDeviceInfoServiceImpl extends ServiceImpl<MDeviceInfoMapper, MDeviceInfo> implements MDeviceInfoService {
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
    public List<MDeviceInfo> getDeviceInfoList(QueryParam param){
		return baseMapper.getDeviceInfoList(param); 
	}
	/**
     * 监控设备数据统计
     *
     * @param param
     * @return
     */
	@Override
	@Transactional(readOnly = true)
    public  List<DeviceStatisticVo>  countDeviceStatistic(){
		return baseMapper.countDeviceStatistic(); 
	}
	
	
	 /**
     * 查询用户关联设备列表
     * @param param
     * @return
     */
	@Override
	@Transactional(readOnly = true)
    public List<MDeviceInfo> getUserDeviceInfoList(QueryParam param){
		return baseMapper.getUserDeviceInfoList( param); 
	}
	
	
	
	 /**
     * 查询关联用户的总记录数
     * @param param
     * @return
     */
	@Override
	@Transactional(readOnly = true)
    public long getUserDeviceCount(QueryParam param){
		return baseMapper.getUserDeviceCount(param); 
	}
	
}
