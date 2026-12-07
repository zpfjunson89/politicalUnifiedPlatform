package com.renhang.iot.project.mapper.system;

import com.renhang.iot.project.entity.system.SUserDeviceInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Mapper
public interface SUserDeviceInfoMapper extends BaseMapper<SUserDeviceInfo> {


	   /**
	     * 删除用户设备
	     *
	     * @param param
	     * @return
	     */
	    void  deleteUserDeviceInfo(SUserDeviceInfo entity);
}
