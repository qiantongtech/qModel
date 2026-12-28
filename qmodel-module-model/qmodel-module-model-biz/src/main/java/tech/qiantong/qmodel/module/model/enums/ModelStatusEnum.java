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

package tech.qiantong.qmodel.module.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 模型状态枚举
 *
 * @author qModel
 * @date 2026-07-16
 */
@Getter
@AllArgsConstructor
public enum ModelStatusEnum {

    BUILDING("0", "部署中"),
    BUILD_SUCCESS("1", "构建成功"),
    BUILD_FAILED("2", "构建失败"),
    CUT_IN("3", "已接入"),
    AUDITING("4", "审核中"),
    PUBLISHED("5", "已发布"),
    AUDIT_FAILED("6", "审核拒绝"),
    OFFLINE("7", "已下线"),
    ;

    private final String status;
    private final String desc;

    public static ModelStatusEnum getByStatus(String status) {
        for (ModelStatusEnum statusEnum : values()) {
            if (statusEnum.getStatus().equals(status)) {
                return statusEnum;
            }
        }
        return null;
    }

    public String getValue() {
        return status;
    }
}
