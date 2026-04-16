package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.dto.deploy.VersionDiffDetail;
import com.vgbhfive.v_rule.dto.ruleTree.RuleTreeQueryParam;
import com.vgbhfive.v_rule.entity.RuleTreeEntity;

import java.util.Date;
import java.util.List;
import java.util.Set;

/**
 * @Author vgbhfive
 * @Date 2026/4/9 16:25
 */
public interface RuleTreeService {

    ResponseContent queryList(RuleTreeQueryParam param);

    ResponseContent create(RuleTreeEntity ruleTreeEntity, boolean isUpdate);

    ResponseContent update(RuleTreeEntity ruleTreeEntity);

    ResponseContent updateValid(Integer id, Integer status);

    ResponseContent detail(Integer id);

    ResponseContent dropdownList(RuleTreeQueryParam param);

    List<SceneStruct.RuleTree> queryRuleTreeByRuleTreeNos(Set<String> ruleTreeNos);

    List<VersionDiffDetail> queryDeployDiff(List<SceneStruct.RuleTree> ruleTreeList, List<SceneStruct.RuleTree> lastRuleTreeList) throws Exception;

    ResponseContent updateRuleTreeDeployTime(List<SceneStruct.RuleTree> ruleTreeList, Date deployTime);

}
