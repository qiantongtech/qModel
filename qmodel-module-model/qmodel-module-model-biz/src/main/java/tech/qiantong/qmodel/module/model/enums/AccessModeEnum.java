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

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 访问模式、接入模式枚举
 *
 * @author qModel
 * @date 2026-01-15
 */
public enum AccessModeEnum {
    FILE(0, "文件访问"),
    API_INTERFACE(1, "API接口");

    @EnumValue
    private final Integer value;
    @JsonValue
    private final String label;

    AccessModeEnum(Integer value, String label) {
        this.value = value;
        this.label = label;
    }

    public Integer getValue() {
        return value;
    }

    public String getLabel() {
        return label;
    }

    public static AccessModeEnum getByValue(Integer value) {
        if (value == null) {
            return null;
        }
        for (AccessModeEnum mode : AccessModeEnum.values()) {
            if (mode.getValue().equals(value)) {
                return mode;
            }
        }
        return null;
    }
}
