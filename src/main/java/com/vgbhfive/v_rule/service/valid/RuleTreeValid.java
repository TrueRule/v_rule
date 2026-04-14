package com.vgbhfive.v_rule.service.valid;

import com.vgbhfive.v_rule.common.aop.Valid;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.entity.RuleTreeEntity;
import org.springframework.stereotype.Service;

/**
 * @Author vgbhfive
 * @Date 2026/4/9 16:26
 */
@Service
@Valid(type = ElementTypes.RULE_TREE)
public class RuleTreeValid implements ValidService<RuleTreeEntity> {

    @Override
    public void checkParams(RuleTreeEntity entity, boolean isUpdate) {

    }

}
