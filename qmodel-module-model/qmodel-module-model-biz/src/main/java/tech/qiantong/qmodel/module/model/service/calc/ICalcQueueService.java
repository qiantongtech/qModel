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

package tech.qiantong.qmodel.module.model.service.calc;

import tech.qiantong.qmodel.module.model.service.calc.dto.QueueTask;

import java.util.List;

/**
 * 计算任务队列服务接口
 *
 * @author qModel
 * @date 2026-07-28
 */
public interface ICalcQueueService {

    String QUEUE_KEY = "qmodel:calc:queue:priority";
    String TASK_PREFIX = "qmodel:calc:task:";
    String DEAD_QUEUE_KEY = "qmodel:calc:queue:dead";

    /**
     * 入队 - 添加任务到优先级队列
     *
     * @param calcId     计算任务ID
     * @param priority   优先级(1-高, 2-中, 3-低)
     * @param executionNo 执行批次号
     * @return 任务唯一标识
     */
    String enqueue(Long calcId, Integer priority, String executionNo);

    /**
     * 出队 - 获取下一个待执行任务
     *
     * @return 任务信息，队列为空返回null
     */
    QueueTask dequeue();

    /**
     * 取消任务 - 从队列中移除
     *
     * @param executionNo 执行批次号
     * @return 是否取消成功
     */
    boolean cancel(String executionNo);

    /**
     * 获取队列大小
     *
     * @return 队列中等待的任务数
     */
    Long getQueueSize();

    /**
     * 获取死信队列大小
     *
     * @return 死信队列中的任务数
     */
    Long getDeadQueueSize();

    /**
     * 获取等待中的任务列表
     *
     * @return 任务列表
     */
    List<QueueTask> listWaitingTasks();

    /**
     * 将任务移入死信队列
     *
     * @param task 任务信息
     */
    void moveToDeadQueue(QueueTask task);

}
