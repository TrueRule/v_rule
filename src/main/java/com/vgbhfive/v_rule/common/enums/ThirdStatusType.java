package com.vgbhfive.v_rule.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2026/7/10 0:01
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public enum ThirdStatusType {

    INIT("init", "初始化"),
    TRIAL("trial", "试算"),
    SUCCESS("success", "已上线");

    private String type;

    private String desc;

    public static List<Map<String, Object>> allInstance() {
        List<Map<String, Object>> values = new ArrayList<>();
        for (ThirdStatusType type : ThirdStatusType.values()) {
            Map<String, Object> tmp = new HashMap<>();
            tmp.put("type", type.getType());
            tmp.put("desc", type.getDesc());
            values.add(tmp);
        }
        return values;
    }

}
