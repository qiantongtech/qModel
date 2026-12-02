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

package tech.qiantong.qmodel.module.model.service.calc.engine;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tech.qiantong.qmodel.common.exception.ServiceException;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 执行引擎工厂
 *
 * @author qModel
 * @date 2026-07-28
 */
@Slf4j
@Component
public class ExecutionEngineFactory {

    @Resource
    private List<IExecutionEngine> executionEngines;

    private final Map<String, IExecutionEngine> engineMap = new HashMap<>();

    @PostConstruct
    public void init() {
        for (IExecutionEngine engine : executionEngines) {
            engineMap.put(engine.getCalcType(), engine);
            log.info("注册执行引擎: type={}, impl={}", engine.getCalcType(), engine.getClass().getSimpleName());
        }
    }

    /**
     * 根据计算类型获取执行引擎
     *
     * @param calcType 计算类型
     * @return 执行引擎
     */
    public IExecutionEngine getEngine(Integer calcType) {
        if (calcType == null) {
            throw new ServiceException("计算类型不能为空");
        }
        String typeKey = String.valueOf(calcType);
        IExecutionEngine engine = engineMap.get(typeKey);
        if (engine == null) {
            throw new ServiceException("不支持的计算类型: " + calcType);
        }
        return engine;
    }

}
