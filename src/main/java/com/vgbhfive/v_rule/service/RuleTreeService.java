package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.ruleTree.RuleTreeQueryParam;
import com.vgbhfive.v_rule.entity.RuleTreeEntity;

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

}
