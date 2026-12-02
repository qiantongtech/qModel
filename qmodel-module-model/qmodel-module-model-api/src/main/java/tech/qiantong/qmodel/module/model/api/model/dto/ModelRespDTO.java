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

package tech.qiantong.qmodel.module.model.api.model.dto;

import lombok.*;

/**
 * 模型基础信息 DTO 对象 model
 *
 * @author anivia
 * @date 2026-07-07
 */
@Data
public class ModelRespDTO {

    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 企业ID */
    private Long companyId;

    /** 分类id */
    private Long classifyId;

    /** 名称 */
    private String name;

    /** 编码 */
    private String code;

    /** 接入方式 */
    private String accessType;

    /** 版本号 */
    private String version;

    /** 作者 */
    private String author;

    /** 状态 */
    private String status;

    /** 标签 */
    private String tags;

    /** 描述 */
    private String description;

    /** 是否有效 */
    private Boolean validFlag;

    /** 删除标志 */
    private Boolean delFlag;


}
