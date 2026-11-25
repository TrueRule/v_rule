package com.vgbhfive.v_rule.dto.feature;

import com.vgbhfive.v_rule.dto.PageRequest;
import lombok.Data;

import java.util.List;

/**
 * @author: vgbhfive
 * @date: 2026/8/3 21:17
 */
@Data
public class FeatureQueryParam extends PageRequest {

    private String lineNo;

    private String featureKey;

    private String featureType;

    private String status;

    private Integer isValid;

    private List<String> lineNoList;

}
