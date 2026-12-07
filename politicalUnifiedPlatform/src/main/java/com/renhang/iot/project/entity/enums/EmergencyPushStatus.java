package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 推送状态枚举
 */
public enum EmergencyPushStatus {
    
    STATUS_PENDING("00", "待推送"),
    STATUS_SUCCESS("01", "成功"),
    STATUS_FAILED("02", "失败");

    private String key;
    private String val;

    private EmergencyPushStatus(String key, String val) {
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
        for (EmergencyPushStatus enums : EmergencyPushStatus.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (EmergencyPushStatus enums : EmergencyPushStatus.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
}