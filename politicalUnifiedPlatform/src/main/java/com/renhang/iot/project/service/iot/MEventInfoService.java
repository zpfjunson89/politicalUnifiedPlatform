package com.renhang.iot.project.service.iot;

import com.renhang.iot.project.entity.iot.MEventAlertRuleInfo;
import com.renhang.iot.project.entity.iot.MEventInfo;
import com.renhang.iot.project.entity.param.QueryParam;

import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 事件表（业务抽象层） 服务类
 * </p>
 *
 * @author zhangpenghui
 * @since 2026-06-02
 */
public interface MEventInfoService extends IService<MEventInfo> {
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
    List<MEventInfo> getEventInfoList(QueryParam param);
    
    /**
     * 根据数据创建或更新事件
     */
    MEventInfo processData(JSONObject jsonObj, MEventAlertRuleInfo rule);
    
    /**
     * 更新事件（持续告警）
     */
    void updateEvent(MEventInfo event, JSONObject jsonObj, MEventAlertRuleInfo rule);
    
    /**
     * 关闭事件
     */
    void closeEvent(HttpServletRequest request,String eventId, String handleResult, String handleRemark);
    
    /**
     * 标记误报
     */
    void markFalseEvent(HttpServletRequest request,String eventId, String remark);
    
    /**
     * 检查并升级事件等级
     */
    void checkAndUpgradeEvent(MEventInfo event, MEventAlertRuleInfo rule);
    
    /**
     * 获取设备未关闭的事件
     */
    MEventInfo getUnclosedEvent(String deviceId, String eventType, Integer duplicateWindowMinutes);
    
    /**
     * 根据事件手动生成工单
     */
    String handGenWorkOrderInfo(MEventInfo event);
    
    
}
