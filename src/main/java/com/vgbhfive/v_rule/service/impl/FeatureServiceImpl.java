package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.google.gson.Gson;
import com.vgbhfive.v_rule.common.config.AuditMetaObjectHandler;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.enums.ThirdStatusType;
import com.vgbhfive.v_rule.common.exception.DataBaseException;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.common.utils.HttpUtil;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.PageResponse;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.feature.*;
import com.vgbhfive.v_rule.entity.FeatureDetailEntity;
import com.vgbhfive.v_rule.entity.FeatureEntity;
import com.vgbhfive.v_rule.entity.LineEntity;
import com.vgbhfive.v_rule.mapper.FeatureDetailMapper;
import com.vgbhfive.v_rule.mapper.FeatureMapper;
import com.vgbhfive.v_rule.mapper.LineMapper;
import com.vgbhfive.v_rule.service.FeatureService;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author: vgbhfive
 * @date: 2026/8/3 21:25
 */
@Service
public class FeatureServiceImpl implements FeatureService {

    private static final Logger logger = LoggerFactory.getLogger(FeatureServiceImpl.class);

    @Autowired
    private FeatureMapper featureMapper;
    @Autowired
    private FeatureDetailMapper featureDetailMapper;
    @Autowired
    private LineMapper lineMapper;
    @Autowired
    private HttpUtil httpUtil;
    @Autowired
    private Gson gson;
    @Autowired
    private AuditMetaObjectHandler auditMetaObjectHandler;

