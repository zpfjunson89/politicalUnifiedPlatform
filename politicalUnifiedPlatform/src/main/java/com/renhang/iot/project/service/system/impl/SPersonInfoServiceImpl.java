package com.renhang.iot.project.service.system.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SPersonInfo;
import com.renhang.iot.project.mapper.system.SPersonInfoMapper;
import com.renhang.iot.project.service.system.SPersonInfoService;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 人员档案表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-12-09
 */
@Service
public class SPersonInfoServiceImpl extends ServiceImpl<SPersonInfoMapper, SPersonInfo> implements SPersonInfoService {

    @Override
    @Transactional(readOnly = true)
    public long count(QueryParam param) {
        return baseMapper.count(param);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SPersonInfo> getPersonInfoList(QueryParam param) {
        return baseMapper.getPersonInfoList(param);
    }
}
