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

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 模型配置测试调用 Request VO
 *
 * @author anivia
 * @date 2026-07-07
 */
@Schema(description = "模型配置测试调用 Request VO")
@Data
public class ModelConfigTestReqVO {

    @Schema(description = "业务接口地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://api.example.com/chat")
    @NotBlank(message = "业务接口地址不能为空")
    private String apiUrl;

    @Schema(description = "请求方式", requiredMode = Schema.RequiredMode.REQUIRED, example = "POST")
    @NotBlank(message = "请求方式不能为空")
    private String requestMethod;

    @Schema(description = "请求内容类型", example = "application/json")
    private String contentType;

    @Schema(description = "超时时间单位秒", example = "30")
    private Long timeoutSeconds;

    @Schema(description = "鉴权类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "NONE")
    @NotBlank(message = "鉴权类型不能为空")
    private String authType;

    @Schema(description = "鉴权方式（bearer / apiKey）", example = "bearer")
    private String authMethod;

    @Schema(description = "注入位置", example = "Header")
    private String authInjectPosition;

    @Schema(description = "鉴权键名例", example = "Authorization")
    private String authKeyName;

    @Schema(description = "Token前缀", example = "Bearer ")
    private String authTokenPrefix;

    @Schema(description = "固定Token值或APIKey", example = "sk-xxxxxx")
    private String authTokenValue;

    @Schema(description = "获取Token方式", example = "POST")
    private String authDynamicMethod;

    @Schema(description = "获取Token的URL地址", example = "https://auth.example.com/token")
    private String authDynamicUrl;

    @Schema(description = "获取Token时的请求头", example = "{\"Content-Type\": \"application/json\"}")
    private String authDynamicHeaders;

    @Schema(description = "获取Token时的Query参数", example = "{\"grant_type\": \"password\", \"username\": \"xxx\"}")
    private String authDynamicParams;

    @Schema(description = "获取Token的请求体", example = "{\"appKey\": \"xxx\", \"appSecret\": \"yyy\"}")
    private String authDynamicBody;

    @Schema(description = "Token提取路径", example = "data.access_token")
    private String authExtractPath;

    @Schema(description = "测试请求体", example = "{\"name\": \"测试\"}")
    private String testBody;

    @Schema(description = "入参 Schema")
    private String inputSchema;

    @TableField(exist = false)
    private Long modelId;

    @Schema(description = "模型版本", example = "")
    private String modelVersion;

    @TableField(exist = false)
    private String modelName;

}
