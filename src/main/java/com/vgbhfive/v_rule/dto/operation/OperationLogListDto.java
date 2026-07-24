package com.vgbhfive.v_rule.dto.operation;

import lombok.Data;

import java.util.Date;

/**
 * @author: vgbhfive
 * @date: 2026/7/21 21:20
 */
@Data
public class OperationLogListDto {

    private Integer id;

    private String type;

    private Integer cost;

    private String request;

    private Integer operatorId;

    private String operatorName;

    private Date createAt;

}
