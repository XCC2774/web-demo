package com.qskj.vnpay.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.qskj.vnpay.base.BaseResponse;
import com.qskj.vnpay.entity.CorporationConfigEntity;
import com.qskj.vnpay.vo.BatchUpdateCorpConfigVO;
import com.qskj.vnpay.vo.CorporationCallbackVO;
import com.qskj.vnpay.vo.CorporationConfigPageQueryVO;

import java.util.List;

/**
 * 公司配置信息服务接口
 */
public interface ICorporationConfigService extends IService<CorporationConfigEntity> {

    /**
     * 查询单个公司的配置信息
     *
     * @param corpId 公司 ID
     * @return 公司配置详情
     */
    BaseResponse<CorporationConfigEntity> selectCorporationConfig(Integer corpId);

    /**
     * 分页查询公司配置列表
     *
     * @param queryVO 分页查询参数
     * @return 分页结果
     */
    BaseResponse<Page<CorporationConfigEntity>> queryCorpConfigPage(CorporationConfigPageQueryVO queryVO);

    /**
     * 新增公司配置
     *
     * @param corpConfig 公司配置实体
     * @return 新增配置主键 ID
     */
    BaseResponse<Integer> addCorpConfig(CorporationConfigEntity corpConfig);

    /**
     * 修改单个公司配置
     *
     * @param corpConfig 公司配置实体
     * @return 操作结果
     */
    BaseResponse<Void> updateCorpConfig(CorporationConfigEntity corpConfig);

    /**
     * 逻辑删除公司配置
     *
     * @param id 公司配置主键 ID
     * @return 操作结果
     */
    BaseResponse<Void> deleteCorpConfig(Integer id);

    /**
     * 批量修改公司代付/代收/提现通道配置
     *
     * @param batchVO 批量更新参数
     * @return 操作结果
     */
    BaseResponse<Void> batchUpdateCorpConfig(BatchUpdateCorpConfigVO batchVO);

    /**
     * 查询开启代付回调的公司列表
     *
     * @return 开启代付回调的公司列表
     */
    BaseResponse<List<CorporationCallbackVO>> selectPaymentCallbackCorporations();

    /**
     * 批量保存开启代付回调的公司（全量覆盖：选中的开启，未选中的关闭）
     *
     * @param corporationIds 选中的公司 ID 列表
     * @return 操作结果
     */
    BaseResponse<Void> batchEnablePaymentCallback(List<Integer> corporationIds);
}
