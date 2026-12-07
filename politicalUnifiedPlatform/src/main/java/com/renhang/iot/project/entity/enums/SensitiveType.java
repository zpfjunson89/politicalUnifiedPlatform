package com.renhang.iot.project.entity.enums;



/**
 * 创建脱敏类型枚举 脱敏类型枚举
 */
public enum SensitiveType {
    /**
     * 手机号
     */
    PHONE,
    /**
     * 身份证号
     */
    ID_CARD,
    /**
     * 银行卡号
     */
    BANK_CARD,
    /**
     * 姓名
     */
    NAME,
    /**
     * 车牌号脱敏（普通车牌）
     */
    PLATENUMBER,

    /**
     * 公司名称
     */
    COMPANYNAME,
    /**
     * 地址
     */
    ADDRESS,

    /**
     * 自定义(需指定前后保留位数)
     */
    CUSTOM
}