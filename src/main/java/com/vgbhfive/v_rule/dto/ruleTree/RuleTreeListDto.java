package com.vgbhfive.v_rule.dto.ruleTree;

import lombok.Data;

import java.util.Date;

/**
 * @Author vgbhfive
 * @Date 2026/4/9 16:38
 */
@Data
public class RuleTreeListDto {

    private Integer id;

    private String lineNo;

    private String ruleTreeName;

    private String ruleTreeNo;

    private String cond;

    private String threshold;

    private String result;

    private String resultAction;

    private Integer version;

    private Integer isValid;

    private Date deployAt;

    private Date createAt;

}
