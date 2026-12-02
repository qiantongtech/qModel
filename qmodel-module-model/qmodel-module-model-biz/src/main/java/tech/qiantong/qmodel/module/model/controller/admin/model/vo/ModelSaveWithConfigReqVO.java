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
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigSaveReqVO;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 模型基础信息 + 配置详情 合并保存 Request VO
 *
 * @author anivia
 * @date 2026-07-07
 */
@Schema(description = "模型基础信息 + 配置详情 合并保存 Request VO")
@Data
public class ModelSaveWithConfigReqVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "模型基础信息", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "模型基础信息不能为空")
    @Valid
    private ModelSaveReqVO model;

    @Schema(description = "模型配置详情")
    @Valid
    private ModelConfigSaveReqVO config;

}
