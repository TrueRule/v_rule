package com.vgbhfive.v_rule.dto.deploy;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2025/11/29 23:09
 */
@Data
@AllArgsConstructor
@EqualsAndHashCode
public class SceneParams {

    private List<SceneStruct.Line> lineList = new ArrayList<>();

    private List<SceneStruct.Scene> sceneList = new ArrayList<>();

    private List<SceneStruct.Divide> divideList = new ArrayList<>();

    private List<SceneStruct.Strategy> strategyList = new ArrayList<>();

    private List<SceneStruct.ProductInterest> interestList = new ArrayList<>();

    private List<SceneStruct.ProductPeriod> periodList = new ArrayList<>();

    private List<SceneStruct.ProductDynamicPeriod> dynamicPeriodList = new ArrayList<>();

    private List<SceneStruct.ProductLimit> limitList = new ArrayList<>();

    private List<SceneStruct.ProductDynamicLimit> dynamicLimitList = new ArrayList<>();

    private List<SceneStruct.ProductCustom> customList = new ArrayList<>();

    private List<SceneStruct.RuleTree> ruleTreeList = new ArrayList<>();

    private List<SceneStruct.RuleSet> ruleSetList = new ArrayList<>();

    private List<SceneStruct.Rule> ruleList = new ArrayList<>();

    private List<SceneStruct.DataSource> dataSourceList = new ArrayList<>();

    private List<SceneStruct.DataCategory> dataCategoryList = new ArrayList<>();

}
