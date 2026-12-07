package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 处理步骤枚举
 */
public enum WorkOrderProcessStepEnum {
    
    STEP_ASSIGN("ASSIGN", "派单"),
    STEP_ACCEPT("ACCEPT", "接单"),
    STEP_HANDLE("HANDLE", "处置"),
    STEP_CHECK("CHECK", "核查"),
    STEP_CLOSE("CLOSE", "结案"),
    STEP_REJECT("REJECT", "驳回"),
    STEP_CANCEL("CANCEL", "撤销");

    private String key;
    private String val;

    private WorkOrderProcessStepEnum(String key, String val) {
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
        for (WorkOrderProcessStepEnum enums : WorkOrderProcessStepEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (WorkOrderProcessStepEnum enums : WorkOrderProcessStepEnum.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
}