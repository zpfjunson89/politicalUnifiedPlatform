package com.renhang.iot.project.service.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SPermissionInfo;
import com.renhang.iot.project.entity.system.SUserPermissionInfo;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 用户关联权限 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-04-23
 */
public interface SUserPermissionInfoService extends IService<SUserPermissionInfo> {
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
	   List<SPermissionInfo> getUserPermissionInfoList(QueryParam param);
	   /**
	     * 删除用户权限
	     *
	     * @param param
	     * @return
	     */
	  void deleteUserPermissionInfo(RelateInfoDeleteParam param);
}
