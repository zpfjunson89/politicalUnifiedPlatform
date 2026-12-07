package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;


/**
 * 定义操作类型，主要是对针对数据的是哪类操作
 */
public enum DeviceCoding {
	
	
	 coding_00(DeviceSubType.type_00.getKey(),"BCAM"),
	 coding_01(DeviceSubType.type_01.getKey(),"GCAM"),
	 
	 coding_10(DeviceSubType.type_10.getKey(),"WLS"),
	 coding_11(DeviceSubType.type_11.getKey(),"RNG"),
	 coding_12(DeviceSubType.type_12.getKey(),"PMP"),
	 coding_13(DeviceSubType.type_13.getKey(),"FLW"),
	 coding_14(DeviceSubType.type_14.getKey(),"WQ"),
	 coding_15(DeviceSubType.type_15.getKey(),"WLG"),
	 
	 
	 coding_20(DeviceSubType.type_20.getKey(),"ATC"),
	 coding_30(DeviceSubType.type_30.getKey(),"SVR"),
	 coding_40(DeviceSubType.type_40.getKey(),"NS"),
	 coding_50(DeviceSubType.type_50.getKey(),"MD")
       
        ;
        private String key;
        private String val;
        private DeviceCoding(String key, String val){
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
                for (DeviceCoding enums : DeviceCoding.values()) {
                    if (enums.key.equals(key)) {
                        return enums.val;
                    }
                }
                return "未知";
          }
        public  static  List<KeyValueVo> getSimpleList(){
        	List<KeyValueVo> list = new ArrayList<KeyValueVo>();
            for (DeviceCoding enums : DeviceCoding.values()) {
            	KeyValueVo vo=new KeyValueVo(enums.key,enums.val);
                list.add(vo);
            }
            return list;
        }
        
}
