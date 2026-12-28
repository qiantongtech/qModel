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

import lombok.Data;

/**
 * 类表示退款请求的数据。
 * 该类包含发起退款操作所需的所有信息。
 *
 * @author anivia
 */
@Data
public class RefundRequest {

    /**
     * 商户系统中的订单唯一标识符。
     * 用于标识需要退款的订单。
     */
    private String orderId;

    /**
     * 退款金额，以货币的最小单位表示（例如人民币的分）。
     * 通常退款金额不应超过原支付金额。
     */
    private long amount;

    /**
     * 支付方式，例如支付宝（ALIPAY）或微信支付（WECHAT）。
     * 用于指定通过哪个支付网关处理退款。
     */
    private PaymentType paymentType;
}
