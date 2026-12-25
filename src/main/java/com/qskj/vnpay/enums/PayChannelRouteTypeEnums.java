package com.qskj.vnpay.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 支付渠道路由模式枚举
 */
@Getter
@AllArgsConstructor
public enum PayChannelRouteTypeEnums {

    /**
     * 权重模式
     */
    WEIGHT(0, "WEIGHT"),

    /**
     * 金额上限模式
     */
    LIMIT(1, "LIMIT");

    /**
     * 路由类型编码
     */
    private final Integer type;

    /**
     * 路由类型标识
     */
    private final String desc;
}
