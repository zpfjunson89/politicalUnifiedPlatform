package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.project.entity.iot.MDeviceInfo;
import com.renhang.iot.project.entity.iot.MSceneRelatedInfo;
import com.renhang.iot.project.entity.iot.MSceneTagInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.mapper.iot.MSceneTagInfoMapper;
import com.renhang.iot.project.service.iot.MSceneTagInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 场景和标签实体表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-25
 */
@Service
public class MSceneTagInfoServiceImpl extends ServiceImpl<MSceneTagInfoMapper, MSceneTagInfo> implements MSceneTagInfoService {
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
    public List<MSceneTagInfo> getSceneAndTagInfoList(QueryParam param){
		return baseMapper.getSceneAndTagInfoList(param); 
	}
	 /**
     * 查询场景和标签关联的设备列表
     * @param param
     * @return
     */
	@Override
	@Transactional(readOnly = true)
    public List<MDeviceInfo> getSceneRelateDeviceList(QueryParam param){
		return baseMapper.getSceneRelateDeviceList(param); 
	}
	/**
     * 查询场景和标签关联的设备列表记录数
     * @param param
     * @return
     */
	@Override
	@Transactional(readOnly = true)
    public long getSceneRelateDeviceCount(QueryParam param){
		return baseMapper.getSceneRelateDeviceCount(param); 
	}
	/**
     * 查询场景和标签关联列表
     * @param param
     * @return
     */
	@Override
	@Transactional(readOnly = true)
    public List<MSceneTagInfo> getSceneOrTagInfoListByDeviceId(QueryParam param){
		return baseMapper.getSceneOrTagInfoListByDeviceId(param); 
	}
	/**
     * 删除场景和标签关联的设备
     * @param param
     * @return
     */
	@Override
	@Transactional
    public void deleteSceneRelateDeviceInfo(MSceneRelatedInfo entity){
		 baseMapper.deleteSceneRelateDeviceInfo(entity); 
	}
    
    /**
     * 新增场景和标签关联的设备
     * @param param
     * @return
     */
	@Override
	@Transactional
    public void addSceneRelateDeviceInfo(MSceneRelatedInfo entity){
		 baseMapper.addSceneRelateDeviceInfo(entity); 
	}
	
	
}
