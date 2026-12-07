package com.renhang.iot.project.service.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SPermissionInfo;
import com.renhang.iot.project.entity.system.SRolePermissionInfo;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 角色权限关联表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
public interface SRolePermissionInfoService extends IService<SRolePermissionInfo> {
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
	   List<SPermissionInfo> getRolePermissionInfoList(QueryParam param);
	   /**
	     * 删除角色权限
	     *
	     * @param param
	     * @return
	     */
	  void deleteRolePermissionInfo(RelateInfoDeleteParam param);
}
