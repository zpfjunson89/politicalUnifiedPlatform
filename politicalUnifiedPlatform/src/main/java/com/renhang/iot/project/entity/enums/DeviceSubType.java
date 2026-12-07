package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.param.QueryParam;
import com.renhang.iot.project.entity.vo.KeyValueVo;


/**
 * 定义操作类型，主要是对针对数据的是哪类操作
 */
public enum DeviceSubType {
	        
	type_00("BALL_CAMERA","球机监控"),
	type_01("GUN_CAMERA","枪机监控"),
    
	type_10("WATER_METER", "水位计"),
	type_11("RAIN_METER", "雨量计"),
	type_12("QUALITY_METER", "水质计"),
	
	type_13("FLOW_METER", "流量计"),
	type_14("TEMPERATURE_METER","温度计"),
	type_15("HUMIDITY_METER", "湿度计"),
    
    type_20("REPEATER","无线中继"),
    
    type_30("SERVER","服务器"),
    
    type_40("NETWORK_SWITCH","网络设备"),
    
    type_50("MOBILE_DEVICE","移动终端")
        
        ;
        private String key;
        private String val;
        private DeviceSubType(String key, String val){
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
                for (DeviceSubType enums : DeviceSubType.values()) {
                    if (enums.key.equals(key)) {
                        return enums.val;
                    }
                }
                return "未知";
          }
        public  static  List<KeyValueVo> getSimpleList(QueryParam param){
        	List<KeyValueVo> list = new ArrayList<KeyValueVo>();
        	Object obj=param.getCondition().get("type");
        	if(DeviceType.type_0.getKey().equals(obj+"")) {
        		KeyValueVo vo1=new KeyValueVo(DeviceSubType.type_00.getKey(),DeviceSubType.type_00.getVal());
        		KeyValueVo vo2=new KeyValueVo(DeviceSubType.type_01.getKey(),DeviceSubType.type_01.getVal());
        		list.add(vo1);
        		list.add(vo2);
        	}else if(DeviceType.type_1.getKey().equals(obj+"")) {
        		KeyValueVo vo1=new KeyValueVo(DeviceSubType.type_10.getKey(),DeviceSubType.type_10.getVal());
        		KeyValueVo vo2=new KeyValueVo(DeviceSubType.type_12.getKey(),DeviceSubType.type_12.getVal());
        		KeyValueVo vo3=new KeyValueVo(DeviceSubType.type_13.getKey(),DeviceSubType.type_13.getVal());
        		KeyValueVo vo4=new KeyValueVo(DeviceSubType.type_14.getKey(),DeviceSubType.type_14.getVal());
        		KeyValueVo vo5=new KeyValueVo(DeviceSubType.type_15.getKey(),DeviceSubType.type_15.getVal());
        		KeyValueVo vo6=new KeyValueVo(DeviceSubType.type_11.getKey(),DeviceSubType.type_11.getVal());
        		list.add(vo1);
        		list.add(vo2);
        		list.add(vo3);
        		list.add(vo4);
        		list.add(vo5);
        		list.add(vo6);
        	}else {
        		for (DeviceSubType enums : DeviceSubType.values()) {
                	KeyValueVo vo=new KeyValueVo(enums.key,enums.val);
                    list.add(vo);
                }
        	}
            
            return list;
        }
        
}
