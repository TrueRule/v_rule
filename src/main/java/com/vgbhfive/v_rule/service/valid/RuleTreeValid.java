package com.vgbhfive.v_rule.service.valid;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.vgbhfive.v_rule.common.aop.Valid;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.entity.RuleTreeDetailEntity;
import com.vgbhfive.v_rule.entity.RuleTreeEntity;
import com.vgbhfive.v_rule.mapper.RuleTreeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @Author vgbhfive
 * @Date 2026/4/9 16:26
 */
@Service
@Valid(type = ElementTypes.RULE_TREE)
public class RuleTreeValid implements ValidService<RuleTreeEntity> {

    @Autowired
    private RuleTreeMapper ruleTreeMapper;

    @Override
    public void checkParams(RuleTreeEntity ruleTreeEntity, boolean isUpdate) {
        List<RuleTreeEntity> objectList = ruleTreeMapper.selectList(new QueryWrapper<RuleTreeEntity>()
                .eq("rule_tree_name", ruleTreeEntity.getRuleTreeName()).eq("line_no", ruleTreeEntity.getLineNo()).eq("is_delete", 0));
        if (isUpdate) {
            for (RuleTreeEntity entity : objectList) {
                if (!ruleTreeEntity.getId().equals(entity.getId())) {
                    throw new ParamException("同一业务线下不允许名称相同:" + ruleTreeEntity.getRuleTreeName());
                }
            }
        } else {
            // 新增
            if (Objects.nonNull(objectList) && !objectList.isEmpty()) {
                throw new ParamException("同一业务线下不允许名称相同:" + ruleTreeEntity.getRuleTreeName());
            }
        }

        // 循环依赖 TODO
        List<String> detailRuleNoList = ruleTreeEntity.getDetailEntityList().stream().map(RuleTreeDetailEntity::getRuleNo).collect(Collectors.toList());
        if (isUpdate && detailRuleNoList.contains(ruleTreeEntity.getRuleTreeNo())) {
            throw new ParamException("不允许循环依赖:" + (ruleTreeEntity.getRuleTreeNo()));
        }
    }

}
