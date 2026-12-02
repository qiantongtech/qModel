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

package tech.qiantong.qmodel.module.model.controller.admin.operate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import tech.qiantong.qmodel.common.core.page.PageParam;

/**
 * 模型历史管理 Request VO 对象 MODEL_OPERATE
 *
 * @author qModel
 * @date 2026-01-09
 */
@Schema(description = "模型历史管理 Request VO")
@Data
public class ModelOperatePageReqVO extends PageParam {

    private static final long serialVersionUID = 1L;

    @Schema(description = "企业id", example = "")
    private Long companyId;

    @Schema(description = "操作模块", example = "")
    private String moduleName;

    @Schema(description = "操作类型", example = "")
    private Long type;

    @Schema(description = "操作内容", example = "")
    private String content;

    @Schema(description = "请求方式", example = "")
    private String method;

    @Schema(description = "请求参数", example = "")
    private String reqContent;

    @Schema(description = "返回参数", example = "")
    private String respContent;

    @Schema(description = "操作地址(Ip)", example = "")
    private String ip;

    @Schema(description = "操作地点", example = "")
    private String address;

    @Schema(description = "操作状态", example = "")
    private Integer status;




}
