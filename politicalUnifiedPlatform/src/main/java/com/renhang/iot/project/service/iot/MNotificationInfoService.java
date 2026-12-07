package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MNotificationInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.vo.NotificationSendVo;
import com.renhang.iot.project.entity.vo.TokenUserVo;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 通知信息表 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-09-20
 */
public interface MNotificationInfoService extends IService<MNotificationInfo> {
	 /** 发送通知 */
    Map<String, Object> sendNotification(NotificationSendVo vo, TokenUserVo tokenUser);
    /** 所有通知列表 */
    List<MNotificationInfo> getNotificationList(QueryParam param);
    /** 所有通知总数 */
    long getNotificationCount(QueryParam param);
    
    /** 用户通知列表 */
    List<MNotificationInfo> getUserNotificationList(QueryParam param);

    /** 用户通知总数 */
    long getUserNotificationCount(QueryParam param);
    
    /** 通知详情（含附件、接收范围） */
    MNotificationInfo getNotificationDetail(Long id, String userId);

    /** 标记已读 */
    boolean markAsRead(Long notificationId, String userId);

    /** 查询用户未读数量 */
    int getUnreadCountByUserId(String userId);

    /** 撤回通知 */
    boolean recallNotification(Long notificationId, String userId);

    /** 阅读统计 */
    Map<String, Object> getReadStatistics(Long notificationId);
}
