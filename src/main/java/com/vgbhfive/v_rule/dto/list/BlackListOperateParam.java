package com.vgbhfive.v_rule.dto.list;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @Author vgbhfive
 * @Date 2026/5/28 12:11
 */
@Data
public class BlackListOperateParam {

    /**
     * 操作类型
     * add 新增
     * valid 生效
     * invalid 失效
     */
    @NotBlank
    private String operateType;

    @NotBlank
    private String lineNo;

    /**
     * 拉黑类型
     */
    private String valueType;

    /**
     * 拉黑值
     */
    private String value;

}
