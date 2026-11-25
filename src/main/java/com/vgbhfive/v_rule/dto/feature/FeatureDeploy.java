package com.vgbhfive.v_rule.dto.feature;

import lombok.Data;

/**
 * @author: vgbhfive
 * @date: 2026/8/10 22:26
 */
@Data
public class FeatureDeploy {

    private String featureVersion;

    private String lineNo;

    private String featureKey;

    private String sqlContext;

}
