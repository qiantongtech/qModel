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

package tech.qiantong.qmodel.module.model.api.calc.dto;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

/**
 * 模型计算任务 DTO 对象 model_calc
 *
 * @author qModel
 * @date 2026-07-27
 */
@Data
public class ModelCalcRespDTO {

    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 租户/公司ID */
    private Long companyId;

    /** 计算编码 */
    private String code;

    /** 任务名称 */
    private String name;

    /** 模型分类ID */
    private Long classifyId;

    /** 模型分类名称 */
    private String classifyName;

    /** 关联模型ID */
    private Long modelId;

    /** 模型名称 */
    private String modelName;

    /** 模型版本号 */
    private String modelVersion;

    /** 模型版本ID */
    private Long modelVersionId;

    /** 描述 */
    private String description;

    /** 输入参数(JSON格式) */
    private String inputParams;

    /** 输出结果(JSON格式) */
    private String outputResult;

    /** 开始时间 */
    private Date startTime;

    /** 结束时间 */
    private Date endTime;

    /** 耗时(毫秒) */
    private Long duration;

    /** 计算状态:0-待执行,1-运行中,2-计算成功,3-计算失败,4-已终止,5-排队中 */
    private Integer status;

    /** 超时时间(秒) */
    private Long timeoutSeconds;

    /** 已重试次数 */
    private Long retryCount;

    /** 最大重试次数 */
    private Long maxRetryCount;

    /** 优先级:1-高,2-中,3-低 */
    private Integer priority;

    /** 错误信息 */
    private String errorMessage;

    /** 文件或接口资源ID */
    private Long resourceId;

    /** 接入方式: 0-API接口, 1-Python本地 */
    private Integer calcType;

    /** 是否有效 */
    private Boolean validFlag;

    /** 删除标志 */
    private Boolean delFlag;


}
