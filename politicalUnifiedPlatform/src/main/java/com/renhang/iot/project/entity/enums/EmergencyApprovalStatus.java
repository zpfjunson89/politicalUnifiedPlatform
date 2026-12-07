package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 审批状态枚举
 */
public enum EmergencyApprovalStatus {
    
    STATUS_PENDING("00", "待审批"),
    STATUS_APPROVED("01", "通过"),
    STATUS_REJECTED("02", "驳回");

    private String key;
    private String val;

    private EmergencyApprovalStatus(String key, String val) {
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
        for (EmergencyApprovalStatus enums : EmergencyApprovalStatus.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (EmergencyApprovalStatus enums : EmergencyApprovalStatus.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
}