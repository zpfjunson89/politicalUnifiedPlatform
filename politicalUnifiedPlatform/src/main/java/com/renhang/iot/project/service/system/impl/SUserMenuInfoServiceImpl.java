package com.renhang.iot.project.service.system.impl;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.param.RelateInfoDeleteParam;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.entity.system.SUserMenuInfo;
import com.renhang.iot.project.mapper.system.SUserMenuInfoMapper;
import com.renhang.iot.project.service.system.SUserMenuInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 用户关联菜单 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-04-23
 */
@Service
public class SUserMenuInfoServiceImpl extends ServiceImpl<SUserMenuInfoMapper, SUserMenuInfo> implements SUserMenuInfoService {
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
    public  List<SMenuInfo> getUserMenuInfoInfoList(QueryParam param){
        return baseMapper.getUserMenuInfoInfoList(param);
    }
	/**
     * 删除用户菜单
     *
     * @param param
     * @return
     */
	@Override
    public void deleteUserMenuInfo(RelateInfoDeleteParam param){
         baseMapper.deleteUserMenuInfo(param);
    }
}
