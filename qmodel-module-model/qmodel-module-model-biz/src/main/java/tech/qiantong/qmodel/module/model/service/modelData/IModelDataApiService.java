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

package tech.qiantong.qmodel.module.model.service.modelData;

import java.util.List;
import java.util.Map;
import java.util.Collection;
import com.baomidou.mybatisplus.extension.service.IService;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelDataApiSaveReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelDataApiPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelDataApiRespVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelData.ModelDataApiDO;
/**
 * 模型数据API接入Service接口
 *
 * @author qModel
 * @date 2026-08-19
 */
public interface IModelDataApiService extends IService<ModelDataApiDO> {

    /**
     * 获得模型数据API接入分页列表
     *
     * @param pageReqVO 分页请求
     * @return 模型数据API接入分页列表
     */
    PageResult<ModelDataApiDO> getModelDataApiPage(ModelDataApiPageReqVO pageReqVO);

    /**
     * 创建模型数据API接入
     *
     * @param createReqVO 模型数据API接入信息
     * @return 模型数据API接入编号
     */
    Long createModelDataApi(ModelDataApiSaveReqVO createReqVO);

    /**
     * 更新模型数据API接入
     *
     * @param updateReqVO 模型数据API接入信息
     */
    int updateModelDataApi(ModelDataApiSaveReqVO updateReqVO);

    /**
     * 删除模型数据API接入
     *
     * @param idList 模型数据API接入编号
     */
    int removeModelDataApi(Collection<Long> idList);

    /**
     * 获得模型数据API接入详情
     *
     * @param id 模型数据API接入编号
     * @return 模型数据API接入
     */
    ModelDataApiDO getModelDataApiById(Long id);

    /**
     * 获得全部模型数据API接入列表
     *
     * @return 模型数据API接入列表
     */
    List<ModelDataApiDO> getModelDataApiList();

    /**
     * 获得全部模型数据API接入 Map
     *
     * @return 模型数据API接入 Map
     */
    Map<Long, ModelDataApiDO> getModelDataApiMap();


    /**
     * 导入模型数据API接入数据
     *
     * @param importExcelList 模型数据API接入数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importModelDataApi(List<ModelDataApiRespVO> importExcelList, boolean isUpdateSupport, String operName);

}
