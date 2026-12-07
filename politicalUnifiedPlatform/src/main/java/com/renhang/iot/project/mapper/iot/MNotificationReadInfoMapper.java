package com.renhang.iot.project.mapper.iot;

import com.renhang.iot.project.entity.iot.MNotificationReadInfo;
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
public interface MNotificationReadInfoMapper extends BaseMapper<MNotificationReadInfo> {
	/* 
	 * 批量生成阅读记录 
	 * */
	int batchReadInfoInsert(List<MNotificationReadInfo> list);
	/* 
	 * 查看通知的所有的数量
	 * */
	int countByNotificationId( Long notificationId);
	/* 
	 * 查看通知的已读数
	 * */
    int countReadByNotificationId( Long notificationId);
}
