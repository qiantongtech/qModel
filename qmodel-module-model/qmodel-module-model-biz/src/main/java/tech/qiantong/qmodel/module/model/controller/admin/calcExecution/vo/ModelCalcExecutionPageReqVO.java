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

package tech.qiantong.qmodel.module.model.controller.admin.calcExecution.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import tech.qiantong.qmodel.common.core.page.PageParam;

/**
 * 模型计算执行记录 Request VO 对象 model_calc_execution
 *
 * @author qModel
 * @date 2026-07-28
 */
@Schema(description = "模型计算执行记录 Request VO")
@Data
public class ModelCalcExecutionPageReqVO extends PageParam {

    private static final long serialVersionUID = 1L;
    @Schema(description = "ID", example = "")
    private Long id;
    @Schema(description = "计算任务ID", example = "")
    private Long calcId;

    @Schema(description = "模型id", example = "")
    private Long modelId;

    @Schema(description = "模型名称", example = "")
    private String modelName;

    @Schema(description = "计算任务名称", example = "")
    private String calcName;

    @Schema(description = "执行批次号", example = "")
    private String executionNo;

    @Schema(description = "执行模式：1-手动触发 2-定时调度 3-重试执行", example = "")
    private Integer executionMode;

    @Schema(description = "执行状态：0-待执行 1-运行中 2-成功 3-失败 4-终止 5-排队中", example = "")
    private Integer status;

    @Schema(description = "开始时间", example = "")
    private Date startTime;

    @Schema(description = "结束时间", example = "")
    private Date endTime;

    @Schema(description = "耗时(毫秒)", example = "")
    private Long duration;

    @Schema(description = "输入参数快照(JSON，记录执行时的实际参数)", example = "")
    private String inputParams;

    @Schema(description = "输出结果(JSON)", example = "")
    private String outputResult;

    @Schema(description = "执行日志", example = "")
    private String executionLog;

    @Schema(description = "错误信息", example = "")
    private String errorMessage;

    @Schema(description = "当前重试次数", example = "")
    private Long retryCount;

    @Schema(description = "资源使用情况(JSON，如CPU、内存、GPU使用)", example = "")
    private String resourceUsage;




}
