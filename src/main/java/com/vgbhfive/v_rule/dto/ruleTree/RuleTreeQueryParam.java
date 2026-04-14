package com.vgbhfive.v_rule.dto.ruleTree;

import com.vgbhfive.v_rule.dto.PageRequest;
import lombok.Data;

import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2026/4/9 16:32
 */
@Data
public class RuleTreeQueryParam extends PageRequest {

    private String lineNo;

    private String ruleTreeName;

    private String ruleTreeNo;

    private Integer isValid;

    private List<String> lineNoList;

}
