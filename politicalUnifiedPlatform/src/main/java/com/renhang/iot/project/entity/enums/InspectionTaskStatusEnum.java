package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 预案类型枚举
 */
public enum InspectionTaskStatusEnum {
    
	STATUS_PENDING("00", "待执行"),
	STATUS_PROCESSING("01", "执行中"),
	STATUS_COMPLETED("02", "已完成"),
	STATUS_TIMEOUT("03", "超时"),
	STATUS_CANCELED("04", "已取消");

    private String key;
    private String val;

    private InspectionTaskStatusEnum(String key, String val) {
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
        for (InspectionTaskStatusEnum enums : InspectionTaskStatusEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        for (InspectionTaskStatusEnum enums : InspectionTaskStatusEnum.values()) {
            KeyValueVo vo = new KeyValueVo(enums.key, enums.val);
            list.add(vo);
        }
        return list;
    }
}