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

package tech.qiantong.qmodel.module.model.controller.admin.model.vo;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Map;

/**
 * 模型执行参数
 *
 * @author anivia
 * @date 2026-07-30
 */
@Data
public class ModelExecuteVO {
    /**
     * 模型编号
     */
    @NotBlank(message = "模型编码不能为空")
    String modelCode;

    /**
     * 模型执行参数
     */
    Map<String,Object> param;
}
