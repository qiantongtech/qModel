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

package tech.qiantong.qmodel.module.model.controller.admin.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import tech.qiantong.qmodel.common.core.page.PageParam;

import java.util.List;

/**
 * 模型基础信息 Request VO 对象 model
 *
 * @author anivia
 * @date 2026-07-07
 */
@Schema(description = "模型基础信息 Request VO")
@Data
public class ModelPageReqVO extends PageParam {

    private static final long serialVersionUID = 1L;
    @Schema(description = "ID", example = "")
    private Long id;
    @Schema(description = "企业ID", example = "")
    private Long companyId;

    @Schema(description = "分类id", example = "")
    private Long classifyId;

    @Schema(description = "分类id列表", example = "")
    private List<Long> classifyIdList;

    @Schema(description = "名称", example = "")
    private String name;

    @Schema(description = "编码", example = "")
    private String code;

    @Schema(description = "接入方式", example = "")
    private String accessType;

    @Schema(description = "版本号", example = "")
    private String version;

    @Schema(description = "作者", example = "")
    private String author;

    @Schema(description = "状态", example = "")
    private String status;

    @Schema(description = "标签", example = "")
    private String tags;

    @Schema(description = "描述", example = "")
    private String description;

}
