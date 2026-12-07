// DeviceCodeGenerator.java
package com.renhang.iot.common.util;

import org.springframework.stereotype.Component;

import com.renhang.iot.project.entity.enums.DeviceCoding;

import java.text.SimpleDateFormat;
import java.util.Date;

@Component
public class DeviceCodeGeneratorUtils {
    
    private static final String ORG_PREFIX = "HK"; // 虹口区前缀
    private static int sequence = 0;
    
    /**
     * 生成标准设备编码
     * 格式：HK_设备类型_年月日_序列号
     */
    public static synchronized String generateCode(String deviceType) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String dateStr = sdf.format(new Date());
        
        String typeCode = DeviceCoding.getValByKey(deviceType);
        sequence = (sequence + 1) % 10000;
        
        return String.format("%s_%s_%s_%04d", 
                ORG_PREFIX, typeCode, dateStr, sequence);
    }
    

    

}