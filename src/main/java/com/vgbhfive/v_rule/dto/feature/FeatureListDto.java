package com.vgbhfive.v_rule.dto.feature;

import lombok.Data;

import java.util.Date;

/**
 * @author: vgbhfive
 * @date: 2026/8/3 21:19
 */
@Data
public class FeatureListDto {

    private Integer id;

    private String lineNo;

    private String featureKey;

    private String featureName;

    private String featureType;

    private String sqlContext;

    private String pythonContext;

    private Integer timeout;

    private String remark;

    private String status;

    private Integer version;

    private Integer isValid;

    private Date createAt;

}
