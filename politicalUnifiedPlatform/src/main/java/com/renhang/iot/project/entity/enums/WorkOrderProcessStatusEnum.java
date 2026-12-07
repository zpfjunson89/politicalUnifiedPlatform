package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 处理步骤枚举
 */
public enum WorkOrderProcessStatusEnum {
    STATUS_SUCCESS("SUCCESS", "成功"),
    STATUS_FAIL("FAIL", "失败"),
    STATUS_PENDING("PENDING", "处理中");

    private String key;
    private String val;

    private WorkOrderProcessStatusEnum(String key, String val) {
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
        for (WorkOrderProcessStatusEnum enums : WorkOrderProcessStatusEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (WorkOrderProcessStatusEnum enums : WorkOrderProcessStatusEnum.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
}