package com.qskj.vnpay.service.impl;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qskj.vnpay.base.BaseResponse;
import com.qskj.vnpay.constants.ChannelConstant;
import com.qskj.vnpay.entity.CorporationConfigEntity;
import com.qskj.vnpay.entity.CorporationInfoEntity;
import com.qskj.vnpay.enums.ErrorCodeEnums;
import com.qskj.vnpay.enums.PayChannelRouteTypeEnums;
import com.qskj.vnpay.exception.CommonException;
import com.qskj.vnpay.mapper.CorporationConfigMapper;
import com.qskj.vnpay.mapper.CorporationInfoMapper;
import com.qskj.vnpay.service.ICorporationConfigService;
import com.qskj.vnpay.vo.BankChannelConfig;
import com.qskj.vnpay.vo.BatchUpdateCorpConfigVO;
import com.qskj.vnpay.vo.ChannelConfigBO;
import com.qskj.vnpay.vo.CorporationCallbackVO;
import com.qskj.vnpay.vo.CorporationConfigPageQueryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 公司配置信息服务实现类
 */
@Slf4j
@Service
public class CorporationConfigServiceImpl extends ServiceImpl<CorporationConfigMapper, CorporationConfigEntity>
        implements ICorporationConfigService {

    private static final int MIN_EXPIRE_MINUTES = 1;

    private static final int MAX_EXPIRE_MINUTES = 600000;

    private static final String DEFAULT_QR_MESSAGE_VALUE = "CK";

    private static final long DEFAULT_PAGE_NUM = 1L;

    private static final long DEFAULT_PAGE_SIZE = 10L;

    @Resource
    private CorporationConfigMapper corporationConfigMapper;

    @Resource
    private CorporationInfoMapper corporationInfoMapper;

    /**
     * 查询单个公司的配置信息，并补充默认值与反序列化通道配置列表
     *
     * @param corpId 公司 ID
     * @return 公司配置详情
     */
    @Override
    public BaseResponse<CorporationConfigEntity> selectCorporationConfig(Integer corpId) {
        if (corpId == null) {
            log.info("查询公司配置失败，corpId 为空");
            throw new CommonException(ErrorCodeEnums.PARAM_ERROR);
        }
        CorporationConfigEntity corpConfig = corporationConfigMapper.selectCorporationConfig(corpId);
        if (corpConfig == null) {
            log.info("查询公司配置为空, corpId: {}", corpId);
            throw new CommonException(ErrorCodeEnums.DATA_NOT_EXIST);
        }
        fillDefaultAndParseConfigLists(corpConfig);
        log.info("查询公司配置成功, corpId: {}", corpId);
        return BaseResponse.success(corpConfig);
    }

    /**
     * 分页查询公司配置列表
     *
     * @param queryVO 分页查询参数
     * @return 分页结果
     */
    @Override
    public BaseResponse<Page<CorporationConfigEntity>> queryCorpConfigPage(CorporationConfigPageQueryVO queryVO) {
        long current = queryVO != null && queryVO.getCurrent() != null ? queryVO.getCurrent() : DEFAULT_PAGE_NUM;
        long size = queryVO != null && queryVO.getSize() != null ? queryVO.getSize() : DEFAULT_PAGE_SIZE;
        Page<CorporationConfigEntity> page = new Page<>(current, size);
        Page<CorporationConfigEntity> result = corporationConfigMapper.selectPage(page,
                new LambdaQueryWrapper<CorporationConfigEntity>() {{
                    if (queryVO != null) {
                        eq(queryVO.getCorporationId() != null,
                                CorporationConfigEntity::getCorporationId, queryVO.getCorporationId());
                        eq(queryVO.getPaymentLimitStatus() != null,
                                CorporationConfigEntity::getPaymentLimitStatus, queryVO.getPaymentLimitStatus());
                        eq(queryVO.getVirtualLimitStatus() != null,
                                CorporationConfigEntity::getVirtualLimitStatus, queryVO.getVirtualLimitStatus());
                    }
                    orderByDesc(CorporationConfigEntity::getUpdateTime);
                }});
        if (!CollectionUtils.isEmpty(result.getRecords())) {
            for (CorporationConfigEntity item : result.getRecords()) {
                fillDefaultAndParseConfigLists(item);
            }
        }
        log.info("分页查询公司配置完成, current: {}, size: {}, total: {}", current, size, result.getTotal());
        return BaseResponse.success(result);
    }

    /**
     * 新增公司配置
     *
     * @param corpConfig 公司配置实体
     * @return 新增配置主键 ID
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public BaseResponse<Integer> addCorpConfig(CorporationConfigEntity corpConfig) {
        if (corpConfig == null || corpConfig.getCorporationId() == null) {
            log.info("新增公司配置失败，参数缺少 corporationId");
            throw new CommonException(ErrorCodeEnums.PARAM_ERROR);
        }
        validateExpireMinutes(corpConfig);
        CorporationConfigEntity existing = corporationConfigMapper.selectByCorpId(corpConfig.getCorporationId());
        if (existing != null) {
            log.info("新增公司配置失败，该公司配置已存在, corpId: {}", corpConfig.getCorporationId());
            throw new CommonException(ErrorCodeEnums.DATA_ALREADY_EXIST);
        }
        corporationConfigMapper.insert(corpConfig);
        log.info("新增公司配置成功, id: {}, corpId: {}", corpConfig.getId(), corpConfig.getCorporationId());
        return BaseResponse.success(corpConfig.getId());
    }

    /**
     * 修改单个公司配置，若携带结算/卡校验字段则同步更新公司主表
     *
     * @param corpConfig 公司配置实体
     * @return 操作结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public BaseResponse<Void> updateCorpConfig(CorporationConfigEntity corpConfig) {
        if (corpConfig == null || corpConfig.getCorporationId() == null) {
            log.info("修改公司配置失败，参数缺少 corporationId");
            throw new CommonException(ErrorCodeEnums.PARAM_ERROR);
        }
        validateExpireMinutes(corpConfig);
        int updated = corporationConfigMapper.update(corpConfig, new LambdaUpdateWrapper<CorporationConfigEntity>() {{
            eq(CorporationConfigEntity::getCorporationId, corpConfig.getCorporationId());
        }});
        if (updated == 0) {
            log.info("修改公司配置失败，未命中配置记录, corpId: {}", corpConfig.getCorporationId());
            throw new CommonException(ErrorCodeEnums.DATA_NOT_EXIST);
        }
        if (corpConfig.getSettlementConfig() != null) {
            CorporationInfoEntity info = new CorporationInfoEntity();
            info.setSettlementConfig(corpConfig.getSettlementConfig())
                    .setCardCheckFirstStatus(corpConfig.getCardCheckFirstStatus())
                    .setCardCheckFirst(corpConfig.getCardCheckFirst())
                    .setCardCheckSecond(corpConfig.getCardCheckSecond())
                    .setId(corpConfig.getCorporationId());
            corporationInfoMapper.updateById(info);
            log.info("同步更新公司结算与卡校验配置完成, corpId: {}", corpConfig.getCorporationId());
        }
        log.info("修改公司配置成功, corpId: {}", corpConfig.getCorporationId());
        return BaseResponse.success();
    }

    /**
     * 逻辑删除公司配置
     *
     * @param id 公司配置主键 ID
     * @return 操作结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public BaseResponse<Void> deleteCorpConfig(Integer id) {
        if (id == null) {
            log.info("删除公司配置失败，id 为空");
            throw new CommonException(ErrorCodeEnums.PARAM_ERROR);
        }
        boolean removed = removeById(id);
        if (!removed) {
            log.info("删除公司配置失败，记录不存在, id: {}", id);
            throw new CommonException(ErrorCodeEnums.DATA_NOT_EXIST);
        }
        log.info("逻辑删除公司配置成功, id: {}", id);
        return BaseResponse.success();
    }

    /**
     * 批量修改公司代付/代收/提现通道配置（统一切换为权重模式）
     *
     * @param batchVO 批量更新参数
     * @return 操作结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public BaseResponse<Void> batchUpdateCorpConfig(BatchUpdateCorpConfigVO batchVO) {
        if (batchVO == null || CollectionUtils.isEmpty(batchVO.getCorporationIds())
                || batchVO.getUpdateType() == null) {
            log.info("批量修改公司配置失败，缺少公司列表或更新类型");
            throw new CommonException(ErrorCodeEnums.PARAM_ERROR);
        }
        if (Objects.equals(ChannelConstant.PAYMENT_TYPE, batchVO.getUpdateType())) {
            corporationConfigMapper.update(null, new LambdaUpdateWrapper<CorporationConfigEntity>() {{
                set(CorporationConfigEntity::getPaymentLimitStatus, PayChannelRouteTypeEnums.WEIGHT.getType());
                set(CorporationConfigEntity::getPaymentChannelId, batchVO.getChannelId());
                set(CorporationConfigEntity::getPaymentChannelConfig, batchVO.getChannelConfigJson());
                in(CorporationConfigEntity::getCorporationId, batchVO.getCorporationIds());
            }});
            log.info("代付批量修改为权重模式完成, corporationIds: {}", batchVO.getCorporationIds());
        } else if (Objects.equals(ChannelConstant.VIRTUAL_TYPE, batchVO.getUpdateType())) {
            corporationConfigMapper.update(null, new LambdaUpdateWrapper<CorporationConfigEntity>() {{
                set(CorporationConfigEntity::getVirtualLimitStatus, PayChannelRouteTypeEnums.WEIGHT.getType());
                set(CorporationConfigEntity::getVirtualChannelId, batchVO.getChannelId());
                set(CorporationConfigEntity::getVirtualChannelConfig, batchVO.getChannelConfigJson());
                in(CorporationConfigEntity::getCorporationId, batchVO.getCorporationIds());
            }});
            log.info("代收批量修改为权重模式完成, corporationIds: {}", batchVO.getCorporationIds());
        } else if (Objects.equals(ChannelConstant.WITHDRAW_TYPE, batchVO.getUpdateType())) {
            corporationConfigMapper.update(null, new LambdaUpdateWrapper<CorporationConfigEntity>() {{
                set(CorporationConfigEntity::getWithdrawChannelId, batchVO.getChannelId());
                set(CorporationConfigEntity::getWithdrawChannelConfig, batchVO.getChannelConfigJson());
                in(CorporationConfigEntity::getCorporationId, batchVO.getCorporationIds());
            }});
            log.info("提现批量修改通道配置完成, corporationIds: {}", batchVO.getCorporationIds());
        } else {
            log.info("批量修改公司配置失败，不支持的 updateType: {}", batchVO.getUpdateType());
            throw new CommonException(ErrorCodeEnums.PARAM_ERROR);
        }
        return BaseResponse.success();
    }

    /**
     * 查询开启代付回调的公司列表
     *
     * @return 开启代付回调的公司列表
     */
    @Override
    public BaseResponse<List<CorporationCallbackVO>> selectPaymentCallbackCorporations() {
        List<CorporationInfoEntity> infoList = corporationInfoMapper.selectList(
                new LambdaQueryWrapper<CorporationInfoEntity>() {{
                    eq(CorporationInfoEntity::getPaymentCallbackStatus, Boolean.TRUE);
                    select(CorporationInfoEntity::getId, CorporationInfoEntity::getName);
                    orderByAsc(CorporationInfoEntity::getId);
                }});
        if (CollectionUtils.isEmpty(infoList)) {
            log.info("查询开启代付回调的公司列表完成，结果为空");
            return BaseResponse.success(Collections.emptyList());
        }
        List<CorporationCallbackVO> result = new ArrayList<>(infoList.size());
        for (CorporationInfoEntity info : infoList) {
            result.add(new CorporationCallbackVO(info.getId(), info.getName()));
        }
        log.info("查询开启代付回调的公司列表完成，命中数量: {}", result.size());
        return BaseResponse.success(result);
    }

    /**
     * 批量保存开启代付回调的公司（全量覆盖：先全关，再开启传入公司）
     *
     * @param corporationIds 选中的公司 ID 列表
     * @return 操作结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public BaseResponse<Void> batchEnablePaymentCallback(List<Integer> corporationIds) {
        corporationInfoMapper.update(null, new LambdaUpdateWrapper<CorporationInfoEntity>() {{
            set(CorporationInfoEntity::getPaymentCallbackStatus, Boolean.FALSE);
            eq(CorporationInfoEntity::getPaymentCallbackStatus, Boolean.TRUE);
        }});
        List<Integer> validIds = corporationIds != null
                ? corporationIds.stream().filter(Objects::nonNull).distinct().collect(Collectors.toList())
                : Collections.emptyList();
        if (!CollectionUtils.isEmpty(validIds)) {
            corporationInfoMapper.update(null, new LambdaUpdateWrapper<CorporationInfoEntity>() {{
                set(CorporationInfoEntity::getPaymentCallbackStatus, Boolean.TRUE);
                in(CorporationInfoEntity::getId, validIds);
            }});
            log.info("全量保存代付回调公司配置完成，开启公司 IDs: {}", validIds);
        } else {
            log.info("全量保存代付回调公司配置完成，已关闭全部公司代付回调");
        }
        return BaseResponse.success();
    }

    /**
     * 填充配置默认值并反序列化 JSON 通道配置列表
     *
     * @param corpConfig 公司配置实体
     */
    private void fillDefaultAndParseConfigLists(CorporationConfigEntity corpConfig) {
        if (corpConfig.getPaymentLimitStatus() == null) {
            corpConfig.setPaymentLimitStatus(PayChannelRouteTypeEnums.WEIGHT.getType());
        }
        if (corpConfig.getVirtualLimitStatus() == null) {
            corpConfig.setVirtualLimitStatus(PayChannelRouteTypeEnums.WEIGHT.getType());
        }
        if (corpConfig.getCollectionSpecificBankStatus() == null) {
            corpConfig.setCollectionSpecificBankStatus(Boolean.FALSE);
        }
        if (corpConfig.getQrMessageFixedStatus() == null) {
            corpConfig.setQrMessageFixedStatus(Boolean.TRUE);
        }
        if (corpConfig.getQrMessageFixedValue() == null) {
            corpConfig.setQrMessageFixedValue(DEFAULT_QR_MESSAGE_VALUE);
        }
        if (StrUtil.isNotBlank(corpConfig.getPaymentChannelConfig())) {
            corpConfig.setPaymentChannelConfigList(
                    JSON.parseArray(corpConfig.getPaymentChannelConfig(), ChannelConfigBO.class));
        }
        if (StrUtil.isNotBlank(corpConfig.getPaymentLimitChannelConfig())) {
            corpConfig.setPaymentLimitChannelConfigList(
                    JSON.parseArray(corpConfig.getPaymentLimitChannelConfig(), ChannelConfigBO.class));
        }
        if (StrUtil.isNotBlank(corpConfig.getVirtualChannelConfig())) {
            corpConfig.setVirtualChannelConfigList(
                    JSON.parseArray(corpConfig.getVirtualChannelConfig(), ChannelConfigBO.class));
        }
        if (StrUtil.isNotBlank(corpConfig.getWithdrawChannelConfig())) {
            corpConfig.setWithdrawChannelConfigList(
                    JSON.parseArray(corpConfig.getWithdrawChannelConfig(), ChannelConfigBO.class));
        }
        if (StrUtil.isNotBlank(corpConfig.getVirtualLimitChannelConfig())) {
            corpConfig.setVirtualLimitChannelConfigList(
                    JSON.parseArray(corpConfig.getVirtualLimitChannelConfig(), ChannelConfigBO.class));
        }
        if (StrUtil.isNotBlank(corpConfig.getBankChannelConfig())) {
            corpConfig.setBankChannelConfigList(
                    JSON.parseArray(corpConfig.getBankChannelConfig(), BankChannelConfig.class));
        }
    }

    /**
     * 校验虚拟卡与二维码有效期范围（分钟，1 ~ 600000）
     *
     * @param corpConfig 公司配置实体
     */
    private void validateExpireMinutes(CorporationConfigEntity corpConfig) {
        validateMinutesRange(corpConfig.getVcExpireMinutes());
        validateMinutesRange(corpConfig.getQrExpireMinutes());
    }

    /**
     * 校验单个分钟数是否处于合法闭区间内
     *
     * @param minutes 分钟数（为空时跳过校验）
     */
    private void validateMinutesRange(Integer minutes) {
        if (minutes == null) {
            return;
        }
        if (minutes < MIN_EXPIRE_MINUTES || minutes > MAX_EXPIRE_MINUTES) {
            log.info("有效期参数超出允许范围, minutes: {}", minutes);
            throw new CommonException(ErrorCodeEnums.PARAM_ERROR);
        }
    }
}
