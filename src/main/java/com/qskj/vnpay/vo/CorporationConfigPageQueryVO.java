package com.qskj.vnpay.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 公司配置分页查询条件 VO
 */
@Data
@NoArgsConstructor
public class CorporationConfigPageQueryVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 当前页码，默认第 1 页
     */
    private Long current = 1L;

    /**
     * 每页条数，默认 10 条
     */
    private Long size = 10L;

    /**
     * 公司 ID（精确查询）
     */
    private Integer corporationId;

    /**
     * 代付上限开关（精确查询）
     */
    private Integer paymentLimitStatus;

    /**
     * 代收上限开关（精确查询）
     */
    private Integer virtualLimitStatus;
}
