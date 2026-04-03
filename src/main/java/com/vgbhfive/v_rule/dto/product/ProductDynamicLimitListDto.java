package com.vgbhfive.v_rule.dto.product;

import lombok.Data;

import java.util.Date;

/**
 * @Author vgbhfive
 * @Date 2026/3/31 20:13
 */
@Data
public class ProductDynamicLimitListDto {

    private Integer id;

    private String lineNo;

    private String productName;

    private String productNo;

    private String startLimitType;

    private String startLimit;

    private String endLimitType;

    private String endLimit;

    private String limitStepType;

    private String limitStep;

    private String remark;

    private Integer version;

    private Integer isValid;

    private Date createAt;

}
