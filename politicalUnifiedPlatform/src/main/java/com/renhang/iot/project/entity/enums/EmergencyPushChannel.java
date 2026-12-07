package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 推送渠道枚举
 */
public enum EmergencyPushChannel {
    
    CHANNEL_SMS("SMS", "短信"),
    CHANNEL_WECHAT("WECHAT", "微信小程序"),
    CHANNEL_SYSTEM("SYSTEM", "系统内消息");

    private String key;
    private String val;

    private EmergencyPushChannel(String key, String val) {
        this.key = key;
        this.val = val;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getVal() {
        return val;
    }

    public void setVal(String val) {
        this.val = val;
    }

    public static String getValByKey(String key) {
        for (EmergencyPushChannel enums : EmergencyPushChannel.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (EmergencyPushChannel enums : EmergencyPushChannel.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
}