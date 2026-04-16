package com.vgbhfive.v_rule.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 评分卡数据源分类计分方式
 * @Author vgbhfive
 * @Date 2026/4/16 18:58
 */
@Getter
@AllArgsConstructor
public enum CategoryScoreCardScoringType {

    SUM("累加", "sum"),
    AVG("平均", "avg"),;

    private String name;

    private String type;

    public static List<Map<String, Object>> allInstance() {
        List<Map<String, Object>> values = new ArrayList<>();
        for (CategoryScoreCardScoringType value : CategoryScoreCardScoringType.values()) {
            Map<String, Object> tmp = new HashMap<>();
            tmp.put("name", value.getName());
            tmp.put("type", value.getType());
            values.add(tmp);
        }
        return values;
    }

}
