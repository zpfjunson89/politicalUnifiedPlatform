package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;


/**
 * 故障类型
 * 定义操作类型，主要是对针对数据的是哪类操作
 */
public enum DeviceFaultType {
        type_00("00","供电及控制类故障"),
        type_01("01","硬件及连接类故障"),
        type_02("02","画面异常类故障")
        ;
        private String key;
        private String val;
        private DeviceFaultType(String key, String val){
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
                for (DeviceFaultType enums : DeviceFaultType.values()) {
                    if (enums.key.equals(key)) {
                        return enums.val;
                    }
                }
                return "未知";
          }
        public  static  List<KeyValueVo> getSimpleList(){
        	List<KeyValueVo> list = new ArrayList<KeyValueVo>();
            for (DeviceFaultType enums : DeviceFaultType.values()) {
            	KeyValueVo vo=new KeyValueVo(enums.key,enums.val);
                list.add(vo);
            }
            return list;
        }
        
}
