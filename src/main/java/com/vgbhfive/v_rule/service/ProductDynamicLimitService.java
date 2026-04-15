package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.dto.product.ProductQueryParam;
import com.vgbhfive.v_rule.entity.ProductDynamicLimitEntity;

import java.util.List;
import java.util.Set;

/**
 * @Author vgbhfive
 * @Date 2026/3/31 17:36
 */
public interface ProductDynamicLimitService {

    ResponseContent queryList(ProductQueryParam param);

    ResponseContent create(ProductDynamicLimitEntity productDynamicLimitEntity, boolean isUpdate);

    ResponseContent update(ProductDynamicLimitEntity productDynamicLimitEntity);

    List<SceneStruct.DynamicProductLimit> queryDynamicLimitByProductNos(Set<String> productNos);

}
