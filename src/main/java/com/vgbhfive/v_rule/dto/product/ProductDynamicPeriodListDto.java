package com.vgbhfive.v_rule.dto.product;

import lombok.Data;

import java.util.Date;

/**
 * @Author vgbhfive
 * @Date 2026/3/31 20:15
 */
@Data
public class ProductDynamicPeriodListDto {

    private Integer id;

    private String lineNo;

    private String productName;

    private String productNo;

    private String startPeriodType;

    private String startPeriod;

    private String endPeriodType;

    private String endPeriod;

    private String periodStepType;

    private String periodStep;

    private String periodType;

    private String remark;

    private Integer version;

    private Integer isValid;

    private Date createAt;

}
