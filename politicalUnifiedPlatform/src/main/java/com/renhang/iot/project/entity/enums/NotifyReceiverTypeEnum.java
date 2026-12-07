package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;
import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 通知接受类型枚举
 */
public enum NotifyReceiverTypeEnum {
    
    type_1("1", "全部"),
    type_2("2", "部门"),
    type_3("3", "角色"),
    type_4("4", "指定人员");

    private String key;
    private String val;

    private NotifyReceiverTypeEnum(String key, String val) {
        this.key = key;
        this.val = val;
    }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
    public String getVal() { return val; }
    public void setVal(String val) { this.val = val; }

    public static String getValByKey(String key) {
        for (NotifyReceiverTypeEnum enums : NotifyReceiverTypeEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<>();
        for (NotifyReceiverTypeEnum enums : NotifyReceiverTypeEnum.values()) {
            list.add(new KeyValueVo(enums.key, enums.val));
        }
        return list;
    }
}