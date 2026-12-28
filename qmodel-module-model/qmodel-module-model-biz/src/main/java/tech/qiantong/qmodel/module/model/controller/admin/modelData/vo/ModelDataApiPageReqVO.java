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
import tech.qiantong.qmodel.common.core.page.PageParam;

/**
 * 模型数据API接入 Request VO 对象 model_data_api
 *
 * @author qModel
 * @date 2026-08-19
 */
@Schema(description = "模型数据API接入 Request VO")
@Data
public class ModelDataApiPageReqVO extends PageParam {

    private static final long serialVersionUID = 1L;
    @Schema(description = "ID", example = "")
    private Long id;
    @Schema(description = "API数据名称", example = "")
    private String name;

    @Schema(description = "关联模型ID", example = "")
    private Long modelId;

    @Schema(description = "API类型：Chat Completion、Text Generation等", example = "")
    private String apiType;

    @Schema(description = "接口地址", example = "")
    private String apiUrl;

    @Schema(description = "请求方式：GET、POST、PUT、DELETE", example = "")
    private String requestMethod;

    @Schema(description = "请求内容类型", example = "")
    private String contentType;

    @Schema(description = "超时时间(秒)", example = "")
    private Long timeoutSeconds;

    @Schema(description = "鉴权类型：none、key(固定)、token(动态)", example = "")
    private String authType;

    @Schema(description = "鉴权方式：apiKey、bearer", example = "")
    private String authMethod;

    @Schema(description = "注入位置：header、query", example = "")
    private String authInjectPos;

    @Schema(description = "鉴权键名", example = "")
    private String authKeyName;

    @Schema(description = "Token前缀", example = "")
    private String authTokenPrefix;

    @Schema(description = "固定Token值/APIKey", example = "")
    private String authTokenValue;

    @Schema(description = "动态获取Token方式", example = "")
    private String authDynMethod;

    @Schema(description = "动态获取Token地址", example = "")
    private String authDynUrl;

    @Schema(description = "动态获取Token请求头(JSON)", example = "")
    private String authDynHeaders;

    @Schema(description = "动态获取TokenQuery参数(JSON)", example = "")
    private String authDynParams;

    @Schema(description = "动态获取Token请求体(JSON)", example = "")
    private String authDynBody;

    @Schema(description = "Token提取路径(JSONPath)", example = "")
    private String authExtractPath;

    @Schema(description = "请求参数模板", example = "")
    private String requestTemplate;

    @Schema(description = "批量请求参数", example = "")
    private String batchParams;

    @Schema(description = "入参JSONSchema定义", example = "")
    private String inputSchema;

    @Schema(description = "出参JSONSchema定义", example = "")
    private String outputSchema;

    @Schema(description = "描述", example = "")
    private String description;

    @Schema(description = "更新人ID", example = "")
    private Long updaterId;

}
