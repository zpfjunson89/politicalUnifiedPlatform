package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;
import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 通知渠道枚举
 */
public enum NotifyChannelEnum {
    
    SMS("SMS", "短信"),
    WECHAT("WECHAT", "微信小程序"),
    SYSTEM("SYSTEM", "系统内消息");

    private String key;
    private String val;

    private NotifyChannelEnum(String key, String val) {
        this.key = key;
        this.val = val;
    }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
    public String getVal() { return val; }
    public void setVal(String val) { this.val = val; }

    public static String getValByKey(String key) {
        for (NotifyChannelEnum enums : NotifyChannelEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<>();
        for (NotifyChannelEnum enums : NotifyChannelEnum.values()) {
            list.add(new KeyValueVo(enums.key, enums.val));
        }
        return list;
    }
}