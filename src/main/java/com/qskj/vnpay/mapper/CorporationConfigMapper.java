package com.qskj.vnpay.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.qskj.vnpay.entity.CorporationConfigEntity;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * 公司配置信息 Mapper 接口
 */
@Repository
public interface CorporationConfigMapper extends BaseMapper<CorporationConfigEntity> {

    /**
     * 联表查询公司主表与公司配置信息
     *
     * @param corpId 公司 ID
     * @return 公司配置详情实体
     */
    CorporationConfigEntity selectCorporationConfig(@Param("corpId") Integer corpId);

    /**
     * 按公司 ID 查询单条配置记录
     *
     * @param corporationId 公司 ID
     * @return 公司配置实体
     */
    default CorporationConfigEntity selectByCorpId(Integer corporationId) {
        return selectOne(new LambdaQueryWrapper<CorporationConfigEntity>() {{
            eq(CorporationConfigEntity::getCorporationId, corporationId);
        }});
    }
}
