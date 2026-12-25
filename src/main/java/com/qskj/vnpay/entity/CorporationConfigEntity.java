package com.qskj.vnpay.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.qskj.vnpay.base.BaseEntity;
import com.qskj.vnpay.vo.BankChannelConfig;
import com.qskj.vnpay.vo.ChannelConfigBO;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * 公司配置信息实体，映射 vnpay_corporation_config
 */
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("vnpay_corporation_config")
public class CorporationConfigEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 公司 ID
     */
    private Integer corporationId;

    /**
     * 公司名称（关联查询展示字段）
     */
    @TableField(exist = false)
    private String corporationName;

    /**
     * 代付渠道 ID
     */
    private String paymentChannelId;

    /**
     * 代付渠道路由配比 JSON
     */
    private String paymentChannelConfig;

    /**
     * 代付渠道路由配比对象列表
     */
    @TableField(exist = false)
    private List<ChannelConfigBO> paymentChannelConfigList;

    /**
     * 代付上限开关：0-权重，1-金额上限
     */
    private Integer paymentLimitStatus;

    /**
     * 代付上限金额
     */
    private Long paymentLimitAmount;

    /**
     * 代付上限渠道 ID
     */
    private String paymentLimitChannelId;

    /**
     * 代付上限渠道路由配比 JSON
     */
    private String paymentLimitChannelConfig;

    /**
     * 代付上限渠道路由配比对象列表
     */
    @TableField(exist = false)
    private List<ChannelConfigBO> paymentLimitChannelConfigList;

    /**
     * 代付银行策略开关
     */
    private Boolean bankChannelConfigStatus;

    /**
     * 代付银行策略配置 JSON
     */
    private String bankChannelConfig;

    /**
     * 代付银行策略配置对象列表
     */
    @TableField(exist = false)
    private List<BankChannelConfig> bankChannelConfigList;

    /**
     * 提现渠道 ID
     */
    private String withdrawChannelId;

    /**
     * 提现渠道路由配比 JSON
     */
    private String withdrawChannelConfig;

    /**
     * 提现渠道路由配比对象列表
     */
    @TableField(exist = false)
    private List<ChannelConfigBO> withdrawChannelConfigList;

    /**
     * 代收渠道 ID
     */
    private String virtualChannelId;

    /**
     * 代收渠道路由配比 JSON
     */
    private String virtualChannelConfig;

    /**
     * 代收渠道路由配比对象列表
     */
    @TableField(exist = false)
    private List<ChannelConfigBO> virtualChannelConfigList;

    /**
     * 代收上限开关：0-权重，1-金额上限
     */
    private Integer virtualLimitStatus;

    /**
     * 代收上限金额
     */
    private Long virtualLimitAmount;

    /**
     * 代收上限渠道 ID
     */
    private String virtualLimitChannelId;

    /**
     * 代收上限渠道路由配比 JSON
     */
    private String virtualLimitChannelConfig;

    /**
     * 代收上限渠道路由配比对象列表
     */
    @TableField(exist = false)
    private List<ChannelConfigBO> virtualLimitChannelConfigList;

    /**
     * 虚拟卡有效期（分钟）
     */
    private Integer vcExpireMinutes;

    /**
     * Viet QR 有效期（分钟）
     */
    private Integer qrExpireMinutes;

    /**
     * QRMessage 是否固定
     */
    private Boolean qrMessageFixedStatus;

    /**
     * QRMessage 固定值
     */
    private String qrMessageFixedValue;

    /**
     * 结算配置（同步至公司主表）
     */
    @TableField(exist = false)
    private Integer settlementConfig;

    /**
     * 是否开启首次代付卡校验（同步至公司主表）
     */
    @TableField(exist = false)
    private Boolean cardCheckFirstStatus;

    /**
     * 首次代付卡校验重试次数（同步至公司主表）
     */
    @TableField(exist = false)
    private Integer cardCheckFirst;

    /**
     * 补发代付卡校验重试次数（同步至公司主表）
     */
    @TableField(exist = false)
    private Integer cardCheckSecond;

    /**
     * 代收特定银行开关
     */
    private Boolean collectionSpecificBankStatus;

    /**
     * 余额动态调节开关
     */
    private Boolean balanceDynamicAdjustStatus;
}
