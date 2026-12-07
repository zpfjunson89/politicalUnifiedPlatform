package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;


/**
 * 定义操作类型，主要是对针对数据的是哪类操作
 */
public enum DeviceFaultStatus {
        status_00("00","已上报"),
        status_01("01","处理中"),
        status_02("02","已解决")
        ;
        private String key;
        private String val;
        private DeviceFaultStatus(String key, String val){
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
                for (DeviceFaultStatus enums : DeviceFaultStatus.values()) {
                    if (enums.key.equals(key)) {
                        return enums.val;
                    }
                }
                return "未知";
          }
        public  static  List<KeyValueVo> getSimpleList(){
        	List<KeyValueVo> list = new ArrayList<KeyValueVo>();
            for (DeviceFaultStatus enums : DeviceFaultStatus.values()) {
            	KeyValueVo vo=new KeyValueVo(enums.key,enums.val);
                list.add(vo);
            }
            return list;
        }
        
}
