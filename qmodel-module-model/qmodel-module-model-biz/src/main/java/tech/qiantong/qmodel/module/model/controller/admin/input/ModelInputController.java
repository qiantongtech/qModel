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

package tech.qiantong.qmodel.module.model.controller.admin.input;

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
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.common.enums.BusinessType;
import tech.qiantong.qmodel.common.utils.object.BeanUtils;
import tech.qiantong.qmodel.common.utils.poi.ExcelUtil;
import tech.qiantong.qmodel.module.model.controller.admin.input.vo.ModelInputPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.input.vo.ModelInputRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.input.vo.ModelInputSaveReqVO;
import tech.qiantong.qmodel.module.model.convert.input.ModelInputConvert;
import tech.qiantong.qmodel.module.model.dal.dataobject.input.ModelInputDO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelReconstitution.ModelReconstitutionDO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelVersion.ModelVersionDO;
import tech.qiantong.qmodel.module.model.service.input.IModelInputService;
import tech.qiantong.qmodel.module.model.service.modelReconstitution.IModelReconstitutionService;
import tech.qiantong.qmodel.module.model.service.modelVersion.IModelVersionService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.Arrays;
import java.util.List;

/**
 * 模型输入管理Controller
 *
 * @author qModel
 * @date 2026-01-09
 */
@Tag(name = "模型输入管理")
@RestController
@RequestMapping("/model/input")
@Validated
public class ModelInputController extends BaseController {
    @Resource
    private IModelInputService modelInputService;

    @Resource
    private IModelReconstitutionService modelReconstitutionService;

    @Resource
    private IModelVersionService modelVersionService;


    @Operation(summary = "查询模型输入管理列表")
    @PreAuthorize("@ss.hasPermi('model:input:input:list')")
    @GetMapping("/list")
    public CommonResult<PageResult<ModelInputRespVO>> list(ModelInputPageReqVO modelInput) {
        PageResult<ModelInputDO> page = modelInputService.getModelInputPage(modelInput);
        return CommonResult.success(BeanUtils.toBean(page, ModelInputRespVO.class));
    }

    @Operation(summary = "导出模型输入管理列表")
    @PreAuthorize("@ss.hasPermi('model:input:input:export')")
    @Log(title = "模型输入管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ModelInputPageReqVO exportReqVO) {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ModelInputDO> list = (List<ModelInputDO>) modelInputService.getModelInputPage(exportReqVO).getRows();
        ExcelUtil<ModelInputRespVO> util = new ExcelUtil<>(ModelInputRespVO.class);
        util.exportExcel(response, ModelInputConvert.INSTANCE.convertToRespVOList(list), "应用管理数据");
    }

    @Operation(summary = "导入模型输入管理列表")
    @PreAuthorize("@ss.hasPermi('model:input:input:import')")
    @Log(title = "模型输入管理", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<ModelInputRespVO> util = new ExcelUtil<>(ModelInputRespVO.class);
        List<ModelInputRespVO> importExcelList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = modelInputService.importModelInput(importExcelList, updateSupport, operName);
        return success(message);
    }

    @Operation(summary = "获取模型输入管理详细信息")
    @PreAuthorize("@ss.hasPermi('model:input:input:query')")
    @GetMapping(value = "/{id}")
    public CommonResult<ModelInputRespVO> getInfo(@PathVariable("id") Long id) {
        ModelInputDO modelInputDO = modelInputService.getModelInputById(id);
        return CommonResult.success(BeanUtils.toBean(modelInputDO, ModelInputRespVO.class));
    }

    @Operation(summary = "新增模型输入管理")
    @PreAuthorize("@ss.hasPermi('model:input:input:add')")
    @Log(title = "模型输入管理", businessType = BusinessType.INSERT)
    @PostMapping
    public CommonResult<Long> add(@Valid @RequestBody ModelInputSaveReqVO modelInput) {
        return CommonResult.toAjax(modelInputService.createModelInput(modelInput));
    }

    @Operation(summary = "修改模型输入管理")
    @PreAuthorize("@ss.hasPermi('model:input:input:edit')")
    @Log(title = "模型输入管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public CommonResult<Integer> edit(@Valid @RequestBody ModelInputSaveReqVO modelInput) {
        return CommonResult.toAjax(modelInputService.updateModelInput(modelInput));
    }

    @Operation(summary = "删除模型输入管理")
    @PreAuthorize("@ss.hasPermi('model:input:input:remove')")
    @Log(title = "模型输入管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public CommonResult<Integer> remove(@PathVariable Long[] ids) {
        return CommonResult.toAjax(modelInputService.removeModelInput(Arrays.asList(ids)));
    }


    /**
     * 查询所有模型
     */
    @PostMapping("/findAllModel")
    public AjaxResult findAllModel(@RequestBody ModelReconstitutionDO modelReconstitution) {
        modelReconstitution.setDelFlag(false);
        return AjaxResult.success(modelReconstitutionService.selectModelReconstitutionList(modelReconstitution));
    }

    /**
     * 查询所有模型版本
     */
    @PostMapping("/findAllModelVersion")
    public AjaxResult findAllModelVersion(@RequestBody ModelVersionDO modelVersion) {
        return AjaxResult.success(modelVersionService.list());
    }



}
