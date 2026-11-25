package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.feature.FeatureQueryParam;
import com.vgbhfive.v_rule.entity.FeatureEntity;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2026/8/3 21:24
 */
public interface FeatureService {

    ResponseContent queryList(FeatureQueryParam param);

    ResponseContent create(FeatureEntity featureEntity, boolean isUpdate);

    ResponseContent update(FeatureEntity featureEntity);

    ResponseContent detail(Integer id);

    ResponseContent updateValid(Integer id, Integer status);

    ResponseContent trial(FeatureEntity featureEntity);

    ResponseContent deploy(FeatureEntity featureEntity);

}
