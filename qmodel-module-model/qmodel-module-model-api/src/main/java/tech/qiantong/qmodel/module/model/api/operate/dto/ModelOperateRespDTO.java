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

package tech.qiantong.qmodel.module.model.api.operate.dto;

import lombok.Data;

/**
 * 模型历史管理 DTO 对象 MODEL_OPERATE
 *
 * @author qModel
 * @date 2026-01-09
 */
@Data
public class ModelOperateRespDTO {

    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 企业id */
    private Long companyId;

    /** 操作模块 */
    private String moduleName;

    /** 操作类型 */
    private Long type;

    /** 操作内容 */
    private String content;

    /** 请求方式 */
    private String method;

    /** 请求参数 */
    private String reqContent;

    /** 返回参数 */
    private String respContent;

    /** 操作地址(Ip) */
    private String ip;

    /** 操作地点 */
    private String address;

    /** 操作状态 */
    private Integer status;

    /** 是否有效 0：无效，1：有效 */
    private Boolean validFlag;

    /** 删除标志 1：已删除，0：未删除 */
    private Boolean delFlag;


}
