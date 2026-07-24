package com.vgbhfive.v_rule.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 名单列表类型
 * @author: vgbhfive
 * @date: 2026/7/15 22:45
 */
@Getter
@AllArgsConstructor
public enum ListTypeEnum {

    BLACK_LIST("blackList", "黑名单"),
    WHITE_LIST("whiteList", "白名单"),
    NORMAL_LIST("normalList", "普通名单"),;

    private String type;

    private String desc;

    public static List<Map<String, Object>> allInstance() {
        List<Map<String, Object>> values = new ArrayList<>();
        for (ListTypeEnum type : ListTypeEnum.values()) {
            Map<String, Object> tmp = new HashMap<>();
            tmp.put("type", type.getType());
            tmp.put("desc", type.getDesc());
            values.add(tmp);
        }
        return values;
    }

}
