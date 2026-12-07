package com.renhang.iot.project.service.iot.impl;

import com.renhang.iot.project.entity.enums.UserStatus;
import com.renhang.iot.project.entity.iot.MNotificationAttachmentInfo;
import com.renhang.iot.project.entity.iot.MNotificationInfo;
import com.renhang.iot.project.entity.iot.MNotificationReadInfo;
import com.renhang.iot.project.entity.iot.MNotificationReceiverInfo;
import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.system.SUserInfo;
import com.renhang.iot.project.entity.vo.NotificationSendVo;
import com.renhang.iot.project.entity.vo.TokenUserVo;
import com.renhang.iot.project.mapper.iot.MNotificationAttachmentInfoMapper;
import com.renhang.iot.project.mapper.iot.MNotificationInfoMapper;
import com.renhang.iot.project.mapper.iot.MNotificationReadInfoMapper;
import com.renhang.iot.project.mapper.iot.MNotificationReceiverInfoMapper;
import com.renhang.iot.project.mapper.system.SUserInfoMapper;
import com.renhang.iot.project.service.iot.MNotificationInfoService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 通知信息表 服务实现类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-09-20
 */
@Service
public class MNotificationInfoServiceImpl extends ServiceImpl<MNotificationInfoMapper, MNotificationInfo> implements MNotificationInfoService {

    @Autowired
    private SUserInfoMapper userInfoMapper;
    @Autowired
    private MNotificationReadInfoMapper notificationReadInfoMapper;
    @Autowired
    private MNotificationAttachmentInfoMapper notificationAttachmentInfoMapper;
    @Autowired
    private MNotificationReceiverInfoMapper notificationReceiverInfoMapper;
    /** 
     * 所有通知列表 
     * */
    @Override
    public List<MNotificationInfo> getNotificationList(QueryParam param) {
        return baseMapper.getNotificationList(param);
    }

