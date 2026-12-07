package com.renhang.iot.project.engine;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.mapper.system.SUserInfoMapper;

/**
 * 通知服务
 * 支持短信、微信、系统消息等多种通知方式
 */
@Component
public class NotificationMachine {

    private final Logger logger = LoggerFactory.getLogger(getClass());

    @Autowired
    private SUserInfoMapper userInfoMapper;

    /**
     * 发送通知（自动选择渠道）
     * 
     * @param targetUser 目标用户（用户名/手机号/openId）
     * @param title      通知标题
     * @param content    通知内容
     */
    public void sendNotification(String targetUserId, String title, String content) {
        if (targetUserId == null || targetUserId.isEmpty()) {
            logger.warn("通知目标用户为空，跳过发送");
            return;
        }
        // 1. 查询用户信息
        SUserInfo user=userInfoMapper.selectById(targetUserId);
        if (user == null) {
        	logger.warn("通知目标用户为空，跳过发送");
        	sendSystemMessage(targetUserId, title, content);
            return;
        }
        // 2. 根据用户配置选择通知渠道
        String preferredChannel = user.getNotifyWay();
        if(StringUtils.isNoneBlank(preferredChannel)) {
        	if(preferredChannel.contains("SMS")) {
            	if (user.getMobile() != null) {
                	sendSms(user.getMobile(), content);
                }
            }
            if(preferredChannel.contains("WECHAT")) {
            	if (user.getOpenId() != null) {
                    sendWeChat(user.getOpenId(), title, content);
                }
            }
            if(preferredChannel.contains("SYSTEM")) {
            	sendSystemMessage(targetUserId, title, content);
            }
        }
        logger.info("通知已发送：{} -> {}", targetUserId, title);
    }
    
    /**
     * 批量发送通知
     */
    public void sendBatchNotification(List<String> targetUsers, String title, String content) {
        for (String targetUser : targetUsers) {
            sendNotification(targetUser, title, content);
        }
    }
    
    /**
     * 发送短信
     */
    private void sendSms(String phone, String content) {
        if (phone == null || phone.isEmpty()) {
            return;
        }
        //smsService.send(phone, content);
        logger.info("短信已发送：{}", phone);
    }
    
    /**
     * 发送微信模板消息
     */
    private void sendWeChat(String openId, String title, String content) {
        if (openId == null || openId.isEmpty()) {
            return;
        }
        //weChatService.sendTemplate(openId, title, content);
        logger.info("微信消息已发送：{}", openId);
    }
    
    /**
     * 发送系统消息
     */
    private void sendSystemMessage(String userId, String title, String content) {
        //systemMessageService.send(userId, title, content);
        logger.info("系统消息已发送：{}", userId);
    }
}