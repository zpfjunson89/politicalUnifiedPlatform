package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MWorkOrderProcessRecord;
import com.renhang.iot.project.entity.param.QueryParam;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 工单处理记录表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-05-28
 */
public interface MWorkOrderProcessRecordService extends IService<MWorkOrderProcessRecord> {
	/**
     * 查询总记录数
     * @param param
     * @return
     */
    long count(QueryParam param);

    /**
     * 查询列表
     * @param param
     * @return
     */
    List<MWorkOrderProcessRecord> getWorkOrderProcessRecordList(QueryParam param);
}
