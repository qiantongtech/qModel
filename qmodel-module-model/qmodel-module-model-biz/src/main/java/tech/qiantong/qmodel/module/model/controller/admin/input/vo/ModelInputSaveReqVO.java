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

package tech.qiantong.qmodel.module.model.controller.admin.input.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import tech.qiantong.qmodel.common.core.domain.BaseEntity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 模型输入管理 创建/修改 Request VO MODEL_INPUT
 *
 * @author qModel
 * @date 2026-01-09
 */
@Schema(description = "模型输入管理 Response VO")
@Data
public class ModelInputSaveReqVO extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "ID")
    private Long id;

    @Schema(description = "企业Id", example = "")
    private Long companyId;

    @Schema(description = "参数名称", example = "")
    @NotBlank(message = "参数名称不能为空")
    private String name;

    @Schema(description = "英文名称", example = "")
//    @NotBlank(message = "英文名称不能为空")
    private String engName;

    @Schema(description = "参数类型 0:单值，1：多列数值，2：文件", example = "")
    @NotNull(message = "参数类型不能为空")
    private Long type;

    @Schema(description = "所属模型id", example = "")
    private Long modelId;

    @Schema(description = "所属模型名称", example = "")
//    @NotBlank(message = "所属模型名称不能为空")
    private String modelName;

    @Schema(description = "所属模型版本", example = "")
    @NotBlank(message = "所属模型版本不能为空")
    private String modelVersion;

    @Schema(description = "参数说明(描述)", example = "")
    private String description;

    @Schema(description = "参数示例", example = "")
//    @NotBlank(message = "参数示例不能为空")
    private String example;

    @Schema(description = "参数文件", example = "")
    private String paramFile;

    @Schema(description = "参数单值", example = "")
    private String singleContent;

    @Schema(description = "参数多列值", example = "")
    private String multipleContent;

    @Schema(description = "备注", example = "")
    private String remark;

    @Schema(description = "是否可变", example = "")
    @NotNull(message = "是否可变不能为空")
    private Boolean changeFlag;


}
