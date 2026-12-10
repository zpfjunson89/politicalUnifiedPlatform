package com.renhang.iot.project.mapper.system;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SPersonInfo;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 人员档案表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-12-09
 */
@Mapper
public interface SPersonInfoMapper extends BaseMapper<SPersonInfo> {

    /**
     * 查询总记录数
     *
     * @param param
     * @return
     */
    long count(QueryParam param);

    /**
     * 查询人员列表（联查组织名称、关联账号数）
     *
     * @param param
     * @return
     */
    List<SPersonInfo> getPersonInfoList(QueryParam param);
}
