package com.qskj.vnpay.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 代付银行策略配置项
 */
@Data
@NoArgsConstructor
public class BankChannelConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 银行编码列表
     */
    private List<String> bankCodeList;

    /**
     * 支付通道 ID
     */
    private Integer paymentChannelId;
}
