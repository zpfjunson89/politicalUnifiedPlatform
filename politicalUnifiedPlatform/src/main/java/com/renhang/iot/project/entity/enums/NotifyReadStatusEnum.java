package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;
import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 通知已读类型枚举
 */
public enum NotifyReadStatusEnum {
	//是否已读：0-未读，1-已读
    status_0("0", "未读"),
    status_1("1", "已读");

    private String key;
    private String val;

    private NotifyReadStatusEnum(String key, String val) {
        this.key = key;
        this.val = val;
    }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
    public String getVal() { return val; }
    public void setVal(String val) { this.val = val; }

    public static String getValByKey(String key) {
        for (NotifyReadStatusEnum enums : NotifyReadStatusEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<>();
        for (NotifyReadStatusEnum enums : NotifyReadStatusEnum.values()) {
            list.add(new KeyValueVo(enums.key, enums.val));
        }
        return list;
    }
}