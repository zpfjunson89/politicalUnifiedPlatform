package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 工单优先级枚举
 */
public enum LevelPriorityEnum {
    
    PRIORITY_HIGHEST("1", "最高"),
    PRIORITY_HIGH("2", "高"),
    PRIORITY_MEDIUM("3", "中"),
    PRIORITY_LOW("4", "低"),
    PRIORITY_LOWEST("5", "最低");

    private String key;
    private String val;

    private LevelPriorityEnum(String key, String val) {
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
        for (LevelPriorityEnum enums : LevelPriorityEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (LevelPriorityEnum enums : LevelPriorityEnum.values()) {
            KeyValueVo vo = new KeyValueVo(String.valueOf(enums.key), enums.val);
            list.add(vo);
        }
        return list;
    }
}