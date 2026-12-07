package com.renhang.iot.project.mapper.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SUserExcludeInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 用户排除菜单权限和操作权限表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-04-23
 */
@Mapper
public interface SUserExcludeInfoMapper extends BaseMapper<SUserExcludeInfo> {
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
	   List<SUserExcludeInfo> getUserExcludeInfoList(QueryParam param);
	   /**
	     * 删除用户排除
	     *
	     * @param param
	     * @return
	     */
	  void deleteUserExcludeInfo(RelateInfoDeleteParam param);
}
