package com.renhang.iot.project.service.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.entity.system.SRoleMenuInfo;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 角色菜单关联表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
public interface SRoleMenuInfoService extends IService<SRoleMenuInfo> {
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
	   List<SMenuInfo> getRoleMenuInfoList(QueryParam param);
	   /**
	     * 删除角色菜单
	     *
	     * @param param
	     * @return
	     */
	   void deleteRoleMenuInfo(RelateInfoDeleteParam param);
	 
}
