package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MDeviceInfo;
import com.renhang.iot.project.entity.iot.MSceneRelatedInfo;
import com.renhang.iot.project.entity.iot.MSceneTagInfo;
import com.renhang.iot.project.entity.param.QueryParam;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 场景和标签实体表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-25
 */
public interface MSceneTagInfoService extends IService<MSceneTagInfo> {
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
    List<MSceneTagInfo> getSceneAndTagInfoList(QueryParam param);
    /**
     * 查询场景和标签关联的设备列表
     * @param param
     * @return
     */
    List<MDeviceInfo> getSceneRelateDeviceList(QueryParam param);
    /**
     * 查询场景和标签关联的设备列表记录数
     * @param param
     * @return
     */
    long getSceneRelateDeviceCount(QueryParam param);
    /**
     * 查询场景和标签关联列表
     * @param param
     * @return
     */
    List<MSceneTagInfo> getSceneOrTagInfoListByDeviceId(QueryParam param);
    
    /**
     * 删除场景和标签关联的设备
     * @param param
     * @return
     */
    void deleteSceneRelateDeviceInfo(MSceneRelatedInfo entity);
    
    /**
     * 新增场景和标签关联的设备
     * @param param
     * @return
     */
    void addSceneRelateDeviceInfo(MSceneRelatedInfo entity);
}
