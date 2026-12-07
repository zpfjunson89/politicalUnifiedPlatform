package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 预案类型枚举
 */
public enum InspectionPlanStatus {
    //00-启用，01-停用，02-待审批
	STATUS_00("00", "启用"),
	STATUS_01("01", "停用"),
	STATUS_02("02", "待审批"),
	STATUS_03("03", "废弃");

    private String key;
    private String val;

    private InspectionPlanStatus(String key, String val) {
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
        for (InspectionPlanStatus enums : InspectionPlanStatus.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (InspectionPlanStatus enums : InspectionPlanStatus.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
}