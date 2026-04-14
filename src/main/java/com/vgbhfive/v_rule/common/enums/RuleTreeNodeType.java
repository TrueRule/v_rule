package com.vgbhfive.v_rule.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2026/4/9 16:56
 */
@Getter
@AllArgsConstructor
public enum RuleTreeNodeType {

    CALC("运算", 0),
    RULE("规则", 1),;

    private String name;

    private Integer type;

    public static List<Map<String, Object>> allInstance() {
        List<Map<String, Object>> values = new ArrayList<>();
        for (RuleTreeNodeType value : RuleTreeNodeType.values()) {
            Map<String, Object> tmp = new HashMap<>();
            tmp.put("name", value.getName());
            tmp.put("type", value.getType());
            values.add(tmp);
        }
        return values;
    }

}
