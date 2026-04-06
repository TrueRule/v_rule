package com.vgbhfive.v_rule.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2026/4/4 13:12
 */
@Getter
@AllArgsConstructor
public enum RuleDemotionStrategyType {

    NO_PROCESS(1, "不处理"),
    ERROR_ACCEPT(2, "忽略异常通过"),
    ERROR_REJECT(3, "忽略异常拒绝");

    private Integer type;

    private String remark;

    public static List<Map<String, Object>> allInstance() {
        List<Map<String, Object>> values = new ArrayList<>();
        for (RuleDemotionStrategyType value : RuleDemotionStrategyType.values()) {
            Map<String, Object> tmp = new HashMap<>();
            tmp.put("type", value.getType());
            tmp.put("remark", value.getRemark());
            values.add(tmp);
        }
        return values;
    }

}
