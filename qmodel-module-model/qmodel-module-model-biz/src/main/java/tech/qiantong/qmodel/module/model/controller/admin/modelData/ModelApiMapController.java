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

package tech.qiantong.qmodel.module.model.controller.admin.modelData;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.Arrays;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tech.qiantong.qmodel.common.core.page.PageParam;
import tech.qiantong.qmodel.common.core.domain.AjaxResult;
import tech.qiantong.qmodel.common.annotation.Log;
import tech.qiantong.qmodel.common.core.controller.BaseController;
import tech.qiantong.qmodel.common.core.domain.CommonResult;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.common.enums.BusinessType;
import tech.qiantong.qmodel.common.utils.object.BeanUtils;
import tech.qiantong.qmodel.common.utils.poi.ExcelUtil;
import tech.qiantong.qmodel.common.exception.enums.GlobalErrorCodeConstants;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapSaveReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapTemplateRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapTemplateSaveReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelBindingRespVO;
import tech.qiantong.qmodel.module.model.convert.modelData.ModelApiMapConvert;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelData.ModelApiMapDO;
import tech.qiantong.qmodel.module.model.service.modelData.IModelApiMapService;

/**
 * 模型数据API字段映射Controller
 *
 * @author anivia
 * @date 2026-12-22
 */
@Tag(name = "模型数据API字段映射")
@RestController
@RequestMapping("/model/apiMap")
@Validated
public class ModelApiMapController extends BaseController {
    @Resource
    private IModelApiMapService modelApiMapService;

    @Operation(summary = "查询模型数据API字段映射列表")
    @GetMapping("/list")
    public CommonResult<PageResult<ModelApiMapRespVO>> list(ModelApiMapPageReqVO modelApiMap) {
        PageResult<ModelApiMapDO> page = modelApiMapService.getModelApiMapPage(modelApiMap);
        return CommonResult.success(BeanUtils.toBean(page, ModelApiMapRespVO.class));
    }

    @Operation(summary = "导出模型数据API字段映射列表")
    @Log(title = "模型数据API字段映射", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ModelApiMapPageReqVO exportReqVO) {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ModelApiMapDO> list = (List<ModelApiMapDO>) modelApiMapService.getModelApiMapPage(exportReqVO).getRows();
        ExcelUtil<ModelApiMapRespVO> util = new ExcelUtil<>(ModelApiMapRespVO.class);
        util.exportExcel(response, ModelApiMapConvert.INSTANCE.convertToRespVOList(list), "应用管理数据");
    }

    @Operation(summary = "导入模型数据API字段映射列表")
    @Log(title = "模型数据API字段映射", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<ModelApiMapRespVO> util = new ExcelUtil<>(ModelApiMapRespVO.class);
        List<ModelApiMapRespVO> importExcelList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = modelApiMapService.importModelApiMap(importExcelList, updateSupport, operName);
        return success(message);
    }

    @Operation(summary = "获取模型数据API字段映射详细信息")
    @GetMapping(value = "/{id}")
    public CommonResult<ModelApiMapRespVO> getInfo(@PathVariable("id") Long id) {
        ModelApiMapDO modelApiMapDO = modelApiMapService.getModelApiMapById(id);
        return CommonResult.success(BeanUtils.toBean(modelApiMapDO, ModelApiMapRespVO.class));
    }

    @Operation(summary = "新增模型数据API字段映射")
    @Log(title = "模型数据API字段映射", businessType = BusinessType.INSERT)
    @PostMapping
    public CommonResult<Long> add(@Valid @RequestBody ModelApiMapSaveReqVO modelApiMap) {
        return CommonResult.toAjax(modelApiMapService.createModelApiMap(modelApiMap));
    }

    @Operation(summary = "修改模型数据API字段映射")
    @Log(title = "模型数据API字段映射", businessType = BusinessType.UPDATE)
    @PutMapping
    public CommonResult<Integer> edit(@Valid @RequestBody ModelApiMapSaveReqVO modelApiMap) {
        return CommonResult.toAjax(modelApiMapService.updateModelApiMap(modelApiMap));
    }

    @Operation(summary = "删除模型数据API字段映射")
    @Log(title = "模型数据API字段映射", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public CommonResult<Integer> remove(@PathVariable Long[] ids) {
        return CommonResult.toAjax(modelApiMapService.removeModelApiMap(Arrays.asList(ids)));
    }


    @Operation(summary = "按API查询模型侧映射模板")
    @GetMapping("/template")
    public CommonResult<ModelApiMapTemplateRespVO> getModelTemplate(@RequestParam("apiId") Long apiId) {
        return CommonResult.success(modelApiMapService.getModelTemplate(apiId));
    }

    @Operation(summary = "保存映射模板（模型共享或任务私有副本）")
    @PostMapping("/template")
    public CommonResult<ModelApiMapTemplateRespVO> saveTemplate(@RequestBody ModelApiMapTemplateSaveReqVO reqVO) {
        return CommonResult.success(modelApiMapService.saveTemplate(reqVO));
    }

    @Operation(summary = "查询任务私有映射模板")
    @GetMapping("/calc/{calcId}")
    public CommonResult<ModelApiMapTemplateRespVO> getCalcTemplate(@PathVariable("calcId") Long calcId) {
        return CommonResult.success(modelApiMapService.getCalcTemplate(calcId));
    }

    @Operation(summary = "解除绑定")
    @PostMapping("/unbind")
    public CommonResult<Boolean> unbind(@RequestParam(value = "modelId", required = false) Long modelId,
                                        @RequestParam(value = "calcId", required = false) Long calcId) {
        modelApiMapService.unbind(modelId, calcId);
        return CommonResult.success(true);
    }

    @Operation(summary = "查询模型绑定信息")
    @GetMapping("/model/{modelId}")
    public CommonResult<ModelBindingRespVO> getModelBinding(@PathVariable("modelId") Long modelId) {
        return CommonResult.success(modelApiMapService.getModelBinding(modelId));
    }
}
