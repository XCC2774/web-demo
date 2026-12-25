package com.qskj.vnpay.exception;

import com.qskj.vnpay.base.BaseResponse;
import com.qskj.vnpay.enums.ErrorCodeEnums;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常统一处理器
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理通用业务异常
     *
     * @param ex 业务异常对象
     * @return 统一失败响应
     */
    @ExceptionHandler(CommonException.class)
    public BaseResponse<Void> handleCommonException(CommonException ex) {
        log.warn("业务异常, code: {}, msg: {}", ex.getCode(), ex.getMsg());
        return BaseResponse.error(ex.getCode(), ex.getMsg());
    }

    /**
     * 处理未捕获的系统异常
     *
     * @param ex 异常对象
     * @return 统一失败响应
     */
    @ExceptionHandler(Exception.class)
    public BaseResponse<Void> handleException(Exception ex) {
        log.error("系统未捕获异常", ex);
        return BaseResponse.error(ErrorCodeEnums.SYSTEM_ERROR);
    }
}
