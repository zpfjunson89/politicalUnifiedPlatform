package com.renhang.iot.project.service.system;

import com.baomidou.mybatisplus.extension.service.IService;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SPersonInfo;

import java.util.List;

/**
 * <p>
 * 人员档案表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-12-09
 */
public interface SPersonInfoService extends IService<SPersonInfo> {

    /**
     * 查询总记录数
     *
     * @param param
     * @return
     */
    long count(QueryParam param);

    /**
     * 查询人员列表
     *
     * @param param
     * @return
     */
    List<SPersonInfo> getPersonInfoList(QueryParam param);
}
