package com.vgbhfive.v_rule.service.valid;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.vgbhfive.v_rule.common.aop.Valid;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.enums.RuleType;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.entity.RuleSetEntity;
import com.vgbhfive.v_rule.mapper.RuleSetMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2026/2/6 12:15
 */
@Service
@Valid(type = ElementTypes.RULE_SET)
public class RuleSetValid implements ValidService<RuleSetEntity> {

    @Autowired
    private RuleSetMapper ruleSetMapper;

    @Override
    public void checkParams(RuleSetEntity ruleSetEntity, boolean isUpdate) {
        List<RuleSetEntity> objectList = ruleSetMapper.selectList(new QueryWrapper<RuleSetEntity>()
                .eq("rule_set_name", ruleSetEntity.getRuleSetName()).eq("line_no", ruleSetEntity.getLineNo()).eq("is_delete", 0));
        if (isUpdate) {
            for (RuleSetEntity entity : objectList) {
                if (!ruleSetEntity.getId().equals(entity.getId())) {
                    throw new ParamException("同一业务线下不允许名称相同:" + ruleSetEntity.getRuleSetName());
                }
            }
        } else {
            // 新增
            if (Objects.nonNull(objectList) && !objectList.isEmpty()) {
                throw new ParamException("同一业务线下不允许名称相同:" + ruleSetEntity.getRuleSetName());
            }
        }

        // 循环依赖
        if (isUpdate && (ruleSetEntity.getRuleSetNo().equals(ruleSetEntity.getFirstNo()) ||
                ruleSetEntity.getRuleSetNo().equals(ruleSetEntity.getSecondNo()))) {
            throw new ParamException("不允许循环依赖:" + (ruleSetEntity.getRuleSetNo().equals(ruleSetEntity.getFirstNo()) ? ruleSetEntity.getFirstNo() : ruleSetEntity.getSecondNo()));
        }
        if (checkCircleDependency(ruleSetEntity, isUpdate)) {
            throw new ParamException("当前规则集中存在循环依赖，请仔细检查！");
        }
    }

    private boolean checkCircleDependency(RuleSetEntity entity, boolean isUpdate) {
        if (Objects.isNull(entity)) {
            return false;
        }

        // 记录当前递归路径上访问过的 RuleSet 编号
        Set<String> visited = new HashSet<>();
        if (isUpdate) {
            visited.add(entity.getRuleSetNo());
        }
        // 从当前节点包含的子 RuleSet 开始往下追溯
        for (RuleSetEntity child : getChildRuleSet(entity)) {
            if (checkDfs(child, visited)) {
                return true;
            }
        }

        return false;
    }

    private boolean checkDfs(RuleSetEntity child, Set<String> visited) {
        // 当前节点已经出现过，即循环依赖
        if (visited.contains(child.getRuleSetNo())) {
            return true;
        }

        visited.add(child.getRuleSetNo());
        // 从当前节点包含的子 RuleSet 开始往下追溯
        for (RuleSetEntity entity : getChildRuleSet(child)) {
            if (checkDfs(entity, visited)) {
                return true;
            }
        }
        visited.remove(child.getRuleSetNo());
        return false;
    }

    private List<RuleSetEntity> getChildRuleSet(RuleSetEntity ruleSetEntity) {
        List<String> ruleSetNoList = new ArrayList<>();
        if (ruleSetEntity.getFirstType().equals(RuleType.RULE_SET.getKey())) {
            ruleSetNoList.add(ruleSetEntity.getFirstNo());
        }
        if (ruleSetEntity.getSecondType().equals(RuleType.RULE_SET.getKey())) {
            ruleSetNoList.add(ruleSetEntity.getSecondNo());
        }
        return ruleSetNoList.isEmpty() ? Collections.emptyList() : ruleSetMapper.selectListByRuleSetNoList(ruleSetNoList);
    }

}
