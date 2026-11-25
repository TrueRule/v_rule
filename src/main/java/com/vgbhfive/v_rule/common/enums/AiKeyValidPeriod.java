package com.vgbhfive.v_rule.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * AI 密钥有效期
 *
 * @author vgbhfive
 */
@Getter
@AllArgsConstructor
public enum AiKeyValidPeriod {

    DAYS_30("DAYS_30", 30, "30天"),
    DAYS_60("DAYS_60", 60, "60天"),
    DAYS_90("DAYS_90", 90, "90天");

    private final String type;

    private final Integer value;

    private final String desc;

    public static AiKeyValidPeriod getInstance(String type) {
        if (type == null) {
            return null;
        }
        for (AiKeyValidPeriod period : values()) {
            if (period.type.equals(type)) {
                return period;
            }
        }
        return null;
    }

    public static List<Map<String, Object>> allInstance() {
        List<Map<String, Object>> values = new ArrayList<>();
        for (AiKeyValidPeriod period : values()) {
            Map<String, Object> item = new HashMap<>();
            item.put("type", period.getType());
            item.put("value", period.getValue());
            item.put("desc", period.getDesc());
            values.add(item);
        }
        return values;
    }

}
