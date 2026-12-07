package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;
import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 事件类型枚举
 */
public enum EventTypeEnum {
    
    WATER_RISE("WATER_RISE", "水位暴涨"),
    RAIN_HEAVY("RAIN_HEAVY", "强降雨"),
    POLLUTION("POLLUTION", "水质污染"),
    WATER_LOG("WATER_LOG", "积水"),
    
    FLOATING_OBJECT("FLOATING_OBJECT", "漂浮物"),
    
    HOTLINE_COMPLAINT("HOTLINE_COMPLAINT", "热线投诉"),
    
    GRID_INSPECTION("GRID_INSPECTION", "网格巡查"),
    
    EQUIPMENT_INSPECTION("EQUIPMENT_INSPECTION", "设备巡检"),
	EQUIPMENT_OFFLINE("EQUIPMENT_OFFLINE", "设备离线")
	;
    private String key;
    private String val;

    private EventTypeEnum(String key, String val) {
        this.key = key;
        this.val = val;
    }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
    public String getVal() { return val; }
    public void setVal(String val) { this.val = val; }

    public static String getValByKey(String key) {
        for (EventTypeEnum enums : EventTypeEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<>();
        for (EventTypeEnum enums : EventTypeEnum.values()) {
            list.add(new KeyValueVo(enums.key, enums.val));
        }
        return list;
    }
}