package com.vgbhfive.v_rule.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author vgbhfive
 * @Date 2026/5/29 11:37
 */
@Getter
@AllArgsConstructor
public enum ListOperateTypeEnum {

    ADD("add", "新增"),
    VALID("valid", "生效"),
    INVALID("invalid", "失效");

    private String type;

    private String desc;

    public static ListOperateTypeEnum getByType(String type) {
        for (ListOperateTypeEnum value : ListOperateTypeEnum.values()) {
            if (value.getType().equals(type)) {
                return value;
            }
        }
        return null;
    }

}
