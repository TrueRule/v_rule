package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.dto.DropdownList;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.dto.ruleTree.RuleTreeListDto;
import com.vgbhfive.v_rule.dto.ruleTree.RuleTreeQueryParam;
import com.vgbhfive.v_rule.entity.RuleTreeEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Set;

/**
 * @Author vgbhfive
 * @Date 2026/4/9 16:39
 */
@Mapper
public interface RuleTreeMapper extends BaseMapper<RuleTreeEntity> {

    List<RuleTreeListDto> queryList(@Param("param") RuleTreeQueryParam param, @Param("start") Integer start, @Param("limit") Integer limit);

    Integer queryTotalCount(@Param("param") RuleTreeQueryParam param);

    RuleTreeEntity queryDetailById(@Param("id") Integer id);

    List<DropdownList> selectDropdownList(@Param("lineNo") String lineNo, @Param("list") List<String> lineNoList);

    List<SceneStruct.RuleTree> queryRuleTreeByRuleTreeNos(@Param("ruleTreeNos") Set<String> ruleTreeNos);

    Integer updateDeployTimeBatch(@Param("ruleTreeList") List<SceneStruct.RuleTree> ruleTreeList, @Param("deployTime") Date deployTime, @Param("auditEntity") RuleTreeEntity auditEntity);

    RuleTreeEntity selectByRuleTreeNo(@Param("ruleTreeNo") String ruleTreeNo);

}
