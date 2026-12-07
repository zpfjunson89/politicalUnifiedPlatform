package com.renhang.iot.project.service.system.impl;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SRoleInfo;
import com.renhang.iot.project.mapper.system.SRoleInfoMapper;
import com.renhang.iot.project.service.system.SRoleInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 系统角色表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Service
public class SRoleInfoServiceImpl extends ServiceImpl<SRoleInfoMapper, SRoleInfo> implements SRoleInfoService {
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
    public  List<SRoleInfo> getRoleInfoList(QueryParam param){
        return baseMapper.getRoleInfoList(param);
    }
    
    /**
	  * 根据角色code获取角色信息
	  * @param param
	  * @return
	  */
    @Override
    @Transactional(readOnly = true)
    public SRoleInfo getRoleInfoByCode(String code){
        return baseMapper.getRoleInfoByCode(code);
    }
    
    
    
    
}
