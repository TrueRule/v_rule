package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.google.gson.Gson;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.enums.ModelStatusType;
import com.vgbhfive.v_rule.common.exception.DataBaseException;
import com.vgbhfive.v_rule.common.utils.HttpUtil;
import com.vgbhfive.v_rule.common.utils.RedisUtil;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.PageResponse;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.model.ModelListDto;
import com.vgbhfive.v_rule.dto.model.ModelListQueryParam;
import com.vgbhfive.v_rule.entity.LineEntity;
import com.vgbhfive.v_rule.entity.ModelEntity;
import com.vgbhfive.v_rule.mapper.LineMapper;
import com.vgbhfive.v_rule.mapper.ModelMapper;
import com.vgbhfive.v_rule.service.ModelService;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * @author: vgbhfive
 * @date: 2026/7/10 0:25
 */
@Service
public class ModelServiceImpl implements ModelService {

    @Autowired
    private ModelMapper modelMapper;
    @Resource
    private RedisUtil redisUtil;
    @Autowired
    private LineMapper lineMapper;
    @Resource
    private HttpUtil httpUtil;
    @Resource
    private Gson gson;

    @Override
    public ResponseContent queryList(ModelListQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<ModelListDto> modelListDtoList = Objects.isNull(lineList) || !lineList.isEmpty() ?
                modelMapper.queryList(param, start, limit) : new ArrayList<>();
        int totalCount = Objects.isNull(lineList) || !lineList.isEmpty() ?
                modelMapper.queryTotalCount(param) : 0;

        int totalPage = (totalCount - 1) / limit + 1;
        PageResponse<ModelListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, modelListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    public ResponseContent create(ModelEntity modelEntity, Boolean isUpdate) {
        Date now = new Date();
        if (!isUpdate) {
            modelEntity.setCreateAt(now);
        }
        modelEntity.setId(null);
//        modelEntity.setModel(modelEntity.getFile().getBytes()); TODO
        modelEntity.setStatus(ModelStatusType.INIT.getType());
        modelEntity.setIsDelete(0);
        modelEntity.setUpdateAt(now);
        int insert = modelMapper.insert(modelEntity);
        if (insert < 1) {
            throw new DataBaseException("新增模型失败");
        }
        return ResponseContent.success(String.format("模型%s成功", isUpdate ? "修改" : "新增"));
    }

    @Override
    public ResponseContent update(ModelEntity modelEntity) {
        ModelEntity oldModelEntity = new ModelEntity();
        oldModelEntity.setIsDelete(1);
        oldModelEntity.setUpdateAt(new Date());
        int update = modelMapper.update(oldModelEntity,
                new UpdateWrapper<ModelEntity>().eq("id", modelEntity.getId()).eq("is_delete", 0));
        if (update < 1) {
            throw new DataBaseException("修改模型失败");
        }
        // 模型修改时删除有效期内的试算结果
        String key = String.format("%s_%s", modelEntity.getLineNo(), modelEntity.getModelName());
        redisUtil.delete(key);
        return this.create(modelEntity, true);
    }

    @Override
    public ResponseContent info(ModelEntity modelEntity) {
        return ResponseContent.success(modelMapper.selectById(modelEntity.getId()));
    }

    @Override
    public ResponseContent trial(ModelEntity modelEntity) {
        LineEntity lineEntity = lineMapper.selectByLineNo(modelEntity.getLineNo());
        if (Objects.isNull(lineEntity) || Strings.isBlank(lineEntity.getModelUrl())) {
            throw new DataBaseException("模型试算部署异常！");
        }

        String modelUrl = lineEntity.getModelUrl();
        // 1. 模型部署并试算
        String trialUrl = modelUrl + "/saturn/trial/" + modelEntity.getLineNo() + "/" + modelEntity.getModelName();
        Map<String, Object> params = new HashMap<>();
        params.put("lineNo", modelEntity.getLineNo());
        params.put("modelName", modelEntity.getModelName());
        params.put("model", modelEntity.getFile());
        params.put("scoreType", modelEntity.getScoreType());
        params.put("scoreA", modelEntity.getScoreA());
        params.put("scoreB", modelEntity.getScoreB());
        String resp = httpUtil.post(trialUrl, params);

        Map<String, Object> response = gson.fromJson(resp, Map.class);
        if (Objects.isNull(response) || !response.containsKey("status") || !response.get("status").equals(0)) {
            throw new DataBaseException("模型试算部署异常！");
        }

        // 2. 成功返回后将key 放入redis，连续两次在10分钟内成功后则修改模型状态为[试算]
        String key = String.format("%s_%s", modelEntity.getLineNo(), modelEntity.getModelName());
        redisUtil.setSet(key, modelEntity.getReqId(), 10, TimeUnit.MINUTES);
        if (redisUtil.getSetSize(key) >= 2) {
            modelMapper.updateStatusTrial(ModelStatusType.TRIAL.getType(), modelEntity.getId());
        }
        return ResponseContent.success(resp);
    }

    @Override
    public ResponseContent deploy(ModelEntity modelEntity) {
        LineEntity lineEntity = lineMapper.selectByLineNo(modelEntity.getLineNo());
        if (Objects.isNull(lineEntity) || Strings.isBlank(lineEntity.getModelUrl())) {
            throw new DataBaseException("模型上线部署异常！");
        }

        String modelUrl = lineEntity.getModelUrl();
        // 1. 模型部署
        String deployUrl = modelUrl + "/saturn/deploy";
        Map<String, Object> params = new HashMap<>();
        params.put("lineNo", modelEntity.getLineNo());
        params.put("modelName", modelEntity.getModelName());
        params.put("model", modelEntity.getFile());
        params.put("scoreType", modelEntity.getScoreType());
        params.put("scoreA", modelEntity.getScoreA());
        params.put("scoreB", modelEntity.getScoreB());
        params.put("deployAt", new Date());
        String resp = httpUtil.post(deployUrl, params);

        return ResponseContent.success(resp);
    }

}
