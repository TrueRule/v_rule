package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.entity.RuleTreeDetailEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2026/4/9 16:39
 */
@Mapper
public interface RuleTreeDetailMapper extends BaseMapper<RuleTreeDetailEntity> {

    Integer batchInsert(@Param("list") List<RuleTreeDetailEntity> detailEntityList);

    List<SceneStruct.RuleTreeDetail> queryDetailByRuleTreeNo(@Param("no") String ruleTreeNo);

}
