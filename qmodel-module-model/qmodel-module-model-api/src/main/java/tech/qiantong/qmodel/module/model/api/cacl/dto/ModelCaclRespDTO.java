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

package tech.qiantong.qmodel.module.model.api.cacl.dto;

import lombok.Data;

import java.util.Date;

/**
 * 模型计算重构 DTO 对象 MODEL_CACL_RECONSTITUTION
 *
 * @author qModel
 * @date 2026-01-12
 */
@Data
public class ModelCaclRespDTO {

    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long ID;

    /** 企业id */
    private Long companyId;

    /** 计算编码 */
    private String CODE;

    /** 计算名称 */
    private String NAME;

    /** 模型id */
    private Long modelId;

    /** 模型名称 */
    private String modelName;

    /** 模型版本 */
    private String modelVersion;

    /** 开始时间 */
    private Date startTime;

    /** 结束时间 */
    private Date endTime;

    /** 计算状态 */
    private Long STATUS;

    /** 模型输入内容 */
    private String inputContent;

    /** 模型输出内容 */
    private String outputContent;

    /** 是否有效 0：无效，1：有效 */
    private Boolean validFlag;

    /** 删除标志 1：已删除，0：未删除 */
    private Boolean delFlag;

    /** 文件或接口地址id */
    private Long addressId;

    /** 判断是文件的id还是地址的id，0:文件，1：接口 */
    private Long addressType;

    /** 文件计算的历史方案id */
    private Long mpProgrammeId;


}
