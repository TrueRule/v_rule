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
 * @date: 2026/8/3 20:54
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public enum FeatureTypeEnum {

    SQL("sql", "SQL语句"),
    PYTHON("python", "Python代码");

    private String type;

    private String remark;

    public static List<Map<String, Object>> allInstance() {
        List<Map<String, Object>> values = new ArrayList<>();
        for (FeatureTypeEnum type : FeatureTypeEnum.values()) {
            Map<String, Object> tmp = new HashMap<>();
            tmp.put("type", type.getType());
            tmp.put("desc", type.getRemark());
            values.add(tmp);
        }
        return values;
    }

}
