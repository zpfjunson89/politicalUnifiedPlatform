package com.renhang.iot.project.mapper.iot;

import com.renhang.iot.project.entity.iot.MNotificationInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 通知信息表 Mapper 接口
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-09-20
 */
@Mapper
public interface MNotificationInfoMapper extends BaseMapper<MNotificationInfo> {
	/** 所有通知列表 */
    List<MNotificationInfo> getNotificationList(QueryParam param);
    /** 所有通知总数 */
    long getNotificationCount(QueryParam param);
	/**
     * 查询用户可见的通知列表（分页）
     */
    List<MNotificationInfo> getUserNotificationList(QueryParam param);

    /**
     * 查询用户可见的通知总数
     */
    long getUserNotificationCount(QueryParam param);

    /**
     * 查询用户未读通知数量
     */
    int getUnreadCountByUserId(String userId);
}
