package com.renhang.iot.project.service.system.impl;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SPermissionInfo;
import com.renhang.iot.project.entity.system.SUserPermissionInfo;
import com.renhang.iot.project.mapper.system.SUserPermissionInfoMapper;
import com.renhang.iot.project.service.system.SUserPermissionInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 用户关联权限 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-04-23
 */
@Service
public class SUserPermissionInfoServiceImpl extends ServiceImpl<SUserPermissionInfoMapper, SUserPermissionInfo> implements SUserPermissionInfoService {
	/**
	    * 查询总记录数
	    * @param param
	    * @return
	    */
	@Override
    @Transactional(readOnly = true)
    public long count(QueryParam param){
        return baseMapper.count(param);
    }

	   /**
	    * 查询列表
	    * @param param
	    * @return
	    */
	@Override
    @Transactional(readOnly = true)
    public List<SPermissionInfo> getUserPermissionInfoList(QueryParam param){
        return baseMapper.getUserPermissionInfoList(param);
    }
	/**
     * 删除用户权限
     *
     * @param param
     * @return
     */
	@Override
    public void deleteUserPermissionInfo(RelateInfoDeleteParam param){
         baseMapper.deleteUserPermissionInfo(param);
    }
}
