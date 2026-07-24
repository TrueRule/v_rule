package com.vgbhfive.v_rule.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author: vgbhfive
 * @date: 2026/7/11 22:24
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public enum FeatureStatusType {

    INITIAL("init", "初始化");

    private String type;

    private String desc;

    public static List<Map<String, Object>> allInstance() {
        List<Map<String, Object>> values = new ArrayList<>();
        for (FeatureStatusType type : FeatureStatusType.values()) {
            Map<String, Object> tmp = new HashMap<>();
            tmp.put("type", type.getType());
            tmp.put("desc", type.getDesc());
            values.add(tmp);
        }
        return values;
    }

}
