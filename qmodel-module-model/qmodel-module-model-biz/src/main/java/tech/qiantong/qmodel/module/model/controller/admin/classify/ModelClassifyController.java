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

package tech.qiantong.qmodel.module.model.controller.admin.classify;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tech.qiantong.qmodel.common.annotation.Log;
import tech.qiantong.qmodel.common.core.controller.BaseController;
import tech.qiantong.qmodel.common.core.domain.AjaxResult;
import tech.qiantong.qmodel.common.core.domain.CommonResult;
import tech.qiantong.qmodel.common.core.page.PageParam;
import tech.qiantong.qmodel.common.enums.BusinessType;
import tech.qiantong.qmodel.common.utils.object.BeanUtils;
import tech.qiantong.qmodel.common.utils.poi.ExcelUtil;
import tech.qiantong.qmodel.module.model.controller.admin.classify.vo.ModelClassifyPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.classify.vo.ModelClassifyRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.classify.vo.ModelClassifySaveReqVO;
import tech.qiantong.qmodel.module.model.convert.classify.ModelClassifyConvert;
import tech.qiantong.qmodel.module.model.dal.dataobject.classify.ModelClassifyDO;
import tech.qiantong.qmodel.module.model.service.classify.IModelClassifyService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.Arrays;
import java.util.List;

/**
 * 模型分类Controller
 *
 * @author qModel
 * @date 2026-01-07
 */
@Tag(name = "模型分类")
@RestController
@RequestMapping("/model/classify")
@Validated
public class ModelClassifyController extends BaseController {
    @Resource
    private IModelClassifyService modelClassifyService;

    @Operation(summary = "查询模型分类列表")
    @PreAuthorize("@ss.hasPermi('model:classify:classify:list')")
    @GetMapping("/list")
    public CommonResult<List<ModelClassifyRespVO>> list(ModelClassifyPageReqVO modelClassify) {
        List<ModelClassifyDO> modelClassifyList = modelClassifyService.getModelClassifyList(modelClassify);
        return CommonResult.success(BeanUtils.toBean(modelClassifyList, ModelClassifyRespVO.class));
    }

    @Operation(summary = "导出模型分类列表")
    @PreAuthorize("@ss.hasPermi('model:classify:classify:export')")
    @Log(title = "模型分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ModelClassifyPageReqVO exportReqVO) {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ModelClassifyDO> list = (List<ModelClassifyDO>) modelClassifyService.getModelClassifyPage(exportReqVO).getRows();
        ExcelUtil<ModelClassifyRespVO> util = new ExcelUtil<>(ModelClassifyRespVO.class);
        util.exportExcel(response, ModelClassifyConvert.INSTANCE.convertToRespVOList(list), "应用管理数据");
    }

    @Operation(summary = "导入模型分类列表")
    @PreAuthorize("@ss.hasPermi('model:classify:classify:import')")
    @Log(title = "模型分类", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<ModelClassifyRespVO> util = new ExcelUtil<>(ModelClassifyRespVO.class);
        List<ModelClassifyRespVO> importExcelList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = modelClassifyService.importModelClassify(importExcelList, updateSupport, operName);
        return success(message);
    }

    @Operation(summary = "获取模型分类详细信息")
    @PreAuthorize("@ss.hasPermi('model:classify:classify:query')")
    @GetMapping(value = "/{id}")
    public CommonResult<ModelClassifyRespVO> getInfo(@PathVariable("id") Long id) {
        ModelClassifyDO modelClassifyDO = modelClassifyService.getModelClassifyById(id);
        return CommonResult.success(BeanUtils.toBean(modelClassifyDO, ModelClassifyRespVO.class));
    }

    @Operation(summary = "新增模型分类")
    @PreAuthorize("@ss.hasPermi('model:classify:classify:add')")
    @Log(title = "模型分类", businessType = BusinessType.INSERT)
    @PostMapping
    public CommonResult<Long> add(@Valid @RequestBody ModelClassifySaveReqVO modelClassify) {
        return CommonResult.toAjax(modelClassifyService.createModelClassify(modelClassify));
    }

    @Operation(summary = "修改模型分类")
    @PreAuthorize("@ss.hasPermi('model:classify:classify:edit')")
    @Log(title = "模型分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public CommonResult<Integer> edit(@Valid @RequestBody ModelClassifySaveReqVO modelClassify) {
        return CommonResult.toAjax(modelClassifyService.updateModelClassify(modelClassify));
    }

    @Operation(summary = "删除模型分类")
    @PreAuthorize("@ss.hasPermi('model:classify:classify:remove')")
    @Log(title = "模型分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public CommonResult<Integer> remove(@PathVariable Long[] ids) {
        return CommonResult.toAjax(modelClassifyService.removeModelClassify(Arrays.asList(ids)));
    }

}
