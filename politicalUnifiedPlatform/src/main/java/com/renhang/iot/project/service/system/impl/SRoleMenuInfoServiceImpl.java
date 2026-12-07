package com.renhang.iot.project.service.system.impl;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.entity.system.SRoleMenuInfo;
import com.renhang.iot.project.mapper.system.SRoleMenuInfoMapper;
import com.renhang.iot.project.service.system.SRoleMenuInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 角色菜单关联表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Service
public class SRoleMenuInfoServiceImpl extends ServiceImpl<SRoleMenuInfoMapper, SRoleMenuInfo> implements SRoleMenuInfoService {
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
    public  List<SMenuInfo> getRoleMenuInfoList(QueryParam param){
        return baseMapper.getRoleMenuInfoList(param);
    }
    /**
     * 删除角色菜单
     *
     * @param param
     * @return
     */
    @Override
    public void deleteRoleMenuInfo(RelateInfoDeleteParam param){
         baseMapper.deleteRoleMenuInfo(param);
    }
}
