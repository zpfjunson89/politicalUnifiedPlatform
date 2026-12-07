package com.renhang.iot.project.entity.enums;

/**
 * 定义操作类型，主要是对针对数据的是哪类操作
 */
public enum LogInfoOperationType {
        access("access","访问"),
        query("query","查询"),
        insert("insert","新增"),
        update("update","更新"),
        updateStatus("updateStatus","更新状态"),
        edit("edit","编辑"),
        insertOrUpdate("insertOrUpdate","保存"),
        delete("delete","删除"),
        login("login","登录"),
        view("view","查看"),
        export("export","导出"),
        tree("tree","获取树数据")
        ;
        private String key;
        private String val;
        private LogInfoOperationType(String key, String val){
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
        public  static  String getValByKey(String key){
                for (LogInfoOperationType enums : LogInfoOperationType.values()) {
                    if (enums.key.equals(key)) {
                        return enums.val;
                    }
                }
                return "未知";
            }
}
