package com.renhang.iot.project.service.system.impl;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SPermissionInfo;
import com.renhang.iot.project.mapper.system.SPermissionInfoMapper;
import com.renhang.iot.project.service.system.SPermissionInfoService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 系统权限表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-09
 */
@Service
public class SPermissionInfoServiceImpl extends ServiceImpl<SPermissionInfoMapper, SPermissionInfo> implements SPermissionInfoService {

	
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
    public  List<SPermissionInfo> getPermissionInfoList(QueryParam param)  {
        return baseMapper.getPermissionInfoList(param);
    }
    
    /**
	 * 查询用户权限列表
	 * @param param
	 * @return
	 */
    @Override
    @Transactional(readOnly = true)
    public List<SPermissionInfo> getUserPermissionInfoList(QueryParam param) {
        return baseMapper.getUserPermissionInfoList(param);
    }
    
    /**
   	 * 查询用户操作列表
   	 * @param param
        * @return 
   	 * @return
   	 */
    @Override
    @Transactional(readOnly = true)
    public  List<SPermissionInfo> getUserPermissionInfoList(Set<Integer> list){
    	LambdaQueryWrapper<SPermissionInfo> wrapper = new LambdaQueryWrapper<SPermissionInfo>();
        wrapper.in(SPermissionInfo::getId, list);
        List<SPermissionInfo>mList= baseMapper.selectList(wrapper);
        if(mList==null) {
       	 mList=new ArrayList<SPermissionInfo>();
        }
        return mList;
    }


	  
}
