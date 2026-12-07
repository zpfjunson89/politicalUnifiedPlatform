package com.renhang.iot.project.mapper.system;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SPermissionInfo;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 系统权限表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-09
 */
@Mapper
public interface SPermissionInfoMapper extends BaseMapper<SPermissionInfo> {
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
}
