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

public enum ForecastSchemeTypeEnums {
    RV("0", "河道水情"),
    UW("1","地下水"),
    XX("2","生态流量下泄水")
    ;
    public final String code;
    public final String info;

    ForecastSchemeTypeEnums(String code, String info) {
        this.code = code;
        this.info = info;
    }

    public static ForecastSchemeTypeEnums get(String code) {
        for (ForecastSchemeTypeEnums v : values()) {
            if (v.eq(code)) {
                return v;
            }
        }
        return null;
    }

    // 根据code返回县市名称
    public static ForecastSchemeTypeEnums getName(String info) {
        for (ForecastSchemeTypeEnums v : values()) {
            if (v.like(info)) {
                return v;
            }
        }
        return null;
    }

    public boolean eq(String code) {
        return this.code.equals(code);
    }

    public boolean like(String info) {
        return this.info.equals(info);
    }

    public static String getInfo(String code) {
        return ForecastSchemeTypeEnums.get(code).getInfo();
    }

    public static String getCode(String info) {
        return ForecastSchemeTypeEnums.getName(info).getCode();
    }

    public String getCode() {
        return code;
    }

    public String getInfo() {
        return info;
    }
}
