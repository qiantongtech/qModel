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

package tech.qiantong.qmodel.module.model.controller.admin.buildLog.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import tech.qiantong.qmodel.common.core.domain.BaseEntity;

/**
 * 构建日志 创建/修改 Request VO model_build_log
 *
 * @author qModel
 * @date 2026-07-14
 */
@Schema(description = "构建日志 Response VO")
@Data
public class ModelBuildLogSaveReqVO extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "ID")
    private Long id;

    @Schema(description = "模型文件id", example = "")
    @NotNull(message = "模型文件id不能为空")
    private Long resourceId;

    @Schema(description = "模型id", example = "")
    private Long modelId;

    @Schema(description = "模型名称", example = "")
    @NotBlank(message = "模型名称不能为空")
    @Size(max = 128, message = "模型名称长度不能超过128个字符")
    private String modelName;

    @Schema(description = "版本号", example = "")
    private String modelVersion;

    @Schema(description = "构建类型", example = "")
    @NotBlank(message = "构建类型不能为空")
    private String buildType;

    @Schema(description = "构建状态", example = "")
    @NotBlank(message = "构建状态不能为空")
    private String status;

    @Schema(description = "开始时间", example = "")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    @Schema(description = "结束时间", example = "")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    @Schema(description = "执行耗时", example = "")
    private Long duration;

    @Schema(description = "已存在的依赖包列表JSON", example = "")
    @NotBlank(message = "已存在的依赖包列表JSON不能为空")
    private String installedPackages;

    @Schema(description = "缺失失败的依赖包列表JSON", example = "")
    @NotBlank(message = "缺失失败的依赖包列表JSON不能为空")
    private String missingPackages;

    @Schema(description = "安装失败的依赖包列表JSON", example = "")
    @NotBlank(message = "安装失败的依赖包列表JSON不能为空")
    private String failedPackages;

    @Schema(description = "dockerFile内容", example = "")
    @NotBlank(message = "dockerFile内容不能为空")
    private String dockerfileContent;

    @Schema(description = "构建日志", example = "")
    @NotBlank(message = "构建日志不能为空")
    private String buildLog;

    @Schema(description = "错误日志", example = "")
    @NotBlank(message = "错误日志不能为空")
    private String errorMessage;

    @Schema(description = "requirements.txt 内容", example = "")
    @NotBlank(message = "requirements.txt 内容不能为空")
    private String requirements;

    @Schema(description = "备注", example = "")
    @NotBlank(message = "备注不能为空")
    @Size(max = 512, message = "备注长度不能超过512个字符")
    private String remark;


}
