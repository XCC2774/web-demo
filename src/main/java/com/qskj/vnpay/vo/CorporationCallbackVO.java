package com.qskj.vnpay.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 公司代付回调配置视图对象
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class CorporationCallbackVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 公司 ID
     */
    private Integer id;

    /**
     * 公司名称
     */
    private String name;
}
