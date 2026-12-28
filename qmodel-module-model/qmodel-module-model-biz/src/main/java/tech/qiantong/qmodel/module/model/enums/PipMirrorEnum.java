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

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * PIP 镜像源枚举
 * 按优先级排序，当前面的镜像源失败时自动尝试下一个
 *
 * @author qModel
 * @date 2026-07-16
 */
@Getter
@AllArgsConstructor
public enum PipMirrorEnum {

    TSINGHUA("tsinghua", "https://pypi.tuna.tsinghua.edu.cn/simple", "清华镜像", 1),
    ALIYUN("aliyun", "https://mirrors.aliyun.com/pypi/simple", "阿里云镜像", 2),
    HUAWEI("huawei", "https://repo.huaweicloud.com/repository/pypi/simple", "华为云镜像", 3),
    DOUBAN("douban", "https://pypi.douban.com/simple", "豆瓣镜像", 4),
    OFFICIAL("official", "https://pypi.org/simple", "官方源", 5);

    private final String code;
    private final String url;
    private final String desc;
    private final Integer priority;

    public static List<String> getMirrorUrls() {
        return Arrays.stream(values())
                .sorted((a, b) -> a.getPriority().compareTo(b.getPriority()))
                .map(PipMirrorEnum::getUrl)
                .collect(Collectors.toList());
    }

    public static PipMirrorEnum getByCode(String code) {
        for (PipMirrorEnum mirrorEnum : values()) {
            if (mirrorEnum.getCode().equals(code)) {
                return mirrorEnum;
            }
        }
        return null;
    }
}
