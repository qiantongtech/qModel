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

package tech.qiantong.qmodel.module.model.controller.admin.config.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import tech.qiantong.qmodel.common.core.domain.BaseEntity;

/**
 * 模型配置详情 创建/修改 Request VO model_config
 *
 * @author anivia
 * @date 2026-07-07
 */
@Schema(description = "模型配置详情 Response VO")
@Data
public class ModelConfigSaveReqVO extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "ID")
    private Long id;

    @Schema(description = "企业ID", example = "")
    private Long companyId;

    @Schema(description = "关联模型ID", example = "")
    private Long modelId;

    @Schema(description = "模型版本号", example = "")
    private String modelVersion;

    @Schema(description = "业务接口地址", example = "")
    @NotBlank(message = "业务接口地址不能为空")
    private String apiUrl;

    @Schema(description = "请求方式", example = "")
    @NotBlank(message = "请求方式不能为空")
    private String requestMethod;

    @Schema(description = "请求内容类型例", example = "")
    @NotBlank(message = "请求内容类型例不能为空")
    private String contentType;

    @Schema(description = "超时时间单位秒", example = "")
    private Long timeoutSeconds;

    @Schema(description = "鉴权类型", example = "")
    private String authType;

    @Schema(description = "鉴权方式（bearer / apiKey）", example = "bearer")
    private String authMethod;

    @Schema(description = "注入位置", example = "")
    private String authInjectPosition;

    @Schema(description = "鉴权键名例", example = "")
    private String authKeyName;

    @Schema(description = "Token前缀", example = "")
    private String authTokenPrefix;

    @Schema(description = "固定Token值或APIKey", example = "")
    private String authTokenValue;

    @Schema(description = "获取Token方式", example = "")
    private String authDynamicMethod;

    @Schema(description = "获取Token的URL地址", example = "")
    private String authDynamicUrl;

    @Schema(description = "获取Token时的请求头", example = "")
    private String authDynamicHeaders;

    @Schema(description = "获取Token时的Query参数", example = "")
    private String authDynamicParams;

    @Schema(description = "获取Token的请求体", example = "")
    private String authDynamicBody;

    @Schema(description = "Token提取路径", example = "")
    private String authExtractPath;

    @Schema(description = "入参JSONSchema定义", example = "")
    private String inputSchema;

    @Schema(description = "出参JSONSchema定义", example = "")
    private String outputSchema;

    @Schema(description = "备注", example = "")
    private String remark;


}
