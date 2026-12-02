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

package tech.qiantong.qmodel.module.model.service.config.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.io.File;
import java.util.Map;
import java.util.stream.Collectors;
import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.common.exception.ServiceException;
import tech.qiantong.qmodel.common.utils.ip.IpUtils;
import tech.qiantong.qmodel.common.constant.Constants;
import tech.qiantong.qmodel.common.utils.StringUtils;
import tech.qiantong.qmodel.common.utils.SecurityUtils;
import tech.qiantong.qmodel.common.utils.object.BeanUtils;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigSaveReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigTestReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigTestRespVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.config.ModelConfigDO;
import tech.qiantong.qmodel.module.model.dal.mapper.config.ModelConfigMapper;
import tech.qiantong.qmodel.module.model.enums.InvokeStatusEnum;
import tech.qiantong.qmodel.module.model.enums.InvokeTypeEnum;
import tech.qiantong.qmodel.module.model.service.config.IModelConfigService;
import tech.qiantong.qmodel.module.model.service.invokeHistory.IModelInvokeHistoryService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import java.util.Date;
/**
 * 模型配置详情Service业务层处理
 *
 * @author anivia
 * @date 2026-07-07
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class ModelConfigServiceImpl  extends ServiceImpl<ModelConfigMapper,ModelConfigDO> implements IModelConfigService {
    @Resource
    private ModelConfigMapper modelConfigMapper;

    @Resource
    private IModelInvokeHistoryService modelInvokeHistoryService;

    @Value("${dromara.x-file-storage.local-plus[0].storage-path:${user.dir}/upload/}")
    private String storagePath;

    @Override
    public PageResult<ModelConfigDO> getModelConfigPage(ModelConfigPageReqVO pageReqVO) {
        return modelConfigMapper.selectPage(pageReqVO);
    }

    @Override
    public Long createModelConfig(ModelConfigSaveReqVO createReqVO) {
        ModelConfigDO dictType = BeanUtils.toBean(createReqVO, ModelConfigDO.class);
        clearAuthFieldsIfNone(dictType);
        modelConfigMapper.insert(dictType);
        return dictType.getId();
    }

    @Override
    public int updateModelConfig(ModelConfigSaveReqVO updateReqVO) {
        ModelConfigDO updateObj = BeanUtils.toBean(updateReqVO, ModelConfigDO.class);
        if ("NONE".equals(updateObj.getAuthType())) {
            LambdaUpdateWrapper<ModelConfigDO> wrapper = new LambdaUpdateWrapper<>();
            wrapper.eq(ModelConfigDO::getId, updateObj.getId())
                    .set(ModelConfigDO::getAuthMethod, null)
                    .set(ModelConfigDO::getAuthTokenValue, null)
                    .set(ModelConfigDO::getAuthInjectPosition, null)
                    .set(ModelConfigDO::getAuthKeyName, null)
                    .set(ModelConfigDO::getAuthTokenPrefix, null)
                    .set(ModelConfigDO::getAuthDynamicMethod, null)
                    .set(ModelConfigDO::getAuthDynamicUrl, null)
                    .set(ModelConfigDO::getAuthDynamicHeaders, null)
                    .set(ModelConfigDO::getAuthDynamicParams, null)
                    .set(ModelConfigDO::getAuthDynamicBody, null)
                    .set(ModelConfigDO::getAuthExtractPath, null);
            modelConfigMapper.updateById(updateObj);
            modelConfigMapper.update(null, wrapper);
            return 1;
        }

        return modelConfigMapper.updateById(updateObj);
    }

    private void clearAuthFieldsIfNone(ModelConfigDO config) {
        if (config == null || !"NONE".equals(config.getAuthType())) {
            return;
        }
        config.setAuthMethod(null);
        config.setAuthTokenValue(null);
        config.setAuthInjectPosition(null);
        config.setAuthKeyName(null);
        config.setAuthTokenPrefix(null);
        config.setAuthDynamicMethod(null);
        config.setAuthDynamicUrl(null);
        config.setAuthDynamicHeaders(null);
        config.setAuthDynamicParams(null);
        config.setAuthDynamicBody(null);
        config.setAuthExtractPath(null);
    }

    @Override
    public int removeModelConfig(Collection<Long> idList) {
        // 批量删除模型配置详情
        return modelConfigMapper.deleteBatchIds(idList);
    }

    @Override
    public ModelConfigDO getModelConfigById(Long id) {
        return modelConfigMapper.selectById(id);
    }

    @Override
    public List<ModelConfigDO> getModelConfigList() {
        return modelConfigMapper.selectList();
    }

    @Override
    public Map<Long, ModelConfigDO> getModelConfigMap() {
        List<ModelConfigDO> modelConfigList = modelConfigMapper.selectList();
        return modelConfigList.stream()
                .collect(Collectors.toMap(
                        ModelConfigDO::getId,
                        modelConfigDO -> modelConfigDO,
                        // 保留已存在的值
                        (existing, replacement) -> existing
                ));
    }


    /**
     * 根据模型ID查询模型配置详情
     *
     * @param modelId 模型ID
     * @return 模型配置详情
     */
    @Override
    public ModelConfigDO getByModelId(Long modelId,String modelVersion) {
        LambdaQueryWrapper<ModelConfigDO> queryWrapper = Wrappers.lambdaQuery(ModelConfigDO.class)
                .eq(ModelConfigDO::getModelId, modelId)
                .eq(ModelConfigDO::getModelVersion, modelVersion);
        return super.getOne(queryWrapper);
    }

    /**
     * 根据模型ID查询模型配置详情
     *
     * @param modelId 模型ID
     * @return 模型配置详情
     */
    @Override
    public ModelConfigDO getByModelId(Long modelId) {
        LambdaQueryWrapper<ModelConfigDO> queryWrapper = Wrappers.lambdaQuery(ModelConfigDO.class)
                .eq(ModelConfigDO::getModelId, modelId);
        List<ModelConfigDO> list = super.list(queryWrapper);
        return list.size() > 0 ? list.get(0) : null;
    }


    @Override
    public ModelConfigTestRespVO testModelConfig(ModelConfigTestReqVO testReqVO) {
        Date startTime = new Date();
        String clientIp = IpUtils.getIpAddr();
        Long userId = 1L;
        String username = "system";
        try {
            userId = SecurityUtils.getUserId();
            username = SecurityUtils.getUsername();
        } catch (Exception e) {
            // ignore, fallback to system
        }
        ModelConfigTestRespVO result = new ModelConfigTestRespVO();
        List<String> logs = new ArrayList<>();
        result.setLogs(logs);
        result.setSuccess(false);

        Long timeout = testReqVO.getTimeoutSeconds();
        if (timeout == null || timeout <= 0) {
            timeout = 30L;
        }
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(5000);
        factory.setReadTimeout(timeout.intValue() * 1000);
        RestTemplate restTemplate = new RestTemplate(factory);

        try {
            String authToken = null;
            String authKeyName = testReqVO.getAuthKeyName();
            if ("FIXED".equals(testReqVO.getAuthType())) {
                if ("bearer".equalsIgnoreCase(testReqVO.getAuthMethod()) && StringUtils.isBlank(authKeyName)) {
                    authKeyName = "Blade-Auth";
                }
                authToken = testReqVO.getAuthTokenValue();
                logs.add("使用固定 Token 鉴权");
            } else if ("DYNAMIC".equals(testReqVO.getAuthType())) {
                logs.add("开始动态获取 Token...");
                authToken = fetchDynamicToken(testReqVO, restTemplate, logs);
                logs.add("动态 Token 获取成功");
            } else {
                logs.add("无鉴权配置");
            }

            HttpHeaders headers = new HttpHeaders();
            if (StringUtils.isNotBlank(testReqVO.getContentType())) {
                headers.setContentType(org.springframework.http.MediaType.parseMediaType(testReqVO.getContentType()));
            } else {
                headers.setContentType(org.springframework.http.MediaType.APPLICATION_JSON);
            }

            String targetUrl = testReqVO.getApiUrl();
            if (StringUtils.isNotBlank(authToken) && StringUtils.isNotBlank(authKeyName)) {
                if ("Query".equalsIgnoreCase(testReqVO.getAuthInjectPosition())) {
                    String connector = targetUrl.contains("?") ? "&" : "?";
                    targetUrl = targetUrl + connector + authKeyName + "=" + authToken;
                    logs.add("Token 已注入 Query 参数：" + authKeyName);
                } else {
                    headers.set(authKeyName, authToken);
                    logs.add("Token 已注入 Header：" + authKeyName);
                }
            }

            HttpMethod method = HttpMethod.valueOf(testReqVO.getRequestMethod().toUpperCase());
            HttpEntity<?> entity;

            String testBodyStr = testReqVO.getTestBody();

            // 特殊处理 GET 请求：将 Body 参数转换为 Query 参数
            if (method == HttpMethod.GET && StringUtils.isNotBlank(testBodyStr)) {
                try {
                    JSONObject bodyJson = JSON.parseObject(testBodyStr);
                    if (bodyJson != null && !bodyJson.isEmpty()) {
                        StringBuilder urlBuilder = new StringBuilder(targetUrl);
                        for (Map.Entry<String, Object> entry : bodyJson.entrySet()) {
                            if (entry.getValue() != null) {
                                String connector = urlBuilder.toString().contains("?") ? "&" : "?";
                                urlBuilder.append(connector)
                                        .append(entry.getKey())
                                        .append("=")
                                        .append(java.net.URLEncoder.encode(String.valueOf(entry.getValue()), "UTF-8"));
                            }
                        }
                        targetUrl = urlBuilder.toString();
                        logs.add("GET 请求参数已注入 URL：" + targetUrl);
                    }
                } catch (Exception e) {
                    logs.add("GET 请求参数解析失败，尝试原样发送：" + e.getMessage());
                }
            }

            String inputSchema = testReqVO.getInputSchema();
            if (StringUtils.isNotBlank(testBodyStr) && StringUtils.isNotBlank(inputSchema)) {
                try {
                    JSONObject bodyJson = JSON.parseObject(testBodyStr);
                    JSONObject schemaJson = JSON.parseObject(inputSchema);
                    JSONObject properties = schemaJson.getJSONObject("properties");
                    if (properties != null) {
                        for (String key : bodyJson.keySet()) {
                            JSONObject prop = properties.getJSONObject(key);
                            if (prop != null) {
                                // 兼容 type 是数组的情况（例如 ["array", "string"]）
                                String type = "";
                                if (prop.get("type") instanceof JSONArray) {
                                    JSONArray typeArr = prop.getJSONArray("type");
                                    if (typeArr.contains("array")) {
                                        type = "array";
                                    } else if (typeArr.contains("object")) {
                                        type = "object";
                                    } else if (!typeArr.isEmpty()) {
                                        type = typeArr.getString(0);
                                    }
                                } else {
                                    type = prop.getString("type");
                                }

                                Object val = bodyJson.get(key);
                                if ("array".equals(type) && val instanceof String) {
                                    try {
                                        JSONArray arr = JSON.parseArray((String) val);
                                        bodyJson.put(key, arr);
                                    } catch (Exception e) {
                                        String strVal = (String) val;
                                        if (strVal.startsWith("[") && strVal.endsWith("]")) {
                                            // invalid json array, do nothing
                                        } else {
                                            bodyJson.put(key, strVal.split(","));
                                        }
                                    }
                                } else if ("object".equals(type) && val instanceof String) {
                                    try {
                                        JSONObject obj = JSON.parseObject((String) val);
                                        bodyJson.put(key, obj);
                                    } catch (Exception e) {
                                    }
                                }
                            }
                        }
                    }
                    testReqVO.setTestBody(bodyJson.toJSONString());
                } catch (Exception e) {
                    logs.add("根据 Schema 转换参数失败：" + e.getMessage());
                }
            }

            String contentType = testReqVO.getContentType() != null ? testReqVO.getContentType().toLowerCase() : "";
            if (contentType.contains("multipart/form-data") || contentType.contains("application/x-www-form-urlencoded")) {
                String testBody = testReqVO.getTestBody();
                if (StringUtils.isNotBlank(testBody)) {
                    try {
                        JSONObject bodyJson = JSON.parseObject(testBody);
                        LinkedMultiValueMap<String, Object> formData = new LinkedMultiValueMap<>();
                        bodyJson.forEach((k, v) -> {
                            if (v != null) {
                                if (v instanceof java.util.Collection) {
                                    Iterable<?> iter = (Iterable<?>) v;
                                    for (Object item : iter) {
                                        if (item != null) {
                                            String value = String.valueOf(item);
                                            File file = resolveLocalFile(value);
                                            if (file != null && file.exists()) {
                                                formData.add(k, new FileSystemResource(file));
                                                logs.add("文件字段 " + k + " 已加载本地文件：" + file.getAbsolutePath());
                                            } else {
                                                formData.add(k, value);
                                            }
                                        }
                                    }
                                } else {
                                    String value = String.valueOf(v);
                                    File file = resolveLocalFile(value);
                                    if (file != null && file.exists()) {
                                        formData.add(k, new FileSystemResource(file));
                                        logs.add("文件字段 " + k + " 已加载本地文件：" + file.getAbsolutePath());
                                    } else {
                                        formData.add(k, value);
                                    }
                                }
                            }
                        });
                        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
                        entity = new HttpEntity<>(formData, headers);
                        logs.add("请求体已转换为 multipart/form-data 格式");
                    } catch (Exception e) {
                        entity = new HttpEntity<>(testBody, headers);
                        logs.add("请求体 JSON 解析失败，保留原样发送");
                    }
                } else {
                    entity = new HttpEntity<>(headers);
                }
            } else if (method == HttpMethod.GET) {
                // GET 请求不发送 Body
                entity = new HttpEntity<>(headers);
            } else {
                entity = new HttpEntity<>(testReqVO.getTestBody(), headers);
            }

            logs.add("发送 " + method.name() + " 请求：" + targetUrl);
            ResponseEntity<String> response = restTemplate.exchange(targetUrl, method, entity, String.class);

            result.setSuccess(true);
            result.setStatusCode(response.getStatusCodeValue());
            result.setResponseBody(response.getBody());
            result.setResponseHeaders(response.getHeaders());
            logs.add("请求成功，HTTP 状态码：" + response.getStatusCodeValue());

            Date endTime = new Date();
            modelInvokeHistoryService.saveInvokeLogAsync(testReqVO.getModelId(), testReqVO.getModelName(),testReqVO.getModelVersion(),
                    InvokeTypeEnum.API.getType(), testReqVO.getTestBody(), response.getBody(), InvokeStatusEnum.SUCCESS.getStatus(), null,
                    endTime.getTime() - startTime.getTime(), startTime, endTime, clientIp, userId, username);
        } catch (RestClientResponseException e) {
            result.setStatusCode(e.getRawStatusCode());
            result.setResponseBody(e.getResponseBodyAsString());
            result.setErrorMsg("请求返回非 2xx 状态：" + e.getStatusText());
            logs.add("请求返回异常状态：" + e.getRawStatusCode() + " " + e.getStatusText());

            Date endTime = new Date();
            modelInvokeHistoryService.saveInvokeLogAsync(testReqVO.getModelId(), testReqVO.getModelName(),testReqVO.getModelVersion(), InvokeTypeEnum.API.getType(),
                    testReqVO.getTestBody(), e.getResponseBodyAsString(), InvokeStatusEnum.FAILED.getStatus(), e.getStatusText(),
                    endTime.getTime() - startTime.getTime(), startTime, endTime, clientIp, userId, username);
        } catch (Exception e) {
            result.setErrorMsg(e.getMessage());
            logs.add("请求异常：" + e.getMessage());
            log.error("模型配置测试调用异常", e);

            Date endTime = new Date();
            modelInvokeHistoryService.saveInvokeLogAsync(testReqVO.getModelId(), testReqVO.getModelName(),testReqVO.getModelVersion(), InvokeTypeEnum.API.getType(),
                    testReqVO.getTestBody(), null, InvokeStatusEnum.FAILED.getStatus(), e.getMessage(),
                    endTime.getTime() - startTime.getTime(), startTime, endTime, clientIp, userId, username);
        }
        return result;
    }

    private String fetchDynamicToken(ModelConfigTestReqVO testReqVO, RestTemplate restTemplate, List<String> logs) {
        HttpHeaders headers = new HttpHeaders();
        // 默认按 application/x-www-form-urlencoded，可被 authDynamicHeaders 覆盖
        headers.setContentType(org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED);
        if (StringUtils.isNotBlank(testReqVO.getAuthDynamicHeaders())) {
            JSONObject headerObj = JSON.parseObject(testReqVO.getAuthDynamicHeaders());
            headerObj.forEach((k, v) -> headers.set(k, String.valueOf(v)));
        }

        HttpMethod method = HttpMethod.valueOf(testReqVO.getAuthDynamicMethod().toUpperCase());

        // 处理 Query 参数
        String tokenUrl = testReqVO.getAuthDynamicUrl();
        String dynamicBody = testReqVO.getAuthDynamicBody();
        if (method == HttpMethod.GET && StringUtils.isNotBlank(dynamicBody)) {
            try {
                JSONObject bodyJson = JSON.parseObject(dynamicBody);
                if (bodyJson != null && !bodyJson.isEmpty()) {
                    StringBuilder urlBuilder = new StringBuilder(tokenUrl);
                    for (Map.Entry<String, Object> entry : bodyJson.entrySet()) {
                        if (entry.getValue() != null) {
                            String connector = urlBuilder.toString().contains("?") ? "&" : "?";
                            urlBuilder.append(connector)
                                    .append(entry.getKey())
                                    .append("=")
                                    .append(java.net.URLEncoder.encode(String.valueOf(entry.getValue()), "UTF-8"));
                        }
                    }
                    tokenUrl = urlBuilder.toString();
                    logs.add("Token 接口 GET 参数已注入 URL：" + tokenUrl);
                }
            } catch (Exception e) {
                logs.add("Token 接口 GET 参数解析失败，尝试原样发送：" + e.getMessage());
            }
        }

        if (StringUtils.isNotBlank(testReqVO.getAuthDynamicParams())) {
            UriComponentsBuilder uriBuilder = UriComponentsBuilder.fromHttpUrl(tokenUrl);
            JSONObject paramObj = JSON.parseObject(testReqVO.getAuthDynamicParams());
            paramObj.forEach((k, v) -> uriBuilder.queryParam(k, String.valueOf(v)));
            tokenUrl = uriBuilder.toUriString();
            logs.add("Token 接口 Query 参数：" + testReqVO.getAuthDynamicParams());
        }

        HttpEntity<String> entity;
        if (method == HttpMethod.GET) {
            entity = new HttpEntity<>(headers);
        } else {
            entity = new HttpEntity<>(testReqVO.getAuthDynamicBody(), headers);
        }

        logs.add("请求 Token 接口：" + tokenUrl);
        ResponseEntity<String> response = restTemplate.exchange(tokenUrl, method, entity, String.class);
        String body = response.getBody();
        if (StringUtils.isBlank(body)) {
            throw new ServiceException("动态 Token 接口返回为空");
        }

        JSONObject json = JSON.parseObject(body);
        String token = extractByPath(json, testReqVO.getAuthExtractPath());
        if (StringUtils.isBlank(token)) {
            throw new ServiceException("未从 Token 接口响应中提取到 Token，路径：" + testReqVO.getAuthExtractPath());
        }

        return buildAuthToken(testReqVO.getAuthTokenPrefix(), token);
    }

    private String buildAuthToken(String prefix, String token) {
        if (StringUtils.isBlank(prefix)) {
            return token;
        }
        String normalizedPrefix = prefix.trim();
        if (!normalizedPrefix.endsWith(" ")) {
            normalizedPrefix = normalizedPrefix + " ";
        }
        return normalizedPrefix + (token == null ? "" : token.trim());
    }

    private String extractByPath(JSONObject json, String path) {
        if (StringUtils.isBlank(path)) {
            return json.toJSONString();
        }
        Object current = json;
        List<String> keys = Arrays.asList(path.split("\\."));
        for (String key : keys) {
            if (current instanceof JSONObject) {
                current = ((JSONObject) current).get(key);
            } else {
                return null;
            }
        }
        return current == null ? null : String.valueOf(current);
    }

    /**
     * 将文件访问地址还原为本地文件（用于 multipart 请求体上传本地文件）
     *
     * <p>按 {@link Constants#RESOURCE_PREFIX} 标记定位相对路径，不依赖当前请求上下文；
     * 原实现通过 serverConfig.getUrl() 取域名做前缀比对，在异步线程上会抛 NullPointerException。</p>
     *
     * @param filePath 参数值，可能是文件访问地址或本地绝对路径
     * @return 存在的本地文件；无法识别或文件不存在时返回 null
     */
    private File resolveLocalFile(String filePath) {
        if (StringUtils.isBlank(filePath)) {
            return null;
        }
        filePath = filePath.trim();

        String relativePath = StringUtils.substringAfter(filePath, Constants.RESOURCE_PREFIX + "/");
        if (StringUtils.isNotBlank(relativePath)) {
            File file = new File(buildLocalStoragePath(relativePath));
            if (file.exists()) {
                return file;
            }
        }

        File file = new File(filePath);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    /**
     * 拼接本地存储绝对路径，兼容 storagePath 结尾缺少分隔符的配置
     *
     * @param relativePath 相对存储根目录的路径
     * @return 本地存储绝对路径
     */
    private String buildLocalStoragePath(String relativePath) {
        String base = storagePath;
        if (!base.endsWith("/") && !base.endsWith("\\")) {
            base = base + "/";
        }
        String path = relativePath.startsWith("/") ? relativePath.substring(1) : relativePath;
        return base + path;
    }

    /**
     * 导入模型配置详情数据
     *
     * @param importExcelList 模型配置详情数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    @Override
    public String importModelConfig(List<ModelConfigRespVO> importExcelList, boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(importExcelList) || importExcelList.size() == 0) {
            throw new ServiceException("导入数据不能为空！");
        }

        int successNum = 0;
        int failureNum = 0;
        List<String> successMessages = new ArrayList<>();
        List<String> failureMessages = new ArrayList<>();

        for (ModelConfigRespVO respVO : importExcelList) {
            try {
                ModelConfigDO modelConfigDO = BeanUtils.toBean(respVO, ModelConfigDO.class);
                Long modelConfigId = respVO.getId();
                if (isUpdateSupport) {
                    if (modelConfigId != null) {
                        ModelConfigDO existingModelConfig = modelConfigMapper.selectById(modelConfigId);
                        if (existingModelConfig != null) {
                            modelConfigMapper.updateById(modelConfigDO);
                            successNum++;
                            successMessages.add("数据更新成功，ID为 " + modelConfigId + " 的模型配置详情记录。");
                        } else {
                            failureNum++;
                            failureMessages.add("数据更新失败，ID为 " + modelConfigId + " 的模型配置详情记录不存在。");
                        }
                    } else {
                        failureNum++;
                        failureMessages.add("数据更新失败，某条记录的ID不存在。");
                    }
                } else {
                    QueryWrapper<ModelConfigDO> queryWrapper = new QueryWrapper<>();
                    queryWrapper.eq("id", modelConfigId);
                    ModelConfigDO existingModelConfig = modelConfigMapper.selectOne(queryWrapper);
                    if (existingModelConfig == null) {
                        modelConfigMapper.insert(modelConfigDO);
                        successNum++;
                        successMessages.add("数据插入成功，ID为 " + modelConfigId + " 的模型配置详情记录。");
                    } else {
                        failureNum++;
                        failureMessages.add("数据插入失败，ID为 " + modelConfigId + " 的模型配置详情记录已存在。");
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
}
