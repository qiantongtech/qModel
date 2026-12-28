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

package tech.qiantong.qmodel.module.model.service.calc.dto;

import lombok.Data;

/**
 * 执行结果对象
 *
 * @author qModel
 * @date 2026-07-28
 */
@Data
public class ExecutionResult {

    /**
     * 是否成功
     */
    private Boolean success;

    /**
     * 输出结果(JSON)
     */
    private String output;

    /**
     * 错误信息
     */
    private String errorMessage;

    /**
     * 耗时(毫秒)
     */
    private Long duration;

    /**
     * 执行日志
     */
    private String executionLog;

    /**
     * 进程 PID（Python子进程）
     */
    private Long processPid;

    /**
     * 平均 CPU 占用率（%，0-100，单进程视角）
     */
    private Double avgCpuUsagePercent;

    /**
     * 峰值 CPU 占用率（%）
     */
    private Double maxCpuUsagePercent;

    /**
     * 平均物理内存使用（KB）
     */
    private Long avgMemoryKb;

    /**
     * 峰值物理内存使用（KB）
     */
    private Long maxMemoryKb;

    /**
     * 资源采样次数
     */
    private Integer resourceSampleCount;

    /**
     * 资源统计详情（完整 JSON，含 ProcessStats 全量字段）
     */
    private String resourceStatsJson;

}
