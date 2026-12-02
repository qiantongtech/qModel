/*
 * This file is part of qModel.
 *
 * Copyright (c) 2025-present Jiangsu Qiantong Technology Co., Ltd.
 *
 * Use, reproduction, modification, and distribution of this file are
 * subject to the terms of the LICENSE file in the project root directory.
 *
 * For both commercial and non-commercial use, you must comply with the
 * requirements in LICENSE to retain the qModel logo, copyright notices,
 * license notices, and attribution information. Any removal, concealment,
 * obscuring, replacement, or modification of such marks or notices requires
 * a separate commercial license obtained in advance from
 * Jiangsu Qiantong Technology Co., Ltd.
 *
 * When reproducing, modifying, or distributing this file or derivative
 * source code, you must retain this file header notice in its entirety.
 *
 * This notice is a summary of the license terms. The LICENSE file governs
 * the specific rights and obligations.
 *
 * Commercial licensing inquiries: `https://docs.qmodel.tech/business/policy.html`
 */

package tech.qiantong.qmodel.module.model.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 入库流量计算实体
 */
@Data
public class InboundFlow {

    private Date startTime; // 开始时间

    private String type; // 计算类型；0：实时计算；1：模拟计算

    private BigDecimal avgRainfall; // 面均雨量

    private Integer rainfallLast; // 降雨历时

    private BigDecimal waterLevel; // 初始库水位

    private BigDecimal outFlow; // 初始出库流量

    private BigDecimal rainfall1; // 输入-近1小时降雨量

    private BigDecimal rainfall3; // 输入-近3小时降雨量

    private BigDecimal rainfall6; // 输入-近6小时降雨量

    private BigDecimal rainfall12; // 输入-近12小时降雨量

    private BigDecimal rainfall24; // 输入-近24小时降雨量

    private BigDecimal rainfall48; // 输入-近48小时降雨量

    private BigDecimal rainfall120; // 输入-近120小时降雨量

    private BigDecimal rainfallOther; // 其他

    // 设定默认值
    public InboundFlow() {
        this.rainfall1 = new BigDecimal("0.072847977");
        this.rainfall3 = new BigDecimal("0.162257746");
        this.rainfall6 = new BigDecimal("-0.167724418");
        this.rainfall12 = new BigDecimal("0.720720906");
        this.rainfall24 = new BigDecimal("-0.656641586");
        this.rainfall48 = new BigDecimal("0.054752314");
        this.rainfall120 = new BigDecimal("0.095210096");
        this.rainfallOther = new BigDecimal("3.685260631");
    }
}
