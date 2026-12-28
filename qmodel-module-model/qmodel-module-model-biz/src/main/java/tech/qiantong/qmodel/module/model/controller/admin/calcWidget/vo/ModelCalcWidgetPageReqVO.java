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

package tech.qiantong.qmodel.module.model.controller.admin.calcWidget.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import tech.qiantong.qmodel.common.core.page.PageParam;

/**
 * 模型计算任务可视化组件配置 Request VO 对象 model_calc_widget
 *
 * @author anivia
 * @date 2026-08-04
 */
@Schema(description = "模型计算任务可视化组件配置 Request VO")
@Data
public class ModelCalcWidgetPageReqVO extends PageParam {

    private static final long serialVersionUID = 1L;
    @Schema(description = "ID", example = "")
    private Long id;
    @Schema(description = "租户/公司ID", example = "")
    private Long companyId;

    @Schema(description = "计算任务ID，关联 model_calc.id", example = "")
    private Long calcId;

    @Schema(description = "关联模型ID，冗余字段", example = "")
    private Long modelId;

    @Schema(description = "组件类型：base64、line、bar、pie 等", example = "")
    private String type;

    @Schema(description = "组件显示标题", example = "")
    private String title;

    @Schema(description = "展示排序", example = "")
    private Long sort;

    @Schema(description = "组件配置JSON", example = "")
    private String config;




}
