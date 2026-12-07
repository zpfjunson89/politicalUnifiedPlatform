package com.renhang.iot.common.util;

import org.apache.commons.lang3.StringUtils;

/**
 * 脱敏工具类
 */
public class DesensitizationUtils {

    /**
     * 手机号脱敏
     */
    public static String phone(String phone) {
        if (StringUtils.isEmpty(phone) || phone.length() != 11) {
            return phone;
        }
        return phone.replaceAll("(\\d{3})\\d{4}(\\d{4})", "$1****$2");
    }

    /**
     * 身份证号脱敏
     */
    public static String idCard(String idCard) {
        if (StringUtils.isEmpty(idCard)) {
            return idCard;
        }
        if (idCard.length() == 15) {
            return idCard.replaceAll("(\\w{6})\\w*(\\w{3})", "$1******$2");
        }
        if (idCard.length() == 18) {
            return idCard.replaceAll("(\\w{6})\\w*(\\w{3})", "$1*********$2");
        }
        return idCard;
    }

    /**
     * 银行卡号脱敏
     */
    public static String bankCard(String bankCard) {
        if (StringUtils.isEmpty(bankCard)) {
            return bankCard;
        }
        return bankCard.replaceAll("(\\d{4})\\d*(\\d{4})", "$1****$2");
    }

    /**
     * 姓名脱敏
     */
    public static String name(String name) {
        if (StringUtils.isEmpty(name)) {
            return name;
        }
        if (name.length() == 2) {
            return name.substring(0, 1) + "*";
        }
        if (name.length() > 2) {
            return name.substring(0, 1) + "*" + name.substring(name.length() - 1);
        }
        return name;
    }

    /**
     * 地址脱敏
     */
    public static String address(String address) {
        if (StringUtils.isEmpty(address) || address.length() < 6) {
            return address;
        }
        return address.substring(0, 4) + "****" + address.substring(address.length() - 2);
    }

    // ==================== 新增脱敏方法 ====================

    /**
     * 公司名称脱敏
     * 保留前2位和后2位，中间用***代替
     * 示例：北京字节跳动科技有限公司 -> 北京***公司
     */
    public static String companyName(String companyName) {
        if (StringUtils.isEmpty(companyName)) {
            return companyName;
        }
        if (companyName.length() <= 4) {
            return companyName.charAt(0) + "***";
        }
        return companyName.substring(0, 2) + "***" + companyName.substring(companyName.length() - 2);
    }

    /**
     * 车牌号统一脱敏（适用于所有车牌格式）
     * 统一规则：保留前2位（省份简称+字母），后2位用****代替
     * 示例：
     *   普通燃油车：京A12345 -> 京A****45
     *   新能源：京AD12345 -> 京A****45 （统一为前2位）
     *   挂车：京A1234挂 -> 京A****挂
     *   警车：京A1234警 -> 京A****警
     *   使领馆：京A1234使 -> 京A****使
     */
    public static String plateNumber(String plateNumber) {
        if (StringUtils.isEmpty(plateNumber)) {
            return plateNumber;
        }
        // 去除空格并转大写
        plateNumber = plateNumber.trim().toUpperCase();
        int len = plateNumber.length();
        
        // 长度不足6位（如"京A1"），直接返回原值或简单处理
        if (len < 5) {
            return plateNumber;
        }
        
        // 判断最后一位是否为特殊后缀（挂、警、使、领、学、试等）
        String lastChar = plateNumber.substring(len - 1);
        boolean hasSpecialSuffix = isPlateSpecialSuffix(lastChar);
        
        if (hasSpecialSuffix) {
            // 有特殊后缀：保留前2位 + **** + 最后一位
            // 京A1234挂 -> 京A****挂
            return plateNumber.substring(0, 2) + "****" + lastChar;
        } else {
            // 无特殊后缀：保留前2位 + **** + 最后2位
            // 京A12345 -> 京A****45
            return plateNumber.substring(0, 2) + "****" + plateNumber.substring(len - 2);
        }
    }

    /**
     * 判断是否为车牌特殊后缀
     */
    private static boolean isPlateSpecialSuffix(String s) {
        if (StringUtils.isEmpty(s)) {
            return false;
        }
        // 常见车牌后缀：挂、警、使、领、学、试、港、澳
        return s.matches("[挂警使领学试港澳]");
    }

    /**
     * 自定义脱敏
     */
    public static String custom(String str, int prefixNoMaskLen, int suffixNoMaskLen, String maskStr) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (i < prefixNoMaskLen || i >= (str.length() - suffixNoMaskLen)) {
                sb.append(str.charAt(i));
            } else {
                sb.append(maskStr);
            }
        }
        return sb.toString();
    }

    // ==================== 测试入口 ====================
    public static void main(String[] args) {
        System.out.println("普通车牌: " + plateNumber("京A12345"));        // 京A****45
        System.out.println("普通车牌: " + plateNumber("沪B67890"));        // 沪B****90
        System.out.println("新能源:   " + plateNumber("京AD12345"));       // 京A****45
        System.out.println("新能源:   " + plateNumber("京AD123456"));      // 京A****56
        System.out.println("挂车:     " + plateNumber("京A1234挂"));       // 京A****挂
        System.out.println("警车:     " + plateNumber("京A1234警"));       // 京A****警
        System.out.println("使领馆:   " + plateNumber("京A1234使"));       // 京A****使
        System.out.println("教练车:   " + plateNumber("京A123学"));        // 京A****学
        System.out.println("临时车牌: " + plateNumber("京A12345"));        // 京A****45
    }
}