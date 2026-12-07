package com.renhang.iot.project.service.system.impl;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.mapper.system.SUserInfoMapper;
import com.renhang.iot.project.service.system.SUserInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 系统用户表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Service
public class SUserInfoServiceImpl extends ServiceImpl<SUserInfoMapper, SUserInfo> implements SUserInfoService {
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
    public List<SUserInfo> getUserInfoList(QueryParam param){
        return baseMapper.getUserInfoList(param);
    }
    
    
    /**
	  * 查询用户列表
	  * @param param
	  * @return
	  */
    @Override
    @Transactional(readOnly = true)
    public List<SUserInfo> getUserInfoListByCode(String code){
    	return baseMapper.getUserInfoListByCode(code);
    }
    
    
    
}
