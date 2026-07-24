package com.vgbhfive.v_rule.dto.resultAction;

import com.vgbhfive.v_rule.dto.PageRequest;
import lombok.Data;

import java.util.List;

/**
 * @author: vgbhfive
 * @date: 2026/6/29 22:26
 */
@Data
public class ResultActionQueryParam extends PageRequest {

    private String lineNo;

    private String result;

    private String comment;

    private String action;

    private String isValid;

    private List<String> lineNoList;

}
