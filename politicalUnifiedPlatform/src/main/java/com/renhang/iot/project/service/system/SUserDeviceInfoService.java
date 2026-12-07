package com.renhang.iot.project.service.system;

import com.renhang.iot.project.entity.system.SUserDeviceInfo;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
public interface SUserDeviceInfoService extends IService<SUserDeviceInfo> {
	

	   
	   /**
	     * 删除用户设备
	     *
	     * @param param
	     * @return
	     */
	    void  deleteUserDeviceInfo(SUserDeviceInfo entity);
}
