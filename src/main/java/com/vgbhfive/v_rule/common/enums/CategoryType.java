package com.vgbhfive.v_rule.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据源分类类型
 * @Author vgbhfive
 * @Date 2026/1/28 17:36
 */
@Getter
@AllArgsConstructor
public enum CategoryType {

    LOCAL(1, "请求", "local", 0),
    PYTHON(2, "Python", "python", 1),
    HTTP(3, "HTTP", "http", 2),
    SCORECARD(4, "评分卡", "scoreCard", 3),
    LOCAL_TABLE(5, "本地表", "localTable", 4),
    MODEL(6, "模型", "model", 5),
    ;

    private Integer id;

    private String name;

    private String key;

    private Integer type;

    public static List<Map<String, Object>> allInstance() {
        List<Map<String, Object>> values = new ArrayList<>();
        for (CategoryType value : CategoryType.values()) {
            Map<String, Object> tmp = new HashMap<>();
            tmp.put("id", value.getId());
            tmp.put("name", value.getName());
            tmp.put("type", value.getType());
            values.add(tmp);
        }
        return values;
    }

}
