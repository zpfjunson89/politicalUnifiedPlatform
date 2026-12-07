package com.renhang.iot.project.service.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SMenuInfo;

import java.util.List;
import java.util.Set;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 系统菜单表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
public interface SMenuInfoService extends IService<SMenuInfo> {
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
	   List<SMenuInfo> getMenuInfoList(QueryParam param);
	   
	   /**
	    *查询用户菜单列表
	    * @param param
	    * @return
	    */
	   List<SMenuInfo> getUserMenuOrButtonInfoList(QueryParam param);
	   
	   /**
	    *查询用户菜单列表
	    * @param param
	    * @return
	    */
	   List<SMenuInfo> getUserMenuOrButtonInfoList(Set<Integer> list,String type,String icon);
}
