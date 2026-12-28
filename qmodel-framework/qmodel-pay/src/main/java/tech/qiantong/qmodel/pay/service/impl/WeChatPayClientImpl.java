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

package tech.qiantong.qmodel.pay.service.impl;

import org.springframework.stereotype.Service;
import tech.qiantong.qmodel.pay.domain.*;
import tech.qiantong.qmodel.pay.service.PayGatewayClient;

import java.util.Map;

@Service
public class WeChatPayClientImpl implements PayGatewayClient {

    @Override
    public PaymentResponse initiatePayment(PaymentRequest request) {
        // 调用微信支付API实现支付逻辑
        return new PaymentResponse("WECHAT_SUCCESS", "https://wechat.com/pay", request.getOrderId());
    }

    @Override
    public RefundResponse refund(RefundRequest request) {
        // 调用微信支付API实现退款逻辑
        return new RefundResponse("WECHAT_REFUND_SUCCESS", request.getOrderId());
    }

    @Override
    public PaymentStatusResponse queryStatus(String paymentId) {
        // 调用微信支付API查询支付状态
        return new PaymentStatusResponse("WECHAT_SUCCESS", paymentId);
    }

    @Override
    public Notification handleNotification(Map<String, String> parameters) {
        // 处理微信支付回调
        // 在此实现签名验证等逻辑
        return null;
    }
}