    @Override
    public long getNotificationCount(QueryParam param) {
        return baseMapper.getNotificationCount(param);
    }
    // ==================== 发送通知 ====================

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> sendNotification(NotificationSendVo vo,
    		TokenUserVo tokenUser) {
        // 1. 保存通知主表
    	Date td=new Date();
        MNotificationInfo notification = new MNotificationInfo(vo.getTitle(), 
        		vo.getContent(), vo.getNotifyType() ,vo.getPriority(), tokenUser.getId(),
        		tokenUser.getUserName(), td, vo.getExpireTime(), vo.getStatus(), "0", td,
        		td);
        this.save(notification);

        Long notifyId = notification.getId();

        // 2. 保存附件
        if (vo.getAttachments() != null && !vo.getAttachments().isEmpty()) {
            for (NotificationSendVo.AttachmentItem item : vo.getAttachments()) {
                MNotificationAttachmentInfo att = new MNotificationAttachmentInfo(
                		notifyId, item.getFileName(), item.getFilePath(), item.getFileSize(),
                		item.getFileType(), new Date());
                notificationAttachmentInfoMapper.insert(att);
            }
        }

        // 3. 处理接收对象，计算目标用户集合
        Set<String> targetUserIds = processReceivers(notifyId, vo.getReceivers());

        // 4. 批量生成阅读记录
        if (!targetUserIds.isEmpty()) {
            List<MNotificationReadInfo> readList = new ArrayList<>();
            for (String userId : targetUserIds) {
                MNotificationReadInfo read = new MNotificationReadInfo(
                		notifyId,  userId, "", "", "",
            			0, null, td, td);
                readList.add(read);
            }
            // 分批插入，避免SQL过长
            int batchSize = 500;
            for (int i = 0; i < readList.size(); i += batchSize) {
                int end = Math.min(i + batchSize, readList.size());
                notificationReadInfoMapper.batchReadInfoInsert(readList.subList(i, end));
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("notificationId", notifyId);
        result.put("receiverCount", targetUserIds.size());
        return result;
    }

    /**
     * 处理接收对象，返回去重后的用户ID集合
     */
    private Set<String> processReceivers(Long notifyId, NotificationSendVo.ReceiverScope scope) {
        Set<String> targetUserIds = new HashSet<>();
        if (scope == null) {
            return targetUserIds;
        }

        // 1. 发送给全部
        if (Boolean.TRUE.equals(scope.getSendToAll())) {
            saveReceiverRecord(notifyId, 1, "0", "全部用户", null, 1);
            QueryParam pp=new QueryParam();
            pp.getCondition().put("status", UserStatus.status_1.getKey());//激活状态
            pp.getCondition().put("isDeleted", "0");//1代表删除、0代表未删除
            List<SUserInfo> allUserList = userInfoMapper.getUserInfoList(pp);
            List<String> idList = allUserList.stream()
                    .map(u -> String.valueOf(u.getId()))
                    .collect(Collectors.toList());
            targetUserIds.addAll(idList);
            return targetUserIds;
        }

        // 2. 多部门
        if (scope.getDepartmentList() != null) {
            for (NotificationSendVo.DeptItem dept : scope.getDepartmentList()) {
                Integer includeSub = dept.getIncludeSubDept() == null || dept.getIncludeSubDept() ? 1 : 0;
                saveReceiverRecord(notifyId, 2, dept.getId(), dept.getName(),
                        dept.getPath(), includeSub);
                QueryParam pp=new QueryParam();
                pp.getCondition().put("status", UserStatus.status_1.getKey());//激活状态
                pp.getCondition().put("deptId", dept.getId());
                pp.getCondition().put("isDeleted", "0");//1代表删除、0代表未删除
                List<SUserInfo> allUserList = userInfoMapper.getUserInfoList(pp);
                List<String> idList = allUserList.stream()
                        .map(u -> String.valueOf(u.getId()))
                        .collect(Collectors.toList());
                targetUserIds.addAll(idList);
            }
        }

        // 3. 多角色
        if (scope.getRoleList() != null) {
            for (NotificationSendVo.RoleItem role : scope.getRoleList()) {
                saveReceiverRecord(notifyId, 3, role.getCode(), role.getName(), null, 1);
                 List<SUserInfo> allUserList=userInfoMapper.getUserInfoListByCode(role.getCode());
                 List<String> idList = allUserList.stream()
                        .map(u -> String.valueOf(u.getId()))
                        .collect(Collectors.toList());
                targetUserIds.addAll(idList);
            }
        }

        // 4. 多人员
        if (scope.getUserList() != null) {
            for (NotificationSendVo.UserItem user : scope.getUserList()) {
                saveReceiverRecord(notifyId, 4, user.getId(), user.getName(), null, 1);
                targetUserIds.add(user.getId());
            }
        }

        return targetUserIds;
    }
    //保存接受人
    private void saveReceiverRecord(Long notifyId, Integer type, String receiverId,
                                    String receiverName, String path, Integer includeSub) {
        MNotificationReceiverInfo r = new MNotificationReceiverInfo(
        		 notifyId, type, receiverId,receiverName,
        		 path, includeSub, new Date());
        notificationReceiverInfoMapper.insert(r);
    }

    // ==================== 列表查询 ====================
    /** 
     * 用户通知列表 
     * */
    @Override
    public List<MNotificationInfo> getUserNotificationList(QueryParam param) {
        return baseMapper.getUserNotificationList(param);
    }

    @Override
    public long getUserNotificationCount(QueryParam param) {
        return baseMapper.getUserNotificationCount(param);
    }

    // ==================== 详情 ====================
    /** 
     * 通知详情（含附件、接收范围） 
     * */
    @Override
    public MNotificationInfo getNotificationDetail(Long id, String userId) {
        MNotificationInfo ent = this.getById(id);
        if (ent == null) {
            return null;
        }
        // 附件
        LambdaQueryWrapper<MNotificationAttachmentInfo> attQw = new LambdaQueryWrapper<>();
        attQw.eq(MNotificationAttachmentInfo::getNotificationId, id);
        ent.setAttachmentList(notificationAttachmentInfoMapper.selectList(attQw));

        // 接收范围
        LambdaQueryWrapper<MNotificationReceiverInfo> recQw = new LambdaQueryWrapper<>();
        recQw.eq(MNotificationReceiverInfo::getNotificationId, id);
        ent.setReceiverList(notificationReceiverInfoMapper.selectList(recQw));

        // 阅读状态
        LambdaQueryWrapper<MNotificationReadInfo> readQw = new LambdaQueryWrapper<>();
        readQw.eq(MNotificationReadInfo::getNotificationId, id)
             .eq(MNotificationReadInfo::getUserId, userId);
        MNotificationReadInfo readInfo = notificationReadInfoMapper.selectOne(readQw);
        ent.setIsRead(readInfo != null ? readInfo.getIsRead() : 0);

        return ent;
    }

    // ==================== 已读 ====================
    /** 
     * 标记已读 
     * */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean markAsRead(Long notificationId, String userId) {
        LambdaQueryWrapper<MNotificationReadInfo> qw = new LambdaQueryWrapper<>();
        qw.eq(MNotificationReadInfo::getNotificationId, notificationId)
          .eq(MNotificationReadInfo::getUserId, userId);
        MNotificationReadInfo read = notificationReadInfoMapper.selectOne(qw);
        if (read == null) {
            return false;
        }
        if (read.getIsRead() != null && read.getIsRead() == 1) {
            return true;
        }
        read.setIsRead(1);
        read.setReadTime(new Date());
        read.setUpdateTime(new Date());
        notificationReadInfoMapper.updateById(read);
        return true;
    }
    /** 
     * 查询用户未读数量 
     * */
    @Override
    public int getUnreadCountByUserId(String userId) {
        return baseMapper.getUnreadCountByUserId(userId);
    }

    // ==================== 撤回 ====================
    /** 
     * 撤回通知 
     * */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean recallNotification(Long notificationId, String userId) {
        MNotificationInfo ent = this.getById(notificationId);
        if (ent == null) {
            return false;
        }
        if (!userId.equals(ent.getSenderId())) {
            return false;
        }
        ent.setStatus(2);
        ent.setUpdateTime(new Date());
        return this.updateById(ent);
    }

 // ==================== 阅读统计 ====================

    @Override
    public Map<String, Object> getReadStatistics(Long notificationId) {
    	
        int total = notificationReadInfoMapper.countByNotificationId(notificationId);
        int readCount = notificationReadInfoMapper.countReadByNotificationId(notificationId);

        Map<String, Object> map = new HashMap<>();
        map.put("totalCount", total);
        map.put("readCount", readCount);
        map.put("unreadCount", total - readCount);
        map.put("readRate", total > 0 ? (readCount * 100 / total) : 0);


        return map;
    }

    
}
