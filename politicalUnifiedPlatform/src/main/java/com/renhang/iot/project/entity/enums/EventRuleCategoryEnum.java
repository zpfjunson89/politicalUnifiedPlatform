package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;
import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 规则类别枚举
 */
public enum EventRuleCategoryEnum {
    
    THRESHOLD("THRESHOLD", "阈值规则"),
    RATE("RATE", "速率规则"),
    STATUS("STATUS", "状态规则"),
    PATTERN("PATTERN", "模式识别规则"),
    MANUAL("MANUAL", "手动规则");

    private String key;
    private String val;

    private EventRuleCategoryEnum(String key, String val) {
        this.key = key;
        this.val = val;
    }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
    public String getVal() { return val; }
    public void setVal(String val) { this.val = val; }

    public static String getValByKey(String key) {
        for (EventRuleCategoryEnum enums : EventRuleCategoryEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<>();
        for (EventRuleCategoryEnum enums : EventRuleCategoryEnum.values()) {
            list.add(new KeyValueVo(enums.key, enums.val));
        }
        return list;
    }
}