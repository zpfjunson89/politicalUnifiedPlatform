package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;
import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 事件来源枚举
 */
public enum EventSourceEnum {
    
    SENSOR("SENSOR", "传感器"),
    ALGORITHM("ALGORITHM", "算法检测"),
    DEVICE_STATUS("DEVICE_STATUS", "设备状态"),
    HOTLINE("HOTLINE", "热线投诉"),
    GRID("GRID", "网格巡查"),
    MANUAL("MANUAL", "人工创建");

    private String key;
    private String val;

    private EventSourceEnum(String key, String val) {
        this.key = key;
        this.val = val;
    }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
    public String getVal() { return val; }
    public void setVal(String val) { this.val = val; }

    public static String getValByKey(String key) {
        for (EventSourceEnum enums : EventSourceEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<>();
        for (EventSourceEnum enums : EventSourceEnum.values()) {
            list.add(new KeyValueVo(enums.key, enums.val));
        }
        return list;
    }
}