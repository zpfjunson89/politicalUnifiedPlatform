package com.renhang.iot.project.mapper.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SRoleInfo;
import com.renhang.iot.project.entity.system.SUserRoleInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 用户角色关联表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Mapper
public interface SUserRoleInfoMapper extends BaseMapper<SUserRoleInfo> {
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
	   List<SRoleInfo> getUserRoleInfoList(QueryParam param);
	   /**
	     * 删除用户角色
	     *
	     * @param param
	     * @return
	     */
	  void deleteUserRoleInfo(RelateInfoDeleteParam param);
	  
}
