package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 预案类型枚举
 */
public enum InspectionPlanCycleTypeEnum {
    
	TYPE_DAY("DAY", "日"),
	TYPE_WEEK("WEEK", "周"),
	TYPE_MONTH("MONTH", "月"),
	TYPE_YEAR("YEAR", "年");

    private String key;
    private String val;

    private InspectionPlanCycleTypeEnum(String key, String val) {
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
        for (InspectionPlanCycleTypeEnum enums : InspectionPlanCycleTypeEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (InspectionPlanCycleTypeEnum enums : InspectionPlanCycleTypeEnum.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
}