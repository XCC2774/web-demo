package com.qskj.vnpay.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 批量修改公司通道配置请求 VO
 */
@Data
@NoArgsConstructor
public class BatchUpdateCorpConfigVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 多选公司 ID 列表
     */
    private List<Integer> corporationIds;

    /**
     * 批量修改路由类型：0-代付，1-代收，2-提现
     */
    private Integer updateType;

    /**
     * 渠道 ID
     */
    private String channelId;

    /**
     * 渠道路由配比 JSON
     */
    private String channelConfigJson;
}
