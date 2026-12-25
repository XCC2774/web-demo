package com.qskj.vnpay.enums;

import lombok.Getter;

/**
 * 统一业务错误码枚举
 */
@Getter
public enum ErrorCodeEnums {

    /**
     * 参数错误
     */
    PARAM_ERROR(40000, "Invalid parameter"),

    /**
     * 数据不存在
     */
    DATA_NOT_EXIST(40400, "Data not found"),

    /**
     * 数据已存在
     */
    DATA_ALREADY_EXIST(40900, "Data already exists"),

    /**
     * 系统异常
     */
    SYSTEM_ERROR(50000, "System error");

    /**
     * 错误码
     */
    private final Integer code;

    /**
     * 错误消息
     */
    private final String msg;

    /**
     * 构造错误码枚举项
     *
     * @param code 错误码
     * @param msg  错误消息
     */
    ErrorCodeEnums(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
