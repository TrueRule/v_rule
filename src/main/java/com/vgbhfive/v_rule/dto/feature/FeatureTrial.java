package com.vgbhfive.v_rule.dto.feature;

import lombok.Data;

import java.util.List;

/**
 * @author: vgbhfive
 * @date: 2026/8/10 22:26
 */
@Data
public class FeatureTrial {

    private String sqlContext;

    private List<FeatureRunningDetail> detailList;

}