    @Override
    public ResponseContent queryList(FeatureQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<FeatureListDto> featureListDtoList = Objects.isNull(lineList) || !lineList.isEmpty() ?
                featureMapper.queryList(param, start, limit) : new ArrayList<>();
        int totalCount = Objects.isNull(lineList) || !lineList.isEmpty() ?
                featureMapper.queryTotalCount(param) : 0;

        int totalPage = totalCount == 0 ? 0 : (totalCount - 1) / limit + 1;
        PageResponse<FeatureListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, featureListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    public ResponseContent create(FeatureEntity featureEntity, boolean isUpdate) {
        if (isUpdate) {
            featureEntity.setVersion(featureEntity.getVersion() + 1);
        } else {
            featureEntity.setVersion(1);
        }
        int insertDetail = buildDetailListAndInsert(featureEntity);
        if (insertDetail != featureEntity.getDetailEntityList().size()) {
            throw new DataBaseException("创建SQL特征失败");
        }
        featureEntity.setId(null);
        featureEntity.setIsDelete(0);
        int insert = featureMapper.insert(featureEntity);
        if (insert < 1) {
            throw new DataBaseException("创建SQL特征失败");
        }
        return ResponseContent.success(String.format("%sSQL特征成功", isUpdate ? "修改" : "新增"));
    }

    private int buildDetailListAndInsert(FeatureEntity entity) {
        if (entity.getDetailEntityList().isEmpty()) {
            return 0;
        }
        for (FeatureDetailEntity detailEntity : entity.getDetailEntityList()) {
            detailEntity.setFeatureKey(entity.getFeatureKey());
            detailEntity.setIsDelete(0);
        }
        entity.getDetailEntityList().forEach(auditMetaObjectHandler::fillInsert);
        return featureDetailMapper.batchInsert(entity.getDetailEntityList());
    }

    @Override
    public ResponseContent update(FeatureEntity featureEntity) {
        FeatureDetailEntity oldFeatureDetailEntity = new FeatureDetailEntity();
        oldFeatureDetailEntity.setIsDelete(1);
        int updateDetail = featureDetailMapper.update(oldFeatureDetailEntity,
                new UpdateWrapper<FeatureDetailEntity>().
                        eq("feature_key", featureEntity.getFeatureKey()).eq("is_delete", 0));
        if (updateDetail < 0) {
            throw new DataBaseException("更新SQL特征失败");
        }
        FeatureEntity oldFeatureEntity = new FeatureEntity();
        oldFeatureEntity.setIsDelete(1);
        int update = featureMapper.update(oldFeatureEntity,
                new UpdateWrapper<FeatureEntity>().eq("id", featureEntity.getId()).eq("is_delete", 0));
        if (update < 1) {
            throw new DataBaseException("更新SQL特征失败");
        }
        return this.create(featureEntity, true);
    }

    @Override
    public ResponseContent detail(Integer id) {
        FeatureEntity entity = featureMapper.selectById(id);
        entity.setDetailEntityList(featureDetailMapper.selectByFeatureKey(entity.getFeatureKey()));
        return ResponseContent.success(entity);
    }

    @Override
    public ResponseContent updateValid(Integer id, Integer status) {
        if (Objects.isNull(id)) {
            throw new ParamException("无效参数");
        }
        FeatureEntity oldFeatureEntity = new FeatureEntity();
        oldFeatureEntity.setIsValid(status);
        int update = featureMapper.update(oldFeatureEntity,
                new UpdateWrapper<FeatureEntity>().eq("id", id));
        if (update < 1) {
            throw new DataBaseException("更新特征状态失败");
        }
        return ResponseContent.success("更新特征状态成功");
    }

    @Override
    public ResponseContent trial(FeatureEntity featureEntity) {
        LineEntity lineEntity = lineMapper.selectByLineNo(featureEntity.getLineNo());
        if (Objects.isNull(lineEntity) || StringUtils.isBlank(lineEntity.getFeatureUrl())) {
            throw new DataBaseException("SQL特征部署异常！");
        }

        // SQL特征试算
        String url = lineEntity.getFeatureUrl() + "/feature/manage/trial";
        FeatureTrial trial = new FeatureTrial();
        trial.setSqlContext(featureEntity.getSqlContext());
        trial.setDetailList(detailToRunning(featureEntity.getDetailEntityList()));

        try {
            String resp = httpUtil.post(url, gson.toJson(trial));
            ResponseContent response = gson.fromJson(resp, ResponseContent.class);
            return ResponseContent.success(response.getData());
        } catch (Exception e) {
            logger.error("SQL特征试算请求失败, url: {}", url, e);
            return ResponseContent.error("SQL特征试算异常！");
        }
    }

    private List<FeatureRunningDetail> detailToRunning(List<FeatureDetailEntity> detailEntityList) {
        List<FeatureRunningDetail> featureRunningDetailList = new ArrayList<>();
        detailEntityList.forEach(detailEntity -> {
            FeatureRunningDetail featureRunningDetail = new FeatureRunningDetail();
            featureRunningDetail.setParam(detailEntity.getParam());
            featureRunningDetail.setValue(detailEntity.getTrialValue());
            featureRunningDetailList.add(featureRunningDetail);
        });
        return featureRunningDetailList;
    }

    @Override
    public ResponseContent deploy(FeatureEntity featureEntity) {
        LineEntity lineEntity = lineMapper.selectByLineNo(featureEntity.getLineNo());
        if (Objects.isNull(lineEntity) || StringUtils.isBlank(lineEntity.getFeatureUrl())) {
            throw new DataBaseException("SQL特征部署异常！");
        }

        FeatureEntity entity = featureMapper.selectById(featureEntity.getId());
        if (Objects.isNull(entity)) {
            throw new DataBaseException("SQL特征部署异常！");
        }
        entity.setDetailEntityList(featureDetailMapper.selectByFeatureKey(entity.getFeatureKey()));

        // SQL特征上线
        String url = lineEntity.getFeatureUrl() + "/feature/manage/deploy";

        FeatureDeploy deploy = new FeatureDeploy();
        deploy.setLineNo(featureEntity.getLineNo());
        deploy.setSqlContext(entity.getSqlContext());
        deploy.setFeatureKey(entity.getFeatureKey());
        deploy.setFeatureVersion(Constant.FEATURE_CORE_VERSION);

        ResponseContent response;
        try {
            String resp = httpUtil.post(url, gson.toJson(deploy));
            response = gson.fromJson(resp, ResponseContent.class);
        } catch (Exception e) {
            logger.error("SQL特征部署请求失败, url: {}", url, e);
            return ResponseContent.error("SQL特征部署异常！");
        }

        if (Objects.isNull(response) || !Objects.equals(response.getStatus(), 200)) {
            return ResponseContent.error(Objects.isNull(response) || StringUtils.isBlank(response.getMsg())
                    ? "SQL特征部署失败" : response.getMsg());
        }

        FeatureEntity updateEntity = new FeatureEntity();
        updateEntity.setStatus(ThirdStatusType.SUCCESS.getType());
        int update = featureMapper.update(updateEntity,
                new UpdateWrapper<FeatureEntity>().eq("id", entity.getId()));
        if (update < 1) {
            return ResponseContent.error("SQL特征状态更新失败");
        }
        return ResponseContent.success(response.getData());
    }

}
