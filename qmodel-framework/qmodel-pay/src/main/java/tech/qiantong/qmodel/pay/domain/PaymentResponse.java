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

package tech.qiantong.qmodel.pay.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 类表示支付请求的响应数据。
 * 该类包含支付网关返回的结果信息。
 *
 * @author qModel
 */
@Data
@AllArgsConstructor
public class PaymentResponse {

    /**
     * 支付状态，表示支付是否成功或失败。
     * 例如，“SUCCESS”表示成功，“FAILED”表示失败。
     */
    private String status;

    /**
     * 支付跳转链接，用户可以通过此链接完成支付。
     * 对于需要用户跳转的支付方式（如PC网页支付），此链接尤为重要。
     */
    private String paymentUrl;

    /**
     * 商户系统中的订单唯一标识符。
     * 用于标识该支付响应针对的订单。
     */
    private String orderId;

}
