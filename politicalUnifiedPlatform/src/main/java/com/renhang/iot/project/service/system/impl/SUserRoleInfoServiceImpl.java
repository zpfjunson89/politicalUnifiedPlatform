package com.renhang.iot.project.service.system.impl;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SRoleInfo;
import com.renhang.iot.project.entity.system.SUserRoleInfo;
import com.renhang.iot.project.mapper.system.SUserRoleInfoMapper;
import com.renhang.iot.project.service.system.SUserRoleInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 用户角色关联表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Service
public class SUserRoleInfoServiceImpl extends ServiceImpl<SUserRoleInfoMapper, SUserRoleInfo> implements SUserRoleInfoService {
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
    public List<SRoleInfo> getUserRoleInfoList(QueryParam param){
        return baseMapper.getUserRoleInfoList(param);
    }
    /**
     * 删除用户角色
     *
     * @param param
     * @return
     */
    @Override
    public void deleteUserRoleInfo(RelateInfoDeleteParam param) {
    	baseMapper.deleteUserRoleInfo(param);
    }
}
