package com.vgbhfive.v_rule.dto.resultAction;

import lombok.Data;

import java.util.Date;

/**
 * @author: vgbhfive
 * @date: 2026/6/29 23:58
 */
@Data
public class ReviewActionListDto {

    private Integer id;

    private String lineNo;

    private String result;

    private String action;

    private String comment;

    private Integer priority;

    private Integer version;

    private Integer isValid;

    private Date createAt;

}
