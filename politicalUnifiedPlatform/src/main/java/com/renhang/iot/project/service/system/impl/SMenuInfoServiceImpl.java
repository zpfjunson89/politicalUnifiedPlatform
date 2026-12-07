package com.renhang.iot.project.service.system.impl;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SMenuInfo;
import com.renhang.iot.project.mapper.system.SMenuInfoMapper;
import com.renhang.iot.project.service.system.SMenuInfoService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 系统菜单表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Service
public class SMenuInfoServiceImpl extends ServiceImpl<SMenuInfoMapper, SMenuInfo> implements SMenuInfoService {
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
    public  List<SMenuInfo> getMenuInfoList(QueryParam param){
        return baseMapper.getMenuInfoList(param);
    }
    
    /**
	    *查询用户菜单列表
	    * @param param
	    * @return
	    */
    @Override
    @Transactional(readOnly = true)
    public List<SMenuInfo> getUserMenuOrButtonInfoList(QueryParam param){
        return baseMapper.getUserMenuOrButtonInfoList(param);
    }
    
    
    /**
	 * 查询用户菜单或者按钮列表
	 * @param param
     * @return 
	 * @return
	 */
    @Override
    @Transactional(readOnly = true)
    public List<SMenuInfo> getUserMenuOrButtonInfoList(Set<Integer> list,String type,String icon){
    	 LambdaQueryWrapper<SMenuInfo> wrapper = new LambdaQueryWrapper<SMenuInfo>();
         wrapper.in(SMenuInfo::getId, list);
         if(StringUtils.isNoneBlank(type)) {
        	 wrapper.eq(SMenuInfo::getType,type); 
         }
         if("mobile".equals(icon)) {
        	 wrapper.eq(SMenuInfo::getIcon,"mobile"); 
         }else {
        	 wrapper.ne(SMenuInfo::getIcon,"mobile"); 
         }
         List<SMenuInfo>mList= baseMapper.selectList(wrapper);
         if(mList==null) {
        	 mList=new ArrayList<SMenuInfo>();
         }
         return mList;
    }
    
  
}
