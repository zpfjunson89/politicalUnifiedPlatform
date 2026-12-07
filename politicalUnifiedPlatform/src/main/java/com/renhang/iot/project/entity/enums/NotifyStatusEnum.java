package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;
import com.renhang.iot.project.entity.vo.KeyValueVo;

/**
 * 通知状态枚举
 */
public enum NotifyStatusEnum {
	//0-草稿，1-已发送，2-已撤回
    status_0("0", "草稿"),
    status_1("1", "已发送"),
    status_2("2", "已撤回");

    private String key;
    private String val;

    private NotifyStatusEnum(String key, String val) {
        this.key = key;
        this.val = val;
    }

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }
    public String getVal() { return val; }
    public void setVal(String val) { this.val = val; }

    public static String getValByKey(String key) {
        for (NotifyStatusEnum enums : NotifyStatusEnum.values()) {
            if (enums.key.equals(key)) {
                return enums.val;
            }
        }
        return "未知";
    }

    public static List<KeyValueVo> getSimpleList() {
        List<KeyValueVo> list = new ArrayList<>();
        for (NotifyStatusEnum enums : NotifyStatusEnum.values()) {
            list.add(new KeyValueVo(enums.key, enums.val));
        }
        return list;
    }
}