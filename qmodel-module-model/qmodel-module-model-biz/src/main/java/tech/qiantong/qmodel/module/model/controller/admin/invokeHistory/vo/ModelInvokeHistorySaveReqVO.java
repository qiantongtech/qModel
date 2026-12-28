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

package tech.qiantong.qmodel.module.model.controller.admin.invokeHistory.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import tech.qiantong.qmodel.common.core.domain.BaseEntity;

/**
 * 模型调用历史记录 创建/修改 Request VO model_invoke_history
 *
 * @author qmodel
 * @date 2026-07-14
 */
@Schema(description = "模型调用历史记录 Response VO")
@Data
public class ModelInvokeHistorySaveReqVO extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "ID")
    private Long id;

    @Schema(description = "模型id", example = "")
    @NotNull(message = "模型id不能为空")
    private Long modelId;

    @Schema(description = "模型名称", example = "")
    @NotBlank(message = "模型名称不能为空")
    @Size(max = 128, message = "模型名称长度不能超过128个字符")
    private String modelName;

    @Schema(description = "模型配置资源id", example = "")
    private Long resourceId;

    @Schema(description = "版本号", example = "")
    private String modelVersion;

    @Schema(description = "请求方式", example = "")
    @NotBlank(message = "请求方式不能为空")
    private String requestMethod;

    @Schema(description = "调用类型", example = "")
    @NotBlank(message = "调用类型不能为空")
    private String invokeType;

    @Schema(description = "输入参数", example = "")
    @NotBlank(message = "输入参数不能为空")
    private String inputParams;

    @Schema(description = "输出结果", example = "")
    @NotBlank(message = "输出结果不能为空")
    private String outputResult;

    @Schema(description = "开始时间", example = "")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    @Schema(description = "结束时间", example = "")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    @Schema(description = "执行耗时", example = "")
    private Long duration;

    @Schema(description = "错误信息", example = "")
    @NotBlank(message = "错误信息不能为空")
    private String errorMessage;

    @Schema(description = "调用状态", example = "")
    @NotBlank(message = "调用状态不能为空")
    private String status;

    @Schema(description = "客户端操作IP", example = "")
    @NotBlank(message = "客户端操作IP不能为空")
    @Size(max = 32, message = "客户端操作IP长度不能超过32个字符")
    private String clientIp;

    @Schema(description = "备注", example = "")
    @NotBlank(message = "备注不能为空")
    @Size(max = 512, message = "备注长度不能超过512个字符")
    private String remark;


}
