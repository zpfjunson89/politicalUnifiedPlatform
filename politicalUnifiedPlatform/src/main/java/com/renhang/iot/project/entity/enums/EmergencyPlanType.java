package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 预案类型枚举
 */
public enum EmergencyPlanType {
    
    TYPE_FLOOD("FLOOD", "防汛"),
    TYPE_WATER_LOG("WATER_LOG", "积水"),
    TYPE_POLLUTION("POLLUTION", "污染"),
    TYPE_DEVICE_FAIL("DEVICE_FAIL", "设备故障"),
    TYPE_ALGAE_BLOOM("ALGAE_BLOOM", "藻类爆发");

    private String key;
    private String val;

    private EmergencyPlanType(String key, String val) {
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
        for (EmergencyPlanType enums : EmergencyPlanType.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (EmergencyPlanType enums : EmergencyPlanType.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
}