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

package tech.qiantong.qmodel.module.model.api.modelReconstitution.dto;

import lombok.Data;

import java.util.Date;

/**
 * 模型库重构 DTO 对象 MODEL_RECONSTITUTION
 *
 * @author qModel
 * @date 2026-01-12
 */
@Data
public class ModelReconstitutionRespDTO {

    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 企业id */
    private Long companyId;

    /** 模型名称 */
    private String name;

    /** 模型分类 */
    private Long classifyId;

    /** 是否预置 */
    private Long builtin;

    /** 接入方式 */
    private Integer accessMode;

    /** 请求方式 */
    private Integer requestMethod;

    /** 接口和文件的地址 */
    private String interfaceorfileAddress;

    /** 版本id */
    private Long versionId;

    /** 是否发布 */
    private Long whetherPublish;

    /** 发布时间 */
    private Date publishTime;

    /** 删除标志 */
    private Boolean delFlag;

    /** 接口的端口号 */
    private String port;

    /** 文件名称 */
    private String filename;

    /** 可执行文件相对路径 */
    private String runnableFileAddress;


}
