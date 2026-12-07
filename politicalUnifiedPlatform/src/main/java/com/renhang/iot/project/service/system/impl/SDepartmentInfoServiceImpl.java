package com.renhang.iot.project.service.system.impl;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SDepartmentInfo;
import com.renhang.iot.project.mapper.system.SDepartmentInfoMapper;
import com.renhang.iot.project.service.system.SDepartmentInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 部门组织架构表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2025-12-05
 */
@Service
public class SDepartmentInfoServiceImpl extends ServiceImpl<SDepartmentInfoMapper, SDepartmentInfo> implements SDepartmentInfoService {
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
    public  List<SDepartmentInfo> getDepartmentInfoList(QueryParam param){
        return baseMapper.getDepartmentInfoList(param);
    }
}
