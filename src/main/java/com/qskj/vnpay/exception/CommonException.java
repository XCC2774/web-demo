package com.qskj.vnpay.exception;

import com.qskj.vnpay.enums.ErrorCodeEnums;
import lombok.Getter;

/**
 * 通用业务异常
 */
@Getter
public class CommonException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * 错误码
     */
    private final Integer code;

    /**
     * 错误消息
     */
    private final String msg;

    /**
     * 根据错误码枚举构造异常
     *
     * @param errorCodeEnums 错误码枚举
     */
    public CommonException(ErrorCodeEnums errorCodeEnums) {
        super(errorCodeEnums.getMsg());
        this.code = errorCodeEnums.getCode();
        this.msg = errorCodeEnums.getMsg();
    }
}
