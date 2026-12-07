package com.renhang.iot.project.service.system.impl;

import com.renhang.iot.project.entity.system.SUserDeviceInfo;
import com.renhang.iot.project.mapper.system.SUserDeviceInfoMapper;
import com.renhang.iot.project.service.system.SUserDeviceInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Service
public class SUserDeviceInfoServiceImpl extends ServiceImpl<SUserDeviceInfoMapper, SUserDeviceInfo> implements SUserDeviceInfoService {
	


    
    /**
     * 删除用户设备
     *
     * @param param
     * @return
     */
    @Override
    public void  deleteUserDeviceInfo(SUserDeviceInfo entity){
         baseMapper.deleteUserDeviceInfo(entity);
    }
}
