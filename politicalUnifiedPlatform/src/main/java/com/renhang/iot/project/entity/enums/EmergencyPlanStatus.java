package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 预案状态枚举
 */
public enum EmergencyPlanStatus {
    
    STATUS_DISABLED("00", "停用"),
    STATUS_ENABLED("01", "启用"),
    STATUS_DEPT_APPROVING("02", "部门审核中"),
    STATUS_LEADER_APPROVING("03", "领导审核中"),
    STATUS_ARCHIVED("08", "已归档"),
    STATUS_DRAFT("09", "草稿");

    private String key;
    private String val;

    private EmergencyPlanStatus(String key, String val) {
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
        for (EmergencyPlanStatus enums : EmergencyPlanStatus.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (EmergencyPlanStatus enums : EmergencyPlanStatus.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
}