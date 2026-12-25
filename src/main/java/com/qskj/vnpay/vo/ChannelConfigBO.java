package com.qskj.vnpay.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 渠道路由配比项 BO
 */
@Data
@NoArgsConstructor
public class ChannelConfigBO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 渠道 ID
     */
    private Integer channelId;

    /**
     * 权重配比
     */
    private Integer scale;

    /**
     * 公司在该通道下勾选的统一银行编码（逗号分隔）
     */
    private String virtualCard;
}
