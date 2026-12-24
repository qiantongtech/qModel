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

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import tech.qiantong.qmodel.common.core.domain.BaseEntity;

/**
 * 模型数据API字段映射明细 创建/修改 Request VO model_api_map_item
 *
 * @author anivia
 * @date 2026-12-22
 */
@Schema(description = "模型数据API字段映射明细 Response VO")
@Data
public class ModelApiMapItemSaveReqVO extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "ID")
    private Long id;

    @Schema(description = "关联数据API映射ID", example = "")
    @NotNull(message = "关联数据API映射ID不能为空")
    private Long mapId;

    @Schema(description = "模型入参名称", example = "")
    @NotBlank(message = "模型入参名称不能为空")
    @Size(max = 128, message = "模型入参名称长度不能超过128个字符")
    private String paramKey;

    @Schema(description = "API返回字段路径", example = "")
    @NotBlank(message = "API返回字段路径不能为空")
    @Size(max = 512, message = "API返回字段路径长度不能超过512个字符")
    private String fieldPath;

    @Schema(description = "匹配方式", example = "")
    @NotBlank(message = "匹配方式不能为空")
    @Size(max = 16, message = "匹配方式长度不能超过16个字符")
    private String matchSource;

    @Schema(description = "备注", example = "")
    @Size(max = 512, message = "备注长度不能超过512个字符")
    private String remark;


}
