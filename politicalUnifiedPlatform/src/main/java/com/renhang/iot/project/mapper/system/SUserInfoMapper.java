package com.renhang.iot.project.mapper.system;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 系统用户表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Mapper
public interface SUserInfoMapper extends BaseMapper<SUserInfo> {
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
	   List<SUserInfo> getUserInfoList(QueryParam param);
	   /**
	    * 查询用户列表
	    * @param param
	    * @return
	    */
	   List<SUserInfo> getUserInfoListByCode(String code);
}
