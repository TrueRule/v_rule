package com.vgbhfive.v_rule.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author vgbhfive
 * @Date 2026/2/12 16:59
 */
@Getter
@AllArgsConstructor
public enum ElementTypes {

    LINE("line"),
    SCENE("scene"),
    DIVIDE("divide"),
    STRATEGY("strategy"),
    PRODUCT_INTEREST("productInterest"),
    PRODUCT_LIMIT("productLimit"),
    PRODUCT_DYNAMIC_LIMIT("productDynamicLimit"),
    PRODUCT_PERIOD("productPeriod"),
    PRODUCT_DYNAMIC_PERIOD("productDynamicPeriod"),
    PRODUCT_CUSTOM("productCustom"),
    RULE_SET("ruleSet"),
    RULE_TREE("ruleTree"),
    RULE("rule"),
    RESULT_ACTION("resultAction"),
    DATA_CATEGORY("dataCategory"),
    DATA_SOURCE("dataSource"),
    MODEL("model"),
    FEATURE_SQL("feature_sql"),
    AI_KEY("aiKey"),
    ;

    private String name;

}
