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

package tech.qiantong.qmodel.pay.utils;

import java.util.Map;

/**
 * 签名验证
 * @author anivia
 */
public class SignatureUtil {

    /**
     * 生成签名字符串。
     * @param parameters 需要签名的参数集合
     * @param secret 签名密钥
     * @return 生成的签名字符串
     */
    public static String generateSignature(Map<String, String> parameters, String secret) {
        // 实现签名生成逻辑
        return "";
    }

    /**
     * 验证签名的有效性。
     * @param parameters 需要验证的参数集合
     * @param signature 传入的签名字符串
     * @param secret 签名密钥
     * @return 如果签名有效返回true，否则返回false
     */
    public static boolean verifySignature(Map<String, String> parameters, String signature, String secret) {
        // 实现签名验证逻辑
        return true;
    }
}
