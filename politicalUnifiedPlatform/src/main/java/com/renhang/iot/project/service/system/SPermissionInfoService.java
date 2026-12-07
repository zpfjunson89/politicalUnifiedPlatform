package com.renhang.iot.project.service.system;

import java.util.List;
import java.util.Set;
import com.baomidou.mybatisplus.extension.service.IService;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SPermissionInfo;

/**
 * <p>
 * 系统权限表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-09
 */
public interface SPermissionInfoService extends IService<SPermissionInfo> {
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
	List<SPermissionInfo> getPermissionInfoList(QueryParam param);


	 /**
	   *查询用户权限列表
	   * @param param
	   * @return
	   */
	 List<SPermissionInfo> getUserPermissionInfoList(QueryParam param);
	 
	 
	 
    /**
	 * 查询用户操作列表
	 * @param param
     * @return 
	 * @return
	 */
     List<SPermissionInfo> getUserPermissionInfoList(Set<Integer> list);
	 
}
