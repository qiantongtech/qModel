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

package tech.qiantong.qmodel.server;

import org.dromara.easyes.starter.register.EsMapperScan;
import org.dromara.x.file.storage.spring.EnableFileStorage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * 启动程序
 *
 * @author anivia
 */
@EnableFileStorage
@EsMapperScan("tech.qiantong.**.esmapper")
@ComponentScan(basePackages = {"tech.qiantong"})
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
@EnableAspectJAutoProxy(proxyTargetClass = true)
@EnableAsync
public class QModelApplication {
    public static void main(String[] args)
    {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(QModelApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  qModel 算法模型平台启动成功   ლ(´ڡ`ლ)ﾞ  \n" +
                "        __  __           _      _ \n" +
                "       |  \\/  |         | |    | |\n" +
                "   __ _| \\  / | ___   __| | ___| |\n" +
                "  / _` | |\\/| |/ _ \\ / _` |/ _ \\ |\n" +
                " | (_| | |  | | (_) | (_| |  __/ |\n" +
                "  \\__, |_|  |_|\\___/ \\__,_|\\___|_|\n" +
                "     | |                          \n" +
                "     |_|                          ");
    }
}
