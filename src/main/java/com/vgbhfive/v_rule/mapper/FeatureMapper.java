package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.dto.feature.FeatureListDto;
import com.vgbhfive.v_rule.dto.feature.FeatureQueryParam;
import com.vgbhfive.v_rule.entity.FeatureEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2026/8/3 21:38
 */
@Mapper
public interface FeatureMapper extends BaseMapper<FeatureEntity> {

    List<FeatureListDto> queryList(@Param("param") FeatureQueryParam param, @Param("start") Integer start, @Param("limit") Integer limit);

    Integer queryTotalCount(@Param("param") FeatureQueryParam param);

}
