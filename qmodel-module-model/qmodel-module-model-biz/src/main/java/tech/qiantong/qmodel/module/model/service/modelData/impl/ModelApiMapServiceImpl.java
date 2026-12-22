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

package tech.qiantong.qmodel.module.model.service.modelData.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import javax.annotation.Resource;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.common.utils.object.BeanUtils;
import tech.qiantong.qmodel.common.utils.StringUtils;
import tech.qiantong.qmodel.common.exception.ServiceException;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapSaveReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapTemplateRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapTemplateSaveReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelBindingRespVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.calc.ModelCalcDO;
import tech.qiantong.qmodel.module.model.dal.dataobject.model.ModelDO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelData.ModelApiMapDO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelData.ModelApiMapItemDO;
import tech.qiantong.qmodel.module.model.dal.mapper.calc.ModelCalcMapper;
import tech.qiantong.qmodel.module.model.dal.mapper.model.ModelMapper;
import tech.qiantong.qmodel.module.model.dal.mapper.modelData.ModelApiMapItemMapper;
import tech.qiantong.qmodel.module.model.dal.mapper.modelData.ModelApiMapMapper;
import tech.qiantong.qmodel.module.model.service.modelData.IModelApiMapService;
/**
 * 模型数据API字段映射Service业务层处理
 *
 * @author anivia
 * @date 2026-12-22
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class ModelApiMapServiceImpl  extends ServiceImpl<ModelApiMapMapper,ModelApiMapDO> implements IModelApiMapService {
    @Resource
    private ModelApiMapMapper modelApiMapMapper;

    @Resource
    private ModelApiMapItemMapper modelApiMapItemMapper;

    @Resource
    private ModelMapper modelMapper;

    @Resource
    private ModelCalcMapper modelCalcMapper;

    @Override
    public PageResult<ModelApiMapDO> getModelApiMapPage(ModelApiMapPageReqVO pageReqVO) {
        return modelApiMapMapper.selectPage(pageReqVO);
    }

    @Override
    public Long createModelApiMap(ModelApiMapSaveReqVO createReqVO) {
        ModelApiMapDO dictType = BeanUtils.toBean(createReqVO, ModelApiMapDO.class);
        modelApiMapMapper.insert(dictType);
        return dictType.getId();
    }

    @Override
    public int updateModelApiMap(ModelApiMapSaveReqVO updateReqVO) {
        // 相关校验

        // 更新模型数据API字段映射
        ModelApiMapDO updateObj = BeanUtils.toBean(updateReqVO, ModelApiMapDO.class);
        return modelApiMapMapper.updateById(updateObj);
    }
    @Override
    public int removeModelApiMap(Collection<Long> idList) {
        // 批量删除模型数据API字段映射
        return modelApiMapMapper.deleteBatchIds(idList);
    }

    @Override
    public ModelApiMapDO getModelApiMapById(Long id) {
        return modelApiMapMapper.selectById(id);
    }

    @Override
    public List<ModelApiMapDO> getModelApiMapList() {
        return modelApiMapMapper.selectList();
    }

    @Override
    public Map<Long, ModelApiMapDO> getModelApiMapMap() {
        List<ModelApiMapDO> modelApiMapList = modelApiMapMapper.selectList();
        return modelApiMapList.stream()
                .collect(Collectors.toMap(
                        ModelApiMapDO::getId,
                        modelApiMapDO -> modelApiMapDO,
                        // 保留已存在的值
                        (existing, replacement) -> existing
                ));
    }


        /**
         * 导入模型数据API字段映射数据
         *
         * @param importExcelList 模型数据API字段映射数据列表
         * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
         * @param operName 操作用户
         * @return 结果
         */
        @Override
        public String importModelApiMap(List<ModelApiMapRespVO> importExcelList, boolean isUpdateSupport, String operName) {
            if (StringUtils.isNull(importExcelList) || importExcelList.size() == 0) {
                throw new ServiceException("导入数据不能为空！");
            }

            int successNum = 0;
            int failureNum = 0;
            List<String> successMessages = new ArrayList<>();
            List<String> failureMessages = new ArrayList<>();

            for (ModelApiMapRespVO respVO : importExcelList) {
                try {
                    ModelApiMapDO modelApiMapDO = BeanUtils.toBean(respVO, ModelApiMapDO.class);
                    Long modelApiMapId = respVO.getId();
                    if (isUpdateSupport) {
                        if (modelApiMapId != null) {
                            ModelApiMapDO existingModelApiMap = modelApiMapMapper.selectById(modelApiMapId);
                            if (existingModelApiMap != null) {
                                modelApiMapMapper.updateById(modelApiMapDO);
                                successNum++;
                                successMessages.add("数据更新成功，ID为 " + modelApiMapId + " 的模型数据API字段映射记录。");
                            } else {
                                failureNum++;
                                failureMessages.add("数据更新失败，ID为 " + modelApiMapId + " 的模型数据API字段映射记录不存在。");
                            }
                        } else {
                            failureNum++;
                            failureMessages.add("数据更新失败，某条记录的ID不存在。");
                        }
                    } else {
                        QueryWrapper<ModelApiMapDO> queryWrapper = new QueryWrapper<>();
                        queryWrapper.eq("id", modelApiMapId);
                        ModelApiMapDO existingModelApiMap = modelApiMapMapper.selectOne(queryWrapper);
                        if (existingModelApiMap == null) {
                            modelApiMapMapper.insert(modelApiMapDO);
                            successNum++;
                            successMessages.add("数据插入成功，ID为 " + modelApiMapId + " 的模型数据API字段映射记录。");
                        } else {
                            failureNum++;
                            failureMessages.add("数据插入失败，ID为 " + modelApiMapId + " 的模型数据API字段映射记录已存在。");
                        }
                    }
                } catch (Exception e) {
                    failureNum++;
                    String errorMsg = "数据导入失败，错误信息：" + e.getMessage();
                    failureMessages.add(errorMsg);
                    log.error(errorMsg, e);
                }
            }
            StringBuilder resultMsg = new StringBuilder();
            if (failureNum > 0) {
                resultMsg.append("很抱歉，导入失败！共 ").append(failureNum).append(" 条数据格式不正确，错误如下：");
                resultMsg.append("<br/>").append(String.join("<br/>", failureMessages));
                throw new ServiceException(resultMsg.toString());
            } else {
                resultMsg.append("恭喜您，数据已全部导入成功！共 ").append(successNum).append(" 条。");
            }
            return resultMsg.toString();
        }

    @Override
    public ModelApiMapTemplateRespVO getModelTemplate(Long apiId) {
        if (apiId == null) {
            return null;
        }
        List<ModelApiMapDO> list = modelApiMapMapper.selectList(new QueryWrapper<ModelApiMapDO>()
                .eq("api_id", apiId)
                .isNull("calc_id")
                .orderByDesc("id"));
        return buildTemplateResp(list.isEmpty() ? null : list.get(0));
    }

    @Override
    public ModelApiMapTemplateRespVO saveTemplate(ModelApiMapTemplateSaveReqVO reqVO) {
        if (reqVO == null || reqVO.getApiId() == null) {
            throw new ServiceException("数据API不能为空");
        }
        Long apiId = reqVO.getApiId();
        Long calcId = reqVO.getCalcId();
        List<ModelApiMapDO> exists;
        if (calcId != null) {
            exists = modelApiMapMapper.selectList(new QueryWrapper<ModelApiMapDO>()
                    .eq("calc_id", calcId).orderByDesc("id"));
        } else {
            exists = modelApiMapMapper.selectList(new QueryWrapper<ModelApiMapDO>()
                    .eq("api_id", apiId).isNull("calc_id").orderByDesc("id"));
        }
        ModelApiMapDO map = exists.isEmpty() ? null : exists.get(0);
        if (map == null) {
            map = new ModelApiMapDO();
            map.setApiId(apiId);
            map.setCalcId(calcId);
            map.setName(StringUtils.isNotBlank(reqVO.getName()) ? reqVO.getName() : "数据API映射模板");
            map.setValidFlag(1);
            map.setDelFlag(0);
            modelApiMapMapper.insert(map);
        } else {
            map.setApiId(apiId);
            if (StringUtils.isNotBlank(reqVO.getName())) {
                map.setName(reqVO.getName());
            }
            modelApiMapMapper.updateById(map);
        }

        // 明细先物理删除再重建，避免软删除与唯一索引冲突
        modelApiMapItemMapper.deleteByMapId(map.getId());
        if (reqVO.getItems() != null) {
            for (ModelApiMapTemplateSaveReqVO.Item item : reqVO.getItems()) {
                if (item == null || StringUtils.isBlank(item.getParamKey()) || StringUtils.isBlank(item.getFieldPath())) {
                    continue;
                }
                ModelApiMapItemDO itemDO = new ModelApiMapItemDO();
                itemDO.setMapId(map.getId());
                itemDO.setParamKey(item.getParamKey());
                itemDO.setFieldPath(item.getFieldPath());
                itemDO.setMatchSource(StringUtils.isNotBlank(item.getMatchSource()) ? item.getMatchSource() : "MANUAL");
                itemDO.setValidFlag(1);
                itemDO.setDelFlag(0);
                modelApiMapItemMapper.insert(itemDO);
            }
        }

        if (reqVO.getModelId() != null) {
            ModelDO model = new ModelDO();
            model.setId(reqVO.getModelId());
            model.setDataApiId(apiId);
            model.setApiMapId(map.getId());
            modelMapper.updateById(model);
        }
        if (calcId != null) {
            ModelCalcDO calc = new ModelCalcDO();
            calc.setId(calcId);
            calc.setDataApiId(apiId);
            calc.setApiMapId(map.getId());
            modelCalcMapper.updateById(calc);
        }
        return buildTemplateResp(map);
    }

    @Override
    public ModelApiMapTemplateRespVO getCalcTemplate(Long calcId) {
        if (calcId == null) {
            return null;
        }
        List<ModelApiMapDO> list = modelApiMapMapper.selectList(new QueryWrapper<ModelApiMapDO>()
                .eq("calc_id", calcId).orderByDesc("id"));
        return buildTemplateResp(list.isEmpty() ? null : list.get(0));
    }

    @Override
    public ModelBindingRespVO getModelBinding(Long modelId) {
        ModelBindingRespVO resp = new ModelBindingRespVO();
        resp.setModelId(modelId);
        if (modelId == null) {
            return resp;
        }
        ModelDO model = modelMapper.selectById(modelId);
        if (model == null) {
            return resp;
        }
        resp.setDataApiId(model.getDataApiId());
        resp.setApiMapId(model.getApiMapId());
        if (model.getApiMapId() != null) {
            ModelApiMapDO map = modelApiMapMapper.selectById(model.getApiMapId());
            resp.setTemplate(buildTemplateResp(map));
        }
        return resp;
    }

    @Override
    public void unbind(Long modelId, Long calcId) {
        if (modelId != null) {
            modelMapper.update(null, new UpdateWrapper<ModelDO>().eq("id", modelId)
                    .set("data_api_id", null).set("api_map_id", null));
        }
        if (calcId != null) {
            modelCalcMapper.update(null, new UpdateWrapper<ModelCalcDO>().eq("id", calcId)
                    .set("data_api_id", null).set("api_map_id", null));
        }
    }

    private ModelApiMapTemplateRespVO buildTemplateResp(ModelApiMapDO map) {
        if (map == null) {
            return null;
        }
        ModelApiMapTemplateRespVO resp = new ModelApiMapTemplateRespVO();
        resp.setId(map.getId());
        resp.setApiId(map.getApiId());
        resp.setCalcId(map.getCalcId());
        resp.setName(map.getName());
        List<ModelApiMapItemDO> items = modelApiMapItemMapper.selectList(new QueryWrapper<ModelApiMapItemDO>()
                .eq("map_id", map.getId()).orderByAsc("id"));
        List<ModelApiMapTemplateRespVO.Item> itemVOs = new ArrayList<>();
        for (ModelApiMapItemDO item : items) {
            ModelApiMapTemplateRespVO.Item vo = new ModelApiMapTemplateRespVO.Item();
            vo.setId(item.getId());
            vo.setParamKey(item.getParamKey());
            vo.setFieldPath(item.getFieldPath());
            vo.setMatchSource(item.getMatchSource());
            itemVOs.add(vo);
        }
        resp.setItems(itemVOs);
        return resp;
    }
}
