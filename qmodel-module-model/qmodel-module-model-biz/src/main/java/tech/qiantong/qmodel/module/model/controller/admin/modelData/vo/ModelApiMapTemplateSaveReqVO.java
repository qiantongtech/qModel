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

package tech.qiantong.qmodel.module.model.controller.admin.modelData.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 数据API字段映射模板保存请求
 */
@Schema(description = "数据API字段映射模板保存请求")
@Data
public class ModelApiMapTemplateSaveReqVO {

    @Schema(description = "数据API ID")
    private Long apiId;

    @Schema(description = "计算任务ID（为空表示模型侧共享模板，非空表示任务私有副本）")
    private Long calcId;

    @Schema(description = "模型ID（传入时同步保存模型绑定）")
    private Long modelId;

    @Schema(description = "模板名称")
    private String name;

    @Schema(description = "映射明细")
    private List<Item> items;

    @Data
    public static class Item {
        private String paramKey;
        private String fieldPath;
        private String matchSource;
    }
}
