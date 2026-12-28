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

package tech.qiantong.qmodel.module.model.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;
import tech.qiantong.qmodel.common.exception.base.BaseException;
import tech.qiantong.qmodel.module.model.entity.ForecastScheme;
import tech.qiantong.qmodel.module.model.enums.ForecastSchemeTypeEnums;
import tech.qiantong.qmodel.module.model.enums.ForecastStatusEnums;
import tech.qiantong.qmodel.module.model.mapper.ForecastSchemeMapper;
import tech.qiantong.qmodel.module.model.service.IForecastSchemeService;

import java.util.List;
import java.util.Objects;

@Service
public class ForecastSchemeServiceImpl extends ServiceImpl<ForecastSchemeMapper, ForecastScheme> implements IForecastSchemeService {


    public Boolean startForecast(Long id) {
        List<?> list = Lists.newArrayList();
        ForecastScheme forecastScheme = this.getById(id);
        forecastScheme.setStatus(ForecastStatusEnums.YCZ.code);
        this.updateById(forecastScheme);
        switch (Objects.requireNonNull(ForecastSchemeTypeEnums.get(forecastScheme.getSchemeType()))) {
            case RV:
//                list = ylStRiverRService.stRiverRWeka(forecastScheme);
                break;
            case UW:
//                list = ylStRiverRService.underWaterWeka(forecastScheme);
                break;
            case XX:
//                list = ylStRiverRService.xxWaterWeka(forecastScheme);
                break;
            default:
                throw new BaseException("数据异常");
        }
        if (!list.isEmpty()) {
            forecastScheme.setStatus(ForecastStatusEnums.WC.code);
            String jsonString = JSON.toJSONString(list, SerializerFeature.WriteMapNullValue);
            forecastScheme.setOutputContent(jsonString);
            return this.updateById(forecastScheme);
        }
        return false;
    }
}
