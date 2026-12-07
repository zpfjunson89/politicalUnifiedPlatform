package com.renhang.iot.project.service.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SRoleInfo;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 系统角色表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
public interface SRoleInfoService extends IService<SRoleInfo> {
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
	   List<SRoleInfo> getRoleInfoList(QueryParam param);
	   /**
	    * 根据角色code获取角色信息
	    * @param param
	    * @return
	    */
	   SRoleInfo getRoleInfoByCode(String code);
}
