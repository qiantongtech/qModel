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
import org.springframework.security.access.prepost.PreAuthorize;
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
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelDataApiPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelDataApiRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelDataApiSaveReqVO;
import tech.qiantong.qmodel.module.model.convert.modelData.ModelDataApiConvert;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelData.ModelDataApiDO;
import tech.qiantong.qmodel.module.model.service.modelData.IModelDataApiService;

/**
 * 模型数据API接入Controller
 *
 * @author qModel
 * @date 2026-08-19
 */
@Tag(name = "模型数据API接入")
@RestController
@RequestMapping("/model/modelDataApi")
@Validated
public class ModelDataApiController extends BaseController {
    @Resource
    private IModelDataApiService modelDataApiService;

    @Operation(summary = "查询模型数据API接入列表")
    @PreAuthorize("@ss.hasPermi('model:modelData:dataapi:list')")
    @GetMapping("/list")
    public CommonResult<PageResult<ModelDataApiRespVO>> list(ModelDataApiPageReqVO modelDataApi) {
        PageResult<ModelDataApiDO> page = modelDataApiService.getModelDataApiPage(modelDataApi);
        return CommonResult.success(BeanUtils.toBean(page, ModelDataApiRespVO.class));
    }

    @Operation(summary = "导出模型数据API接入列表")
    @PreAuthorize("@ss.hasPermi('model:modelData:dataapi:export')")
    @Log(title = "模型数据API接入", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ModelDataApiPageReqVO exportReqVO) {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ModelDataApiDO> list = modelDataApiService.getModelDataApiPage(exportReqVO).getList();
        ExcelUtil<ModelDataApiRespVO> util = new ExcelUtil<>(ModelDataApiRespVO.class);
        util.exportExcel(response, ModelDataApiConvert.INSTANCE.convertToRespVOList(list), "应用管理数据");
    }

    @Operation(summary = "导入模型数据API接入列表")
    @PreAuthorize("@ss.hasPermi('model:modelData:dataapi:import')")
    @Log(title = "模型数据API接入", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<ModelDataApiRespVO> util = new ExcelUtil<>(ModelDataApiRespVO.class);
        List<ModelDataApiRespVO> importExcelList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = modelDataApiService.importModelDataApi(importExcelList, updateSupport, operName);
        return AjaxResult.success(message);
    }

    @Operation(summary = "获取模型数据API接入详细信息")
    @PreAuthorize("@ss.hasPermi('model:modelData:dataapi:query')")
    @GetMapping(value = "/{id}")
    public CommonResult<ModelDataApiRespVO> getInfo(@PathVariable("id") Long id) {
        ModelDataApiDO modelDataApiDO = modelDataApiService.getModelDataApiById(id);
        return CommonResult.success(BeanUtils.toBean(modelDataApiDO, ModelDataApiRespVO.class));
    }

    @Operation(summary = "新增模型数据API接入")
    @PreAuthorize("@ss.hasPermi('model:modelData:dataapi:add')")
    @Log(title = "模型数据API接入", businessType = BusinessType.INSERT)
    @PostMapping
    public CommonResult<Long> add(@Valid @RequestBody ModelDataApiSaveReqVO modelDataApi) {
        return CommonResult.success(modelDataApiService.createModelDataApi(modelDataApi));
    }

    @Operation(summary = "修改模型数据API接入")
    @PreAuthorize("@ss.hasPermi('model:modelData:dataapi:edit')")
    @Log(title = "模型数据API接入", businessType = BusinessType.UPDATE)
    @PutMapping
    public CommonResult<Integer> edit(@Valid @RequestBody ModelDataApiSaveReqVO modelDataApi) {
        return CommonResult.success(modelDataApiService.updateModelDataApi(modelDataApi));
    }

    @Operation(summary = "删除模型数据API接入")
    @PreAuthorize("@ss.hasPermi('model:modelData:dataapi:remove')")
    @Log(title = "模型数据API接入", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public CommonResult<Integer> remove(@PathVariable Long[] ids) {
        return CommonResult.success(modelDataApiService.removeModelDataApi(Arrays.asList(ids)));
    }

}
