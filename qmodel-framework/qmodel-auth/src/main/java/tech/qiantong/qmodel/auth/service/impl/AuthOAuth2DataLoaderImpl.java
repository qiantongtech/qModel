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

package tech.qiantong.qmodel.auth.service.impl;

import cn.dev33.satoken.oauth2.consts.GrantType;
import cn.dev33.satoken.oauth2.data.loader.SaOAuth2DataLoader;
import cn.dev33.satoken.oauth2.data.model.loader.SaClientModel;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.IdUtil;
import org.springframework.stereotype.Component;
import tech.qiantong.qmodel.auth.domain.AuthClient;
import tech.qiantong.qmodel.auth.domain.AuthClientUser;
import tech.qiantong.qmodel.auth.service.IAuthClientService;
import tech.qiantong.qmodel.auth.service.IAuthClientUserService;

import javax.annotation.Resource;

/**
 * OAuth2.0 数据加载实现类
 * 实现 SaOAuth2DataLoader 接口
 * 负责提供 OAuth2.0 客户端信息及用户信息
 */
@Component
public class AuthOAuth2DataLoaderImpl implements SaOAuth2DataLoader {

    @Resource
    private IAuthClientService clientService;

    @Resource
    private IAuthClientUserService clientUserService;

    /**
     * 根据 clientId 获取 Client 信息
     *
     * @param clientId 客户端ID
     * @return SaClientModel 客户端模型
     */
    @Override
    public SaClientModel getClientModel(String clientId) {
        AuthClient client = clientService.getById(Convert.toLong(clientId));

        if (client != null) {
            return new SaClientModel()
                    // 客户端ID
                    .setClientId(client.getId().toString())
                    // 客户端密钥
                    .setClientSecret(client.getSecretKey())
                    // 允许的重定向URL
                    .addAllowRedirectUris(client.getRedirectUrl().split(","))
                    // 允许的作用域
                    .addContractScopes("userinfo", "admin")
                    // 允许的授权模式
                    .addAllowGrantTypes(
                            GrantType.authorization_code,
                            GrantType.implicit,
                            GrantType.refresh_token,
                            GrantType.password,
                            GrantType.client_credentials
                    );
        } else {
            return null;
        }
    }

    /**
     * 根据 clientId 和 loginId 获取 openid
     *
     * @param clientId 客户端ID
     * @param loginId 用户ID
     * @return openid 用户唯一标识
     */
    @Override
    public String getOpenid(String clientId, Object loginId) {
        AuthClientUser openid = clientUserService.lambdaQuery()
                .eq(AuthClientUser::getClientId, Convert.toLong(clientId))
                .eq(AuthClientUser::getUserId, Convert.toLong(loginId))
                .one();

        if (openid == null) {
            openid = new AuthClientUser();
            openid.setClientId(Convert.toLong(clientId));
            openid.setUserId(Convert.toLong(loginId));
            openid.setOpenId(IdUtil.simpleUUID());

            clientUserService.save(openid);
        }
        return openid.getOpenId();
    }
}
