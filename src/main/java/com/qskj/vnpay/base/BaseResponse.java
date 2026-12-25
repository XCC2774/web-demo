package com.qskj.vnpay.base;

import com.qskj.vnpay.enums.ErrorCodeEnums;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 统一接口响应包装类
 *
 * @param <T> 响应数据类型
 */
@Data
@Accessors(chain = true)
public class BaseResponse<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final Integer SUCCESS_CODE = 0;

    private static final String SUCCESS_MSG = "success";

    /**
     * 响应数据
     */
    private T data;

    /**
     * 业务状态码
     */
    private Integer code;

    /**
     * 响应消息
     */
    private String msg;

    /**
     * 是否成功
     */
    private Boolean isSuccess;

    /**
     * 无参构造方法（默认成功）
     */
    public BaseResponse() {
        this.code = SUCCESS_CODE;
        this.msg = SUCCESS_MSG;
        this.isSuccess = Boolean.TRUE;
    }

    /**
     * 全参构造方法
     *
     * @param code      状态码
     * @param msg       响应消息
     * @param data      响应数据
     * @param isSuccess 是否成功
     */
    private BaseResponse(Integer code, String msg, T data, Boolean isSuccess) {
        this.code = code;
        this.msg = msg;
        this.data = data;
        this.isSuccess = isSuccess;
    }

    /**
     * 构建无数据载荷的成功响应
     *
     * @return 成功响应对象
     */
    public static BaseResponse<Void> success() {
        return new BaseResponse<>(SUCCESS_CODE, SUCCESS_MSG, null, Boolean.TRUE);
    }

    /**
     * 构建携带数据的成功响应
     *
     * @param data 响应数据
     * @param <T>  数据类型
     * @return 成功响应对象
     */
    public static <T> BaseResponse<T> success(T data) {
        return new BaseResponse<>(SUCCESS_CODE, SUCCESS_MSG, data, Boolean.TRUE);
    }

    /**
     * 构建失败响应
     *
     * @param errorCodeEnums 错误码枚举
     * @param <T>            数据类型
     * @return 失败响应对象
     */
    public static <T> BaseResponse<T> error(ErrorCodeEnums errorCodeEnums) {
        return new BaseResponse<>(errorCodeEnums.getCode(), errorCodeEnums.getMsg(), null, Boolean.FALSE);
    }

    /**
     * 构建自定义错误码与消息的失败响应
     *
     * @param code 错误码
     * @param msg  错误消息
     * @return 失败响应对象
     */
    public static BaseResponse<Void> error(Integer code, String msg) {
        return new BaseResponse<>(code, msg, null, Boolean.FALSE);
    }
}
