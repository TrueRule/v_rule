package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.dto.product.ProductDynamicLimitListDto;
import com.vgbhfive.v_rule.dto.product.ProductQueryParam;
import com.vgbhfive.v_rule.entity.ProductDynamicLimitEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

/**
 * @Author vgbhfive
 * @Date 2026/3/31 20:11
 */
@Mapper
public interface ProductDynamicLimitMapper extends BaseMapper<ProductDynamicLimitEntity> {

    List<ProductDynamicLimitListDto> queryList(@Param("param") ProductQueryParam param, @Param("start") Integer start, @Param("limit") Integer limit);

    Integer queryTotalCount(@Param("param") ProductQueryParam param);

    List<SceneStruct.ProductDynamicLimit> queryDynamicLimitByProductNos(@Param("productNos") Set<String> productNos);

}
