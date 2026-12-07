package com.renhang.iot.project.mapper.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SRoleInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 系统角色表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Mapper
public interface SRoleInfoMapper extends BaseMapper<SRoleInfo> {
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
