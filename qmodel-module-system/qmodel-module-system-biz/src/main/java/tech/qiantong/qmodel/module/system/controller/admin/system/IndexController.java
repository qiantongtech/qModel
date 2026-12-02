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

package tech.qiantong.qmodel.module.system.controller.admin.system;



import javax.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.qiantong.qmodel.common.core.domain.AjaxResult;
import tech.qiantong.qmodel.module.model.service.classify.IModelClassifyService;
import tech.qiantong.qmodel.module.model.service.model.IModelService;
import tech.qiantong.qmodel.module.model.service.modelReconstitution.IModelReconstitutionService;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * 首页
 *
 * @author liu
 * @date 2025/12/08 16:49
 **/
@RestController
@RequestMapping("/system/index")
public class IndexController {

    @Resource
    private IModelClassifyService modelClassifyService;

    @Resource
    private IModelService modelReconstitutionService;

    /**
     * 数量变化统计
     */
    @RequestMapping("/count")
    public AjaxResult count() {
        //统计模型分类数量信息
        int modelClassifyCount = modelClassifyService.countModelClassify();
        int modelClassifyWeekCount = modelClassifyService.countLastWeek();

        //统计模型数量信息
        int modelCount = Math.toIntExact(modelReconstitutionService.count());
        int modelWeekCount = 3;

        //统计模型输入数量信息
        int modelInputCount = 4;
        int modelInputWeekCount = 3;

        //统计模型输出数量信息
        int modelOutputCount = 6;
        int modelOutputWeekCount = 2;

        //统计模型计算数量信息
        int modelCalcCount = 5;
        int modelCalcWeekCount = 4;

        //计算周同比
        double modelClassifyGrowth = calculateGrowth(modelClassifyCount, modelClassifyWeekCount);
        double modelGrowth = calculateGrowth(modelCount, modelWeekCount);
        double modelInputGrowth = calculateGrowth(modelInputCount, modelInputWeekCount);
        double modelOutputGrowth = calculateGrowth(modelOutputCount, modelOutputWeekCount);
        double modelCalcGrowth = calculateGrowth(modelCalcCount, modelCalcWeekCount);

        //构建返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("modelClassify", buildCountData(modelClassifyCount, modelClassifyWeekCount, modelClassifyGrowth));
        result.put("model", buildCountData(modelCount, modelWeekCount, modelGrowth));
        result.put("modelInput", buildCountData(modelInputCount, modelInputWeekCount, modelInputGrowth));
        result.put("modelOutput", buildCountData(modelOutputCount, modelOutputWeekCount, modelOutputGrowth));
        result.put("modelCalc", buildCountData(modelCalcCount, modelCalcWeekCount, modelCalcGrowth));

        return AjaxResult.success(result);
    }

    /**
     * 计算周同比增长率
     * @param currentCount 当前数量
     * @param lastWeekCount 上周数量
     * @return 增长率（百分比）
     */
    private double calculateGrowth(int currentCount, int lastWeekCount) {
        if (lastWeekCount == 0) {
            // 如果上周为0，则根据当前值判断增长情况
            return currentCount > 0 ? 100.0 : 0.0;
        }
        return ((double)(currentCount - lastWeekCount) / lastWeekCount) * 100;
    }

    /**
     * 构建统计数据对象
     * @param currentCount 当前数量
     * @param lastWeekCount 上周数量
     * @param growth 增长率
     * @return 统计数据Map
     */
    private Map<String, Object> buildCountData(int currentCount, int lastWeekCount, double growth) {
        Map<String, Object> data = new HashMap<>();
        data.put("current", currentCount);
        data.put("lastWeek", lastWeekCount);
        data.put("growth", Math.round(growth * 100) / 100.0); //保留两位小数
        return data;
    }


}
