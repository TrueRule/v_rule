package com.vgbhfive.v_rule.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author: vgbhfive
 * @date: 2026/7/9 23:44
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public enum ModelScoreType {

    AB("AB", "AB分值"),
    PROB("Prob", "概率");

    private String type;

    private String desc;

    public static List<Map<String, Object>> allInstance() {
        List<Map<String, Object>> values = new ArrayList<>();
        for (ModelScoreType type : ModelScoreType.values()) {
            Map<String, Object> tmp = new HashMap<>();
            tmp.put("type", type.getType());
            tmp.put("desc", type.getDesc());
            values.add(tmp);
        }
        return values;
    }

}
