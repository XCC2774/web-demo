package com.qskj.vnpay.constants;

/**
 * 渠道路由类型常量
 */
public final class ChannelConstant {

    /**
     * 代付
     */
    public static final Integer PAYMENT_TYPE = 0;

    /**
     * 虚拟卡代收
     */
    public static final Integer VIRTUAL_TYPE = 1;

    /**
     * 提现
     */
    public static final Integer WITHDRAW_TYPE = 2;

    /**
     * 私有构造方法，禁止实例化
     */
    private ChannelConstant() {
    }
}
