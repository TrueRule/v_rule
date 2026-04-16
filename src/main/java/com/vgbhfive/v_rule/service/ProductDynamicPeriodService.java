package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.dto.deploy.VersionDiffDetail;
import com.vgbhfive.v_rule.dto.product.ProductQueryParam;
import com.vgbhfive.v_rule.entity.ProductDynamicPeriodEntity;

import java.util.List;
import java.util.Set;

/**
 * @Author vgbhfive
 * @Date 2026/3/31 20:10
 */
public interface ProductDynamicPeriodService {

    ResponseContent queryList(ProductQueryParam param);

    ResponseContent create(ProductDynamicPeriodEntity productDynamicPeriodEntity, boolean isUpdate);

    ResponseContent update(ProductDynamicPeriodEntity productDynamicPeriodEntity);

    List<SceneStruct.ProductDynamicPeriod> queryDynamicPeriodByProductNos(Set<String> productNos);

    List<VersionDiffDetail> queryDeployDiff(List<SceneStruct.ProductDynamicPeriod> productDynamicPeriodList, List<SceneStruct.ProductDynamicPeriod> lastProductDynamicPeriodList) throws Exception;

}
