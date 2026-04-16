package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.dto.product.ProductDynamicPeriodListDto;
import com.vgbhfive.v_rule.dto.product.ProductQueryParam;
import com.vgbhfive.v_rule.entity.ProductDynamicPeriodEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

/**
 * @Author vgbhfive
 * @Date 2026/3/31 20:12
 */
@Mapper
public interface ProductDynamicPeriodMapper extends BaseMapper<ProductDynamicPeriodEntity> {

    List<ProductDynamicPeriodListDto> queryList(@Param("param") ProductQueryParam param, @Param("start") Integer start, @Param("limit") Integer limit);

    Integer queryTotalCount(@Param("param") ProductQueryParam param);

    List<SceneStruct.ProductDynamicPeriod> queryDynamicPeriodByProductNos(@Param("productNos")Set<String> productNos);

}
