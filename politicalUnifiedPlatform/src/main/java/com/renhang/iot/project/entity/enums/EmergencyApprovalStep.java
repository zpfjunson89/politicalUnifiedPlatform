package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 审批状态枚举
 */
public enum EmergencyApprovalStep {
    
    STEP_SUBMIT("SUBMIT", "工单提交"),
    STEP_DEPTAPPROVAL("DEPARTMENT_APPROVAL", "部门审核"),
    STEP_LEADERAPPROVAL("LEADER_APPROVAL", "领导审批");

    private String key;
    private String val;

    private EmergencyApprovalStep(String key, String val) {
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
        for (EmergencyApprovalStep enums : EmergencyApprovalStep.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (EmergencyApprovalStep enums : EmergencyApprovalStep.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
}