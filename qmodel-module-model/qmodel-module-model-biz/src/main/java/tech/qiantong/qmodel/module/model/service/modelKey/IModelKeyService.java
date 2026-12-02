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

package tech.qiantong.qmodel.module.model.service.modelKey;

import com.baomidou.mybatisplus.extension.service.IService;
import tech.qiantong.qmodel.common.core.domain.entity.SysUser;
import tech.qiantong.qmodel.common.core.domain.model.LoginUser;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.module.model.controller.admin.modelKey.vo.ModelKeyPageVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelKey.vo.ModelKeySaveVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelKey.ModelKeyDO;

import java.util.Collection;
import java.util.List;
/**
 * 模型访问 keyService接口
 *
 * @author anivia
 * @date 2026-07-30
 */
public interface IModelKeyService extends IService<ModelKeyDO> {

    /**
     * 获得模型访问 key分页列表
     *
     * @param pageReqVO 分页请求
     * @return 模型访问 key分页列表
     */
    PageResult<ModelKeyDO> listByModel(ModelKeyPageVO pageReqVO);

    /**
     * 创建模型访问 key
     *
     * @param saveVO 模型访问 key
     * @param currentUser 当前用户
     * @return 模型访问 key编号
     */
    Long createModelKey(ModelKeySaveVO saveVO, LoginUser currentUser);

    /**
     * 删除模型访问 key
     *
     * @param idList 模型访问 key编号
     */
    int removeModelKey(Collection<Long> idList);

    /**
     * 根据apiKey查询用户信息
     *
     * @param apiKey apiKey
     */
    SysUser getUserByApiKey(String apiKey);

    /**
     * 根据模型编号获取模型访问 key
     *
     * @param modelId 模型编号
     */
    String getKey(Long modelId);

    /**
     * 更新模型访问 key使用时间
     *
     * @param apiKey apiKey
     */
    void updateUseTime(String apiKey);
}
