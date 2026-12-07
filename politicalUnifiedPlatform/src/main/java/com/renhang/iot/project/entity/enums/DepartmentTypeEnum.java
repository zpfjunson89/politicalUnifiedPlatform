package com.renhang.iot.project.entity.enums;

import java.util.ArrayList;
import java.util.List;

import com.renhang.iot.project.entity.vo.KeyValueVo;


/**
 * 定义操作类型，主要是对针对数据的是哪类操作
 */
public enum DepartmentTypeEnum {
		dept_type_water("water_center", "水务中心"),
		dept_type_offiece("embankment_office", "堤防处"),
		dept_type_emergency("emergency_management", "应急管理局"),
		dept_type_city("city_operation_center", "城运中心");
        private String key;
        private String val;
        private DepartmentTypeEnum(String key, String val){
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
                for (DepartmentTypeEnum enums : DepartmentTypeEnum.values()) {
                    if (enums.key.equals(key)) {
                        return enums.val;
                    }
                }
                return "未知";
          }
        public  static  List<KeyValueVo> getSimpleList(){
        	List<KeyValueVo> list = new ArrayList<KeyValueVo>();
            for (DepartmentTypeEnum enums : DepartmentTypeEnum.values()) {
            	KeyValueVo vo=new KeyValueVo(enums.key,enums.val);
                list.add(vo);
            }
            return list;
        }
        
}
