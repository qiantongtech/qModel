package tech.qiantong.qmodel.module.model.service.calc.engine;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import tech.qiantong.qmodel.common.exception.ServiceException;
import tech.qiantong.qmodel.common.utils.DictUtils;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigTestReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigTestRespVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelData.ModelApiMapItemDO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelData.ModelDataApiDO;
import tech.qiantong.qmodel.module.model.dal.dataobject.calc.ModelCalcDO;
import tech.qiantong.qmodel.module.model.dal.mapper.modelData.ModelApiMapItemMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import tech.qiantong.qmodel.module.model.service.config.IModelConfigService;
import tech.qiantong.qmodel.module.model.service.modelData.IModelDataApiService;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Resolves task input parameters from an optional bound data API. */
@Component
public class DataApiParameterResolver {

    private final IModelConfigService modelConfigService;
    private final IModelDataApiService modelDataApiService;
    private final ModelApiMapItemMapper modelApiMapItemMapper;

    public DataApiParameterResolver(IModelConfigService modelConfigService,
                                    IModelDataApiService modelDataApiService,
                                    ModelApiMapItemMapper modelApiMapItemMapper) {
        this.modelConfigService = modelConfigService;
        this.modelDataApiService = modelDataApiService;
        this.modelApiMapItemMapper = modelApiMapItemMapper;
    }

    public Map<String, Object> resolve(ModelCalcDO calc, Map<String, Object> inputParams,
                                       List<String> logBuffer) {
        Map<String, Object> resolved = new LinkedHashMap<>();
        if (inputParams != null) {
            resolved.putAll(inputParams);
        }
        if (calc == null) {
            return resolved;
        }
        Long apiId = calc.getDataApiId() != null ? calc.getDataApiId() : calc.getResourceId();
        if (apiId == null) {
            return resolved;
        }

        ModelDataApiDO dataApi = modelDataApiService.getModelDataApiById(apiId);
        if (dataApi == null || Boolean.FALSE.equals(dataApi.getValidFlag())
                || Boolean.TRUE.equals(dataApi.getDelFlag())) {
            throw new ServiceException("绑定的数据 API 不存在或已停用");
        }

        ModelConfigTestReqVO request = new ModelConfigTestReqVO();
        request.setApiUrl(dataApi.getApiUrl());
        String methodLabel = DictUtils.getDictLabel("model_access_mode", dataApi.getRequestMethod());
        request.setRequestMethod(methodLabel != null && !methodLabel.isEmpty()
                ? methodLabel.toUpperCase()
                : String.valueOf(dataApi.getRequestMethod()).toUpperCase());
        request.setContentType(dataApi.getContentType());
        request.setTimeoutSeconds(dataApi.getTimeoutSeconds());
        request.setAuthType(dataApi.getAuthType());
        request.setAuthMethod(dataApi.getAuthMethod());
        request.setAuthInjectPosition(dataApi.getAuthInjectPos());
        request.setAuthKeyName(dataApi.getAuthKeyName());
        request.setAuthTokenPrefix(dataApi.getAuthTokenPrefix());
        request.setAuthTokenValue(dataApi.getAuthTokenValue());
        request.setAuthDynamicMethod(dataApi.getAuthDynMethod());
        request.setAuthDynamicUrl(dataApi.getAuthDynUrl());
        request.setAuthDynamicHeaders(dataApi.getAuthDynHeaders());
        request.setAuthDynamicParams(dataApi.getAuthDynParams());
        request.setAuthDynamicBody(dataApi.getAuthDynBody());
        request.setAuthExtractPath(dataApi.getAuthExtractPath());
        request.setTestBody(JSON.toJSONString(resolved));

        ModelConfigTestRespVO response = modelConfigService.testModelConfig(request);
        if (response == null || !Boolean.TRUE.equals(response.getSuccess())) {
            throw new ServiceException("绑定数据 API 调用失败："
                    + (response == null ? "无响应" : response.getErrorMsg()));
        }
        JSONObject root = parseResponseRoot(response.getResponseBody());
        if (root.isEmpty()) {
            throw new ServiceException("绑定数据 API 返回结果为空或不是 JSON 对象");
        }
        // 优先按任务私有映射模板取值；无映射时兼容旧逻辑：按同名字段覆盖入参
        List<ModelApiMapItemDO> items = calc.getApiMapId() == null ? Collections.emptyList()
                : modelApiMapItemMapper.selectList(new QueryWrapper<ModelApiMapItemDO>()
                .eq("map_id", calc.getApiMapId()).orderByAsc("id"));
        if (!items.isEmpty()) {
            int matched = 0;
            for (ModelApiMapItemDO item : items) {
                Object value = extractByPath(root, item.getFieldPath());
                if (value != null) {
                    resolved.put(item.getParamKey(), value);
                    matched++;
                }
            }
            if (logBuffer != null) {
                logBuffer.add("绑定数据 API 调用成功，按映射模板注入 " + matched + " 个参数");
            }
            return resolved;
        }
        Map<String, Object> returned = unwrapData(root);
        resolved.replaceAll((key, value) -> returned.containsKey(key) ? returned.get(key) : value);
        if (logBuffer != null) {
            logBuffer.add("绑定数据 API 调用成功，匹配并注入 " + countMatched(resolved, returned) + " 个参数");
        }
        return resolved;
    }

    private static int countMatched(Map<String, Object> input, Map<String, Object> returned) {
        int count = 0;
        for (String key : input.keySet()) {
            if (returned.containsKey(key)) {
                count++;
            }
        }
        return count;
    }

    private static Map<String, Object> unwrapData(JSONObject root) {
        Object data = root.get("data");
        if (data instanceof JSONObject) {
            return new LinkedHashMap<>((JSONObject) data);
        }
        return new LinkedHashMap<>(root);
    }

    /**
     * 按字段路径取值，支持 data.stationId、data.recentLevels、data.forecast[0].tempMax
     */
    @SuppressWarnings("unchecked")
    private static Object extractByPath(Object root, String path) {
        if (root == null || path == null || path.trim().isEmpty()) {
            return null;
        }
        Object cur = root;
        for (String seg : path.split("\\.")) {
            if (cur == null) {
                return null;
            }
            String key = seg;
            Integer index = null;
            int lb = seg.indexOf('[');
            if (lb >= 0 && seg.endsWith("]")) {
                key = seg.substring(0, lb);
                try {
                    index = Integer.parseInt(seg.substring(lb + 1, seg.length() - 1));
                } catch (NumberFormatException ignored) {
                    index = null;
                }
            }
            if (!key.isEmpty()) {
                if (cur instanceof Map) {
                    cur = ((Map<String, Object>) cur).get(key);
                } else {
                    return null;
                }
            }
            if (index != null) {
                if (cur instanceof List) {
                    List<Object> list = (List<Object>) cur;
                    cur = index >= 0 && index < list.size() ? list.get(index) : null;
                } else {
                    return null;
                }
            }
        }
        return cur;
    }

    private static JSONObject parseResponseRoot(String responseBody) {
        if (responseBody == null || responseBody.trim().isEmpty()) {
            return new JSONObject();
        }
        Object parsed;
        try {
            parsed = JSON.parse(responseBody);
        } catch (Exception e) {
            throw new ServiceException("绑定数据 API 返回结果不是合法 JSON");
        }
        if (!(parsed instanceof JSONObject)) {
            return new JSONObject();
        }
        return (JSONObject) parsed;
    }
}
