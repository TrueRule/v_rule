package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.entity.FeatureDetailEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author: vgbhfive
 * @date: 2026/8/9 0:34
 */
@Mapper
public interface FeatureDetailMapper extends BaseMapper<FeatureDetailEntity> {

    Integer batchInsert(@Param("list") List<FeatureDetailEntity> detailEntityList);

    List<FeatureDetailEntity> selectByFeatureKey(@Param("featureKey") String featureKey);

}
