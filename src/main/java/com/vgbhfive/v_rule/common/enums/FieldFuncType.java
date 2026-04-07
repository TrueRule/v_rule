package com.vgbhfive.v_rule.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2026/4/7 12:15
 */
@Getter
@AllArgsConstructor
public enum FieldFuncType {

    NUM_ADD(FieldType.NUMBER, "加法", "add"),
    NUM_SUB(FieldType.NUMBER, "减法", "sub"),
    NUM_MUL(FieldType.NUMBER, "乘法", "mul"),
    NUM_DIV(FieldType.NUMBER, "除法", "div"),
    NUM_MOD(FieldType.NUMBER, "取模", "mod"),
    NUM_EXP(FieldType.NUMBER, "指数", "exp"),
    STR_LENGTH(FieldType.STRING, "长度", "length"),
    STR_SUBSTRING(FieldType.STRING, "截取", "subString"),
    STR_START(FieldType.STRING, "起始", "start"),
    STR_EMPTY(FieldType.STRING, "为空", "empty"),
    STR_LOWER(FieldType.STRING, "小写", "lower"),
    STR_UPPER(FieldType.STRING, "大写", "upper"),
    LIST_SUBLIST(FieldType.LIST, "截取", "subList"),
    LIST_LENGTH(FieldType.LIST, "长度", "length"),
    LIST_CONTAIN(FieldType.LIST, "包含", "contain"),
    LIST_INDEX(FieldType.LIST, "下标", "index"),
    DATE_YEAR(FieldType.DATE, "年", "year"),
    DATE_MONTH(FieldType.DATE, "月", "month"),
    DATE_DAY(FieldType.DATE, "日", "day"),
    DATE_HOUR(FieldType.DATE, "时", "hour"),
    DATE_MINUTE(FieldType.DATE, "分", "minute"),
    DATE_SECOND(FieldType.DATE, "秒", "second"),
    DATE_TRANSFER(FieldType.DATE, "转换", "transfer"),
    JSON_PUT(FieldType.JSON, "添加", "put"),
    JSON_GET(FieldType.JSON, "获取", "get"),;

    private FieldType fieldType;

    private String name;

    private String func;

    public static List<Map<String, Object>> allInstance(FieldType fieldType) {
        List<Map<String, Object>> values = new ArrayList<>();
        for (FieldFuncType funcType : FieldFuncType.values()) {
            Map<String, Object> tmp = new HashMap<>();
            if (fieldType != funcType.getFieldType()) {
                continue;
            }
            tmp.put("name", funcType.getName());
            tmp.put("function", funcType.getFunc());
            values.add(tmp);
        }
        return values;
    }

}
