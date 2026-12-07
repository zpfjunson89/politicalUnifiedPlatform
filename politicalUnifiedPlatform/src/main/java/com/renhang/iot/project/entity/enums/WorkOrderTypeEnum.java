package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 工单类型枚举
 */
public enum WorkOrderTypeEnum {
    
    TYPE_EMERGENCY("EMERGENCY", "应急工单"),
    TYPE_ROUTINE("ROUTINE", "日常工单"),
    TYPE_REPAIR("REPAIR", "维修工单"),
    TYPE_INSPECTION("INSPECTION", "巡检工单");

    private String key;
    private String val;

    private WorkOrderTypeEnum(String key, String val) {
        this.key = key;
        this.val = val;
    }

    public String getKey() {
        return key;
    }

    public String getVal() {
        return val;
    }

    public static String getValByKey(String key) {
        for (WorkOrderTypeEnum enums : WorkOrderTypeEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (WorkOrderTypeEnum enums : WorkOrderTypeEnum.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
}