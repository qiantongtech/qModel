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

package tech.qiantong.qmodel.module.model.controller.admin.calc.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import tech.qiantong.qmodel.common.core.page.PageParam;

/**
 * 模型计算任务 Request VO 对象 model_calc
 *
 * @author qModel
 * @date 2026-07-27
 */
@Schema(description = "模型计算任务 Request VO")
@Data
public class ModelCalcPageReqVO extends PageParam {

    private static final long serialVersionUID = 1L;
    @Schema(description = "ID", example = "")
    private Long id;
    @Schema(description = "租户/公司ID", example = "")
    private Long companyId;

    @Schema(description = "计算编码", example = "")
    private String code;

    @Schema(description = "任务名称", example = "")
    private String name;

    @Schema(description = "模型分类ID", example = "")
    private Long classifyId;

    @Schema(description = "模型分类名称", example = "")
    private String classifyName;

    @Schema(description = "关联模型ID", example = "")
    private Long modelId;

    @Schema(description = "模型名称", example = "")
    private String modelName;

    @Schema(description = "模型版本号", example = "")
    private String modelVersion;

    @Schema(description = "模型版本ID", example = "")
    private Long modelVersionId;

    @Schema(description = "描述", example = "")
    private String description;

    @Schema(description = "输入参数(JSON格式)", example = "")
    private String inputParams;

    @Schema(description = "输出结果(JSON格式)", example = "")
    private String outputResult;

    @Schema(description = "开始时间", example = "")
    private Date startTime;

    @Schema(description = "结束时间", example = "")
    private Date endTime;

    @Schema(description = "耗时(毫秒)", example = "")
    private Long duration;

    @Schema(description = "计算状态:0-待执行,1-运行中,2-计算成功,3-计算失败,4-已终止,5-排队中", example = "")
    private Integer status;

    @Schema(description = "超时时间(秒)", example = "")
    private Long timeoutSeconds;

    @Schema(description = "已重试次数", example = "")
    private Long retryCount;

    @Schema(description = "最大重试次数", example = "")
    private Long maxRetryCount;

    @Schema(description = "优先级:1-高,2-中,3-低", example = "")
    private Integer priority;

    @Schema(description = "错误信息", example = "")
    private String errorMessage;

    @Schema(description = "文件或接口资源ID", example = "")
    private Long resourceId;

    @Schema(description = "接入方式: 0-API接口, 1-Python本地", example = "")
    private Integer calcType;




}
