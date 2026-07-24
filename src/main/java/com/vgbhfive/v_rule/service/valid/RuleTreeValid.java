package com.vgbhfive.v_rule.service.valid;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.vgbhfive.v_rule.common.aop.Valid;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.enums.RuleType;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.entity.RuleTreeDetailEntity;
import com.vgbhfive.v_rule.entity.RuleTreeEntity;
import com.vgbhfive.v_rule.mapper.RuleTreeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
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

        // 循环依赖
        List<String> detailRuleNoList = ruleTreeEntity.getDetailEntityList().stream().map(RuleTreeDetailEntity::getRuleNo).collect(Collectors.toList());
        if (isUpdate && detailRuleNoList.contains(ruleTreeEntity.getRuleTreeNo())) {
            throw new ParamException("不允许循环依赖:" + (ruleTreeEntity.getRuleTreeNo()));
        }
        if (checkCircleDependency(ruleTreeEntity, isUpdate)) {
            throw new ParamException("当前规则树中存在循环依赖，请仔细检查！");
        }
    }

    private boolean checkCircleDependency(RuleTreeEntity entity, boolean isUpdate) {
        if (Objects.isNull(entity)) {
            return false;
        }

        // visited: 记录已扫描且安全的分支，避免重复查库和计算（性能剪枝）
        Set<String> visited = new HashSet<>();
        if (isUpdate) {
            visited.add(entity.getRuleTreeNo());
        }
        for (RuleTreeDetailEntity detailEntity : entity.getDetailEntityList()) {
            if (detailEntity.getRuleType().equals(RuleType.RULE_TREE.getKey()) &&
                    checkDfs(detailEntity, visited)) {
                // 仅检查ruleTree 是否循环依赖
                return true;
            }
        }
        return false;
    }

    private boolean checkDfs(RuleTreeDetailEntity detail, Set<String> visited) {
        // 当前节点已经出现过，即循环依赖
        if (visited.contains(detail.getRuleNo())) {
            return true;
        }

        visited.add(detail.getRuleNo());
        // 从当前节点包含的子 RuleSet 开始往下追溯
        RuleTreeEntity child = ruleTreeMapper.selectByRuleTreeNo(detail.getRuleNo());
        for (RuleTreeDetailEntity detailEntity : child.getDetailEntityList()) {
            if (detailEntity.getRuleType().equals(RuleType.RULE_TREE.getKey()) &&
                    checkDfs(detailEntity, visited)) {
                return true;
            }
        }
        visited.remove(detail.getRuleNo());
        return false;
    }

}
