package com.qskj.vnpay.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qskj.vnpay.base.BaseResponse;
import com.qskj.vnpay.entity.CorporationConfigEntity;
import com.qskj.vnpay.service.ICorporationConfigService;
import com.qskj.vnpay.vo.BatchUpdateCorpConfigVO;
import com.qskj.vnpay.vo.CorporationCallbackVO;
import com.qskj.vnpay.vo.CorporationConfigPageQueryVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 公司配置管理控制器
 */
@RestController
@RequestMapping("/web/corporationConfig")
public class CorporationConfigController {

    @Resource
    private ICorporationConfigService corporationConfigService;

    /**
     * 查询单个公司的配置信息
     *
     * @param corpId 公司 ID
     * @return 公司配置详情
     */
    @GetMapping("/selectCorporationConfig")
    public BaseResponse<CorporationConfigEntity> selectCorporationConfig(@RequestParam Integer corpId) {
        return corporationConfigService.selectCorporationConfig(corpId);
    }

    /**
     * 分页查询公司配置列表
     *
     * @param queryVO 分页条件参数
     * @return 分页结果
     */
    @PostMapping("/page")
    public BaseResponse<Page<CorporationConfigEntity>> page(
            @RequestBody(required = false) CorporationConfigPageQueryVO queryVO) {
        return corporationConfigService.queryCorpConfigPage(queryVO);
    }

    /**
     * 新增公司配置
     *
     * @param corpConfig 公司配置参数
     * @return 新增主键 ID
     */
    @PostMapping("/addCorpConfig")
    public BaseResponse<Integer> addCorpConfig(@RequestBody CorporationConfigEntity corpConfig) {
        return corporationConfigService.addCorpConfig(corpConfig);
    }

    /**
     * 修改单个公司配置
     *
     * @param corpConfig 公司配置参数
     * @return 操作结果
     */
    @PostMapping("/updateCorpConfig")
    public BaseResponse<Void> updateCorpConfig(@RequestBody CorporationConfigEntity corpConfig) {
        return corporationConfigService.updateCorpConfig(corpConfig);
    }

    /**
     * 逻辑删除公司配置
     *
     * @param id 公司配置主键 ID
     * @return 操作结果
     */
    @PostMapping("/deleteCorpConfig")
    public BaseResponse<Void> deleteCorpConfig(@RequestParam Integer id) {
        return corporationConfigService.deleteCorpConfig(id);
    }

    /**
     * 批量修改公司代付/代收/提现通道配置
     *
     * @param batchVO 批量更新参数
     * @return 操作结果
     */
    @PostMapping("/batchUpdateCorpConfig")
    public BaseResponse<Void> batchUpdateCorpConfig(@RequestBody BatchUpdateCorpConfigVO batchVO) {
        return corporationConfigService.batchUpdateCorpConfig(batchVO);
    }

    /**
     * 查询开启代付回调的公司列表
     *
     * @return 开启代付回调的公司列表
     */
    @GetMapping("/selectPaymentCallbackCorporations")
    public BaseResponse<List<CorporationCallbackVO>> selectPaymentCallbackCorporations() {
        return corporationConfigService.selectPaymentCallbackCorporations();
    }

    /**
     * 批量保存开启代付回调的公司（全量覆盖：选中的开启，取消勾选的关闭）
     *
     * @param corporationIds 公司 ID 列表（为空表示全部关闭）
     * @return 操作结果
     */
    @PostMapping("/batchEnablePaymentCallback")
    public BaseResponse<Void> batchEnablePaymentCallback(@RequestBody(required = false) List<Integer> corporationIds) {
        return corporationConfigService.batchEnablePaymentCallback(corporationIds);
    }
}
