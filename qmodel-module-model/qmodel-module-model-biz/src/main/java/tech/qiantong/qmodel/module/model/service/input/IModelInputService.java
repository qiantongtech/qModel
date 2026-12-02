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

package tech.qiantong.qmodel.module.model.service.input;

import com.baomidou.mybatisplus.extension.service.IService;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.module.model.controller.admin.input.vo.ModelInputPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.input.vo.ModelInputRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.input.vo.ModelInputSaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.input.ModelInputDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;
/**
 * 模型输入管理Service接口
 *
 * @author qModel
 * @date 2026-01-09
 */
public interface IModelInputService extends IService<ModelInputDO> {

    /**
     * 获得模型输入管理分页列表
     *
     * @param pageReqVO 分页请求
     * @return 模型输入管理分页列表
     */
    PageResult<ModelInputDO> getModelInputPage(ModelInputPageReqVO pageReqVO);

    /**
     * 创建模型输入管理
     *
     * @param createReqVO 模型输入管理信息
     * @return 模型输入管理编号
     */
    Long createModelInput(ModelInputSaveReqVO createReqVO);

    /**
     * 更新模型输入管理
     *
     * @param updateReqVO 模型输入管理信息
     */
    int updateModelInput(ModelInputSaveReqVO updateReqVO);

    /**
     * 删除模型输入管理
     *
     * @param idList 模型输入管理编号
     */
    int removeModelInput(Collection<Long> idList);

    /**
     * 获得模型输入管理详情
     *
     * @param id 模型输入管理编号
     * @return 模型输入管理
     */
    ModelInputDO getModelInputById(Long id);

    /**
     * 获得全部模型输入管理列表
     *
     * @return 模型输入管理列表
     */
    List<ModelInputDO> getModelInputList();

    /**
     * 获得全部模型输入管理 Map
     *
     * @return 模型输入管理 Map
     */
    Map<Long, ModelInputDO> getModelInputMap();


    /**
     * 导入模型输入管理数据
     *
     * @param importExcelList 模型输入管理数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importModelInput(List<ModelInputRespVO> importExcelList, boolean isUpdateSupport, String operName);


    /**
     * 查询模型输入总数
     *
     * @return 模型输入总数
     */
    public int countModelInput();

    /**
     * 查询上周新增的模型输入数量
     *
     * @return 上周新增的模型输入数量
     */
    public int countLastWeek();


    public List<ModelInputDO> selectModelInputList(ModelInputDO query);
}
