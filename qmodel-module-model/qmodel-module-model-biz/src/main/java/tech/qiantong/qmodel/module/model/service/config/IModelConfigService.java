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

package tech.qiantong.qmodel.module.model.service.config;

import java.util.List;
import java.util.Map;
import java.util.Collection;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigSaveReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigTestReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigTestRespVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.config.ModelConfigDO;
/**
 * 模型配置详情Service接口
 *
 * @author anivia
 * @date 2026-07-07
 */
public interface IModelConfigService extends IService<ModelConfigDO> {

    /**
     * 获得模型配置详情分页列表
     *
     * @param pageReqVO 分页请求
     * @return 模型配置详情分页列表
     */
    PageResult<ModelConfigDO> getModelConfigPage(ModelConfigPageReqVO pageReqVO);

    /**
     * 创建模型配置详情
     *
     * @param createReqVO 模型配置详情信息
     * @return 模型配置详情编号
     */
    Long createModelConfig(ModelConfigSaveReqVO createReqVO);

    /**
     * 更新模型配置详情
     *
     * @param updateReqVO 模型配置详情信息
     */
    int updateModelConfig(ModelConfigSaveReqVO updateReqVO);

    /**
     * 删除模型配置详情
     *
     * @param idList 模型配置详情编号
     */
    int removeModelConfig(Collection<Long> idList);

    /**
     * 获得模型配置详情详情
     *
     * @param id 模型配置详情编号
     * @return 模型配置详情
     */
    ModelConfigDO getModelConfigById(Long id);

    /**
     * 获得全部模型配置详情列表
     *
     * @return 模型配置详情列表
     */
    List<ModelConfigDO> getModelConfigList();

    /**
     * 获得全部模型配置详情 Map
     *
     * @return 模型配置详情 Map
     */
    Map<Long, ModelConfigDO> getModelConfigMap();


    /**
     * 测试模型配置接口调用
     *
     * @param testReqVO 测试请求参数
     * @return 测试结果
     */
    ModelConfigTestRespVO testModelConfig(ModelConfigTestReqVO testReqVO);

    /**
     * 导入模型配置详情数据
     *
     * @param importExcelList 模型配置详情数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importModelConfig(List<ModelConfigRespVO> importExcelList, boolean isUpdateSupport, String operName);

    /**
     * 根据模型ID查询模型配置详情
     *
     * @param modelId 模型ID
     * @param modelVersion 模型版本
     * @return 模型配置详情
     */
    ModelConfigDO getByModelId(Long modelId,String modelVersion);

    /**
     * 根据模型ID查询模型配置详情
     *
     * @param modelId 模型ID
     * @return 模型配置详情
     */
    @Deprecated
    ModelConfigDO getByModelId(Long modelId);

}
