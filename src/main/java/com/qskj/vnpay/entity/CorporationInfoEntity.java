package com.qskj.vnpay.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.qskj.vnpay.base.BaseEntity;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * 公司信息表实体，映射 vnpay_corporation_info
 */
@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("vnpay_corporation_info")
public class CorporationInfoEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 公司名称
     */
    private String name;

    /**
     * 公司编号
     */
    private String corporationNo;

    /**
     * 公司状态：1-启用，0-禁用
     */
    private Integer status;

    /**
     * 结算配置：0-T+0结算，1-T+1结算
     */
    private Integer settlementConfig;

    /**
     * 是否开启第一次代付卡校验：true-开，false-关
     */
    private Boolean cardCheckFirstStatus;

    /**
     * 第一次代付卡校验重试次数
     */
    private Integer cardCheckFirst;

    /**
     * 补发代付卡校验重试次数
     */
    private Integer cardCheckSecond;

    /**
     * 是否开启代付回调：false-关闭，true-开启
     */
    private Boolean paymentCallbackStatus;

    /**
     * 备注
     */
    private String remark;
}
