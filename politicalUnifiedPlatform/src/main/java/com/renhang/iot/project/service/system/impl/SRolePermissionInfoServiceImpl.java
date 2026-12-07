package com.renhang.iot.project.service.system.impl;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SPermissionInfo;
import com.renhang.iot.project.entity.system.SRolePermissionInfo;
import com.renhang.iot.project.mapper.system.SRolePermissionInfoMapper;
import com.renhang.iot.project.service.system.SRolePermissionInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 角色权限关联表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Service
public class SRolePermissionInfoServiceImpl extends ServiceImpl<SRolePermissionInfoMapper, SRolePermissionInfo> implements SRolePermissionInfoService {
	 /**
     * 查询总记录数
     *
     * @param param
     * @return
     */
    @Override
    @Transactional(readOnly = true)
    public long count(QueryParam param) {
        return baseMapper.count(param);
    }

	   /**
	    * 查询列表
	    * @param param
	    * @return
	    */
    @Override
    @Transactional(readOnly = true)
    public  List<SPermissionInfo> getRolePermissionInfoList(QueryParam param){
        return baseMapper.getRolePermissionInfoList(param);
    }
    /**
     * 删除角色权限
     *
     * @param param
     * @return
     */
    @Override
    public  void deleteRolePermissionInfo(RelateInfoDeleteParam param){
         baseMapper.deleteRolePermissionInfo(param);
    }
}
