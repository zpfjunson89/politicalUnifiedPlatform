package com.renhang.iot.project.service.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SUserInfo;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 系统用户表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
public interface SUserInfoService extends IService<SUserInfo> {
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
	   List<SUserInfo> getUserInfoList(QueryParam param);
	   /**
	    * 查询用户列表
	    * @param param
	    * @return
	    */
	   List<SUserInfo> getUserInfoListByCode(String code);
}
