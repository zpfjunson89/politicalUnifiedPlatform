package com.renhang.iot.project.service.iot.impl;

import java.util.List;

import com.renhang.iot.project.entity.iot.MAreaBasicInfo;
import com.renhang.iot.project.entity.iot.MDeviceInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MAreaBasicInfoMapper;
import com.renhang.iot.project.service.iot.IMAreaBasicInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 区域表 服务实现类
 * </p>
 *
 * @author zph123
 * @since 2023-11-27
 */
@Service
public class MAreaBasicInfoServiceImpl extends ServiceImpl<MAreaBasicInfoMapper, MAreaBasicInfo> implements IMAreaBasicInfoService {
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
    public  List<MAreaBasicInfo> getMAreaBasicInfoList(QueryParam param){
		return baseMapper.getMAreaBasicInfoList(param); 
	}
	
	/**
     * 获取关联监控列表
     * @param param
     * @return
     */
	@Override
	@Transactional(readOnly = true)
    public List<MDeviceInfo> getAreaRelateDeviceInfoList(QueryParam param){
		return baseMapper.getAreaRelateDeviceInfoList(param); 
	}
	
}
