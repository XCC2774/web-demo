CREATE DATABASE IF NOT EXISTS `vnpay_demo`
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE `vnpay_demo`;

CREATE TABLE IF NOT EXISTS `vnpay_corporation_info` (
    `id`                       INT          NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name`                     VARCHAR(128) NOT NULL COMMENT '公司名称',
    `corporation_no`           VARCHAR(64)  DEFAULT NULL COMMENT '公司编号',
    `status`                   INT          NOT NULL DEFAULT 1 COMMENT '公司状态：1-启用，0-禁用',
    `settlement_config`        INT          NOT NULL DEFAULT 0 COMMENT '结算配置：0-T+0，1-T+1',
    `card_check_first_status`  TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '是否开启第一次代付卡校验：0-关，1-开',
    `card_check_first`         INT          DEFAULT 0 COMMENT '第一次代付卡校验重试次数',
    `card_check_second`        INT          DEFAULT 0 COMMENT '补发代付卡校验重试次数',
    `payment_callback_status`  TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '是否开启代付回调：0-关闭，1-开启',
    `remark`                   VARCHAR(255) DEFAULT NULL COMMENT '备注',
    `create_time`              DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`              DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
    `version`                  INT          NOT NULL DEFAULT 0 COMMENT '乐观锁版本号',
    `del_flag`                 TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '逻辑删除标记：0-否，1-是',
    PRIMARY KEY (`id`),
    KEY `idx_corp_payment_callback` (`payment_callback_status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='公司信息表';

CREATE TABLE IF NOT EXISTS `vnpay_corporation_config` (
    `id`                              INT          NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `corporation_id`                  INT          NOT NULL COMMENT '公司ID',
    `payment_channel_id`              VARCHAR(255) DEFAULT NULL COMMENT '代付渠道ID列表',
    `payment_channel_config`          TEXT         DEFAULT NULL COMMENT '代付渠道路由配比 JSON',
    `payment_limit_status`            INT          DEFAULT 0 COMMENT '代付上限开关：0-权重，1-金额上限',
    `payment_limit_amount`            BIGINT       DEFAULT NULL COMMENT '代付上限金额',
    `payment_limit_channel_id`        VARCHAR(255) DEFAULT NULL COMMENT '代付上限渠道ID',
    `payment_limit_channel_config`    TEXT         DEFAULT NULL COMMENT '代付上限渠道路由配比 JSON',
    `bank_channel_config_status`      TINYINT(1)   DEFAULT 0 COMMENT '代付银行策略开关',
    `bank_channel_config`             TEXT         DEFAULT NULL COMMENT '代付银行策略配置 JSON',
    `withdraw_channel_id`             VARCHAR(255) DEFAULT NULL COMMENT '提现渠道ID',
    `withdraw_channel_config`         TEXT         DEFAULT NULL COMMENT '提现渠道路由配比 JSON',
    `virtual_channel_id`              VARCHAR(255) DEFAULT NULL COMMENT '代收渠道ID',
    `virtual_channel_config`          TEXT         DEFAULT NULL COMMENT '代收渠道路由配比 JSON',
    `virtual_limit_status`            INT          DEFAULT 0 COMMENT '代收上限开关：0-权重，1-金额上限',
    `virtual_limit_amount`            BIGINT       DEFAULT NULL COMMENT '代收上限金额',
    `virtual_limit_channel_id`        VARCHAR(255) DEFAULT NULL COMMENT '代收上限渠道ID',
    `virtual_limit_channel_config`    TEXT         DEFAULT NULL COMMENT '代收上限渠道路由配比 JSON',
    `vc_expire_minutes`               INT          DEFAULT 10080 COMMENT '虚拟卡有效期（分钟）',
    `qr_expire_minutes`               INT          DEFAULT 60 COMMENT 'Viet QR 有效期（分钟）',
    `qr_message_fixed_status`         TINYINT(1)   DEFAULT 1 COMMENT 'QRMessage 是否固定',
    `qr_message_fixed_value`          VARCHAR(64)  DEFAULT 'CK' COMMENT 'QRMessage 固定值',
    `collection_specific_bank_status` TINYINT(1)   DEFAULT 0 COMMENT '代收特定银行开关',
    `balance_dynamic_adjust_status`   TINYINT(1)   DEFAULT 0 COMMENT '余额动态调节开关',
    `create_time`                     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`                     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
    `version`                         INT          NOT NULL DEFAULT 0 COMMENT '乐观锁版本号',
    `del_flag`                        TINYINT(1)   NOT NULL DEFAULT 0 COMMENT '逻辑删除标记：0-否，1-是',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_corporation_id` (`corporation_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='公司配置信息表';
