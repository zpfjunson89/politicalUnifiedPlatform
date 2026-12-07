package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;


/**
 * 定义操作类型，主要是对针对数据的是哪类操作
 */
public enum DeviceSensorValue {
	        
		sensor_water_level("water_level","水位"),
		sensor_rain_value("rain_value","雨量"),
		sensor_water_quality("water_quality","水质")
        
        ;
        private String key;
        private String val;
        private DeviceSensorValue(String key, String val){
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
                for (DeviceSensorValue enums : DeviceSensorValue.values()) {
                    if (enums.key.equals(key)) {
                        return enums.val;
                    }
                }
                return "未知";
          }
        public  static  List<KeyValueVo> getSimpleList(){
        	List<KeyValueVo> list = new ArrayList<KeyValueVo>();
            for (DeviceSensorValue enums : DeviceSensorValue.values()) {
            	KeyValueVo vo=new KeyValueVo(enums.key,enums.val);
                list.add(vo);
            }
            return list;
        }
        
}
