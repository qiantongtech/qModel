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

/**
 * 模型接入类型枚举
 *
 * @author qModel
 * @date 2026-07-17
 */
public enum AccessTypeEnum {
    PYTHON("PYTHON", "Python脚本"),
    API("API", "API接口");

    private final String type;
    private final String description;

    AccessTypeEnum(String type, String description) {
        this.type = type;
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public static AccessTypeEnum getByType(String type) {
        if (type == null) {
            return null;
        }
        for (AccessTypeEnum accessType : AccessTypeEnum.values()) {
            if (accessType.getType().equals(type)) {
                return accessType;
            }
        }
        return null;
    }
}
