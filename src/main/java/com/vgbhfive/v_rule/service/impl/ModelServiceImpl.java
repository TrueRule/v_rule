package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.google.gson.Gson;
import com.vgbhfive.v_rule.common.config.AuditMetaObjectHandler;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.enums.ThirdStatusType;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * @author: vgbhfive
 * @date: 2026/7/10 0:25
 */
@Service
public class ModelServiceImpl implements ModelService {

    private static final Logger logger = LoggerFactory.getLogger(ModelServiceImpl.class);

    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private AuditMetaObjectHandler auditMetaObjectHandler;
    @Resource
    private RedisUtil redisUtil;
    @Autowired
    private LineMapper lineMapper;
    @Resource
    private HttpUtil httpUtil;
    @Resource
    private Gson gson;
    @Resource
    private RestTemplate restTemplate;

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

        int totalPage = totalCount == 0 ? 0 : (totalCount - 1) / limit + 1;
        PageResponse<ModelListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, modelListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    public ResponseContent create(ModelEntity modelEntity, Boolean isUpdate) {
        try {
            modelEntity.setId(null);
            modelEntity.setModel(modelEntity.getFile().getBytes()); // file转换为二进制数据
            modelEntity.setModelName(modelEntity.getFile().getOriginalFilename());
            modelEntity.setStatus(ThirdStatusType.INIT.getType());
            modelEntity.setIsDelete(0);
            int insert = modelMapper.insert(modelEntity);
            if (insert < 1) {
                throw new DataBaseException("新增模型失败");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return ResponseContent.success(String.format("模型%s成功", isUpdate ? "修改" : "新增"));
    }

    @Override
    public ResponseContent update(ModelEntity modelEntity) {
        ModelEntity oldModelEntity = new ModelEntity();
        oldModelEntity.setIsDelete(1);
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
    public ResponseContent info(Integer id) {
        return ResponseContent.success(modelMapper.selectById(id));
    }

    @Override
    public ResponseContent trial(ModelEntity modelEntity) {
        LineEntity lineEntity = lineMapper.selectByLineNo(modelEntity.getLineNo());
        if (Objects.isNull(lineEntity) || Strings.isBlank(lineEntity.getModelUrl())) {
            throw new DataBaseException("模型试算部署异常！");
        }

        ModelEntity entity = modelMapper.selectById(modelEntity.getId());
        if (Objects.isNull(entity)) {
            throw new DataBaseException("模型试算部署异常！");
        }

        String modelUrl = lineEntity.getModelUrl();
        // 1. 模型部署并试算
        String trialUrl = modelUrl + "/internal/trial";

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("model_file", new NamedByteArrayResource(entity.getModel(), entity.getModelName()));
        body.add("line_no", entity.getLineNo());
        body.add("model_version", entity.getModelVersion());
        body.add("model_name", entity.getModelName());
        body.add("score_type", entity.getScoreType());
        body.add("req_id", modelEntity.getReqId());
        if (entity.getScoreA() != null) {
            body.add("score_a", entity.getScoreA().toString());
        }
        if (entity.getScoreB() != null) {
            body.add("score_b", entity.getScoreB().toString());
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        ResponseEntity<String> responseEntity;
        try {
            responseEntity = restTemplate.postForEntity(trialUrl, new HttpEntity<>(body, headers), String.class);
        } catch (Exception e) {
            logger.error("trial 请求失败 url={} error={}", trialUrl, e.getMessage());
            throw new DataBaseException("模型试算部署异常！");
        }

        String resp = responseEntity.getBody();
        Map<String, Object> response = gson.fromJson(resp, Map.class);
        if (Objects.isNull(response) || !response.containsKey("status") || !response.get("status").equals(0)) {
            throw new DataBaseException("模型试算部署异常！");
        }

        // 2. 成功返回后将key 放入redis，连续两次在10分钟内成功后则修改模型状态为[试算]
        String key = String.format("%s_%s", entity.getLineNo(), entity.getModelName());
        redisUtil.setSet(key, entity.getReqId(), 10, TimeUnit.MINUTES);
        if (redisUtil.getSetSize(key) >= 2) {
            auditMetaObjectHandler.fillUpdate(entity);
            modelMapper.updateStatusTrial(ThirdStatusType.TRIAL.getType(), entity);
        }
        return ResponseContent.success(resp);
    }

    @Override
    public ResponseContent deploy(ModelEntity modelEntity) {
        LineEntity lineEntity = lineMapper.selectByLineNo(modelEntity.getLineNo());
        if (Objects.isNull(lineEntity) || Strings.isBlank(lineEntity.getModelUrl())) {
            throw new DataBaseException("模型上线部署异常！");
        }

        ModelEntity entity = modelMapper.selectById(modelEntity.getId());
        if (Objects.isNull(entity)) {
            throw new DataBaseException("模型上线部署异常！");
        }

        String modelUrl = lineEntity.getModelUrl();
        // 1. 模型部署
        String deployUrl = modelUrl + "/internal/online";

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("model_file", new NamedByteArrayResource(entity.getModel(), entity.getModelName()));
        body.add("line_no", entity.getLineNo());
        body.add("model_version", entity.getModelVersion());
        body.add("model_name", entity.getModelName());
        body.add("score_type", entity.getScoreType());
        if (entity.getScoreA() != null) {
            body.add("score_a", entity.getScoreA().toString());
        }
        if (entity.getScoreB() != null) {
            body.add("score_b", entity.getScoreB().toString());
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        ResponseEntity<String> responseEntity;
        try {
            responseEntity = restTemplate.postForEntity(deployUrl, new HttpEntity<>(body, headers), String.class);
        } catch (Exception e) {
            logger.error("trial 请求失败 url={} error={}", deployUrl, e.getMessage());
            throw new DataBaseException("模型上线部署异常！");
        }
        String resp = responseEntity.getBody();
        Map<String, Object> response = gson.fromJson(resp, Map.class);
        logger.info("response={}", response);

        // 2. 更新模型状态
        auditMetaObjectHandler.fillUpdate(entity);
        modelMapper.updateStatusTrial(ThirdStatusType.SUCCESS.getType(), entity);

        return ResponseContent.success(response.get("message"));
    }

    /**
     * ByteArrayResource 子类，覆写 getFilename() 使 RestTemplate 在 Content-Disposition
     * 中正确写入 filename，服务端据此判断文件格式（.pkl / .joblib）。
     */
    private static class NamedByteArrayResource extends ByteArrayResource {

        private final String filename;

        NamedByteArrayResource(byte[] byteArray, String filename) {
            super(byteArray);
            this.filename = filename;
        }

        @Override
        public String getFilename() {
            return filename;
        }
    }

}
