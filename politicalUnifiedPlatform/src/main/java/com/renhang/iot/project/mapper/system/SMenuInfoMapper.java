package com.renhang.iot.project.mapper.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 系统菜单表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Mapper
public interface SMenuInfoMapper extends BaseMapper<SMenuInfo> {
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
}
