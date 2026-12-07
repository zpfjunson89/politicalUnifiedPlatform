package com.renhang.iot.project.mapper.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.entity.system.SUserMenuInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 用户关联菜单 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-04-23
 */
@Mapper
public interface SUserMenuInfoMapper extends BaseMapper<SUserMenuInfo> {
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
	   List<SMenuInfo> getUserMenuInfoInfoList(QueryParam param);
	   /**
	     * 删除用户菜单
	     *
	     * @param param
	     * @return
	     */
	   void deleteUserMenuInfo(RelateInfoDeleteParam param);
}
