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

package tech.qiantong.qmodel.module.model.service.classify;

import com.baomidou.mybatisplus.extension.service.IService;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.module.model.controller.admin.classify.vo.ModelClassifyPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.classify.vo.ModelClassifyRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.classify.vo.ModelClassifySaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.classify.ModelClassifyDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;
/**
 * 模型分类Service接口
 *
 * @author qModel
 * @date 2026-01-07
 */
public interface IModelClassifyService extends IService<ModelClassifyDO> {

    /**
     * 获得模型分类分页列表
     *
     * @param pageReqVO 分页请求
     * @return 模型分类分页列表
     */
    PageResult<ModelClassifyDO> getModelClassifyPage(ModelClassifyPageReqVO pageReqVO);

    /**
     * 获得全部获得模型分类
     * @param reqVO 模型分类信息
     * @return 获得全部获得模型分类
     */
    List<ModelClassifyDO> getModelClassifyList(ModelClassifyPageReqVO reqVO);

    /**
     * 创建模型分类
     *
     * @param createReqVO 模型分类信息
     * @return 模型分类编号
     */
    Long createModelClassify(ModelClassifySaveReqVO createReqVO);

    /**
     * 更新模型分类
     *
     * @param updateReqVO 模型分类信息
     */
    int updateModelClassify(ModelClassifySaveReqVO updateReqVO);

    /**
     * 删除模型分类
     *
     * @param idList 模型分类编号
     */
    int removeModelClassify(Collection<Long> idList);

    /**
     * 获得模型分类详情
     *
     * @param id 模型分类编号
     * @return 模型分类
     */
    ModelClassifyDO getModelClassifyById(Long id);

    /**
     * 获得全部模型分类列表
     *
     * @return 模型分类列表
     */
    List<ModelClassifyDO> getModelClassifyList();

    /**
     * 获得全部模型分类 Map
     *
     * @return 模型分类 Map
     */
    Map<Long, ModelClassifyDO> getModelClassifyMap();


    /**
     * 导入模型分类数据
     *
     * @param importExcelList 模型分类数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importModelClassify(List<ModelClassifyRespVO> importExcelList, boolean isUpdateSupport, String operName);

    /**
     * 获取模型分类下的所有子孙级模型id集合
     *
     * @param id 模型分类id
     * @return 模型分类下的所有子孙级模型id集合
     */
    List<Long> getModelClassifyIds(Long id);

    /**
     * 查询模型分类总数
     *
     * @return 模型分类总数
     */
    public int countModelClassify();

    /**
     * 查询上周新增的模型分类数量
     *
     * @return 上周新增的模型分类数量
     */
    public int countLastWeek();

}
