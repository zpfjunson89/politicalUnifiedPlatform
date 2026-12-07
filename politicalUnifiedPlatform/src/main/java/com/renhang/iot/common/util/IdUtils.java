package com.renhang.iot.common.util;

import java.util.Date;
import java.util.Random;
import java.util.UUID;

/**
 * ID生成器工具类
 * 
 * @author 
 */
public class IdUtils{
    /**
     * 获取随机UUID
     * 
     * @return 随机UUID
     */
    public static String randomUUID(){
        return UUID.randomUUID().toString();
    }

    /**
     * 简化的UUID，去掉了横线
     * 
     * @return 简化的UUID，去掉了横线
     */
    public static String simpleUUID(){
        return UUID.randomUUID().toString().replace("-", "");
    }
    

    private static final String CHARACTER_VALUE = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    /**
     * 简化的UUID，去掉了横线
     * 
     * @return 简化的UUID，去掉了横线
     */
    public static String shortUUID(int length){
    	return getRandomStr(length);
    }
    //获取字母和数字组合的随机数方法
    private static String getRandomStr(int length) {
        Random random = new Random();
        StringBuffer buffer = new StringBuffer();
        for (int i = 0; i < length; i++) {
            int anInt = random.nextInt(CHARACTER_VALUE.length());
            buffer.append(CHARACTER_VALUE.charAt(anInt));
        }
        return buffer.toString();
    }
    public synchronized static String generateNo(String genNo) {
        String dateStr = DateUtils.formatDate(new Date(), "yyyyMMdd");
        String taskNo = genNo + dateStr + System.currentTimeMillis();
        return taskNo.length() > 30 ? taskNo.substring(0, 30) : taskNo;
    }

}
