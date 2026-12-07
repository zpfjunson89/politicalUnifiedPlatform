package com.renhang.iot.project.entity.param;

/**
 * JQuery DataTable 专用
 * @author zhangpenghui
 * @date 18/3/14 17:22
 * @since v1.0.0
 */
public class SearchParam {

    private String value;

    public String getValue() {
        return value;
    }

    public SearchParam setValue(String value) {
        this.value = value;
        return this;
    }

    @Override
    public String toString() {
        return "Search{" +
                "value='" + value + '\'' +
                '}';
    }
}
