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

package tech.qiantong.qmodel.module.model.api.calcWidget.dto;

import lombok.*;

/**
 * 模型计算任务可视化组件配置 DTO 对象 model_calc_widget
 *
 * @author anivia
 * @date 2026-08-04
 */
@Data
public class ModelCalcWidgetRespDTO {

    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 租户/公司ID */
    private Long companyId;

    /** 计算任务ID，关联 model_calc.id */
    private Long calcId;

    /** 关联模型ID，冗余字段 */
    private Long modelId;

    /** 组件类型：base64、line、bar、pie 等 */
    private String type;

    /** 组件显示标题 */
    private String title;

    /** 展示排序 */
    private Long sort;

    /** 组件配置JSON */
    private String config;

    /** 是否有效 */
    private Boolean validFlag;

    /** 删除标志 */
    private Boolean delFlag;


}
