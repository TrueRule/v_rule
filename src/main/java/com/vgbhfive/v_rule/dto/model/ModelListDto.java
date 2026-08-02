package com.vgbhfive.v_rule.dto.model;

import lombok.Data;

import java.util.Date;

/**
 * @author: vgbhfive
 * @date: 2026/7/9 23:52
 */
@Data
public class ModelListDto {

    private Integer id;

    private String lineNo;

    private String modelVersion;

    private String modelName;

    private String scoreType;

    private Double scoreA;

    private Double scoreB;

    private String status;

    private Date deployAt;

    private String remark;

    private Date createAt;

}
