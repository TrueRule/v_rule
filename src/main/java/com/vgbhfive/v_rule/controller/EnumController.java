package com.vgbhfive.v_rule.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.*;
import com.vgbhfive.v_rule.dto.ResponseContent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/11/27 18:55
 */
@Tag(name = "枚举字典", description = "系统各类枚举字典查询")
@RestController
@RequestMapping("/enum")
public class EnumController {

    @Operation(summary = "字段类型枚举")
    @GetMapping("/fieldType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> fieldType() {
        return ResponseContent.success(FieldType.allInstance());
    }

    @Operation(summary = "字段函数类型枚举")
    @GetMapping("/fieldFuncType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> fieldFuncType(@RequestParam("type") String type) {
        return ResponseContent.success(FieldFuncType.allInstance(FieldType.getInstance(type)));
    }

    @Operation(summary = "值类型枚举")
    @GetMapping("/valueType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> valueType() {
        return ResponseContent.success(ValueType.allInstance());
    }

    @Operation(summary = "分类类型枚举")
    @GetMapping("/categoryType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> categoryType() {
        return ResponseContent.success(CategoryType.allInstance());
    }

    @Operation(summary = "分类评分卡计分方式枚举")
    @GetMapping("/categoryScoringType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> categoryScoringType() {
        return ResponseContent.success(CategoryScoreCardScoringType.allInstance());
    }

    @Operation(summary = "条件类型枚举")
    @GetMapping("/conditionType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> conditionType() {
        return ResponseContent.success(ConditionType.allInstance());
    }

    @Operation(summary = "规则集条件类型枚举")
    @GetMapping("/conditionType/ruleSet")
    @Permission
    public ResponseContent<List<Map<String, Object>>> conditionTypeRuleSet() {
        return ResponseContent.success(ConditionType.allRuleSetInstance());
    }

    @Operation(summary = "数据分类条件类型枚举")
    @GetMapping("/conditionType/dataCategory")
    @Permission
    public ResponseContent<List<Map<String, Object>>> conditionTypeDataCategory() {
        return ResponseContent.success(ConditionType.allDataCategoryInstance());
    }

    @Operation(summary = "组合类型枚举")
    @GetMapping("/combineType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> combineType() {
        return ResponseContent.success(CombineType.allInstance());
    }

    @Operation(summary = "规则类型枚举")
    @GetMapping("/ruleType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> ruleType() {
        return ResponseContent.success(RuleType.allInstance());
    }

    @Operation(summary = "规则降级策略类型枚举")
    @GetMapping("/ruleDemotionStrategyType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> ruleDemotionStrategyType() {
        return ResponseContent.success(RuleDemotionStrategyType.allInstance());
    }

    @Operation(summary = "产品类型枚举")
    @GetMapping("/productType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> productType() {
        return ResponseContent.success(ProductType.allInstance());
    }

    @Operation(summary = "账期类型枚举")
    @GetMapping("/periodType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> periodType() {
        return ResponseContent.success(PeriodType.allInstance());
    }

    @Operation(summary = "利率单位类型枚举")
    @GetMapping("/interestUnitType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> interestUnitType() {
        return ResponseContent.success(InterestUnitType.allInstance());
    }

    @Operation(summary = "策略模型枚举")
    @GetMapping("/strategyModel")
    @Permission
    public ResponseContent<List<Map<String, Object>>> strategyModel() {
        return ResponseContent.success(StrategyModel.allInstance());
    }

    @Operation(summary = "结果类型枚举")
    @GetMapping("/resultType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> resultType() {
        return ResponseContent.success(ResultType.allInstance());
    }

    @Operation(summary = "场景类型枚举")
    @GetMapping("/sceneType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> sceneType() {
        return ResponseContent.success(SceneType.allInstance());
    }

    @Operation(summary = "模型评分类型枚举")
    @GetMapping("/modelScoreType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> modelScoreType() {
        return ResponseContent.success(ModelScoreType.allInstance());
    }

    @Operation(summary = "三方状态类型枚举")
    @GetMapping("/thirdStatusType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> modelStatusType() {
        return ResponseContent.success(ThirdStatusType.allInstance());
    }

    @Operation(summary = "名单管理类型枚举")
    @GetMapping("/listManageType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> listManageType() {
        return ResponseContent.success(ListTypeEnum.allInstance());
    }

    @Operation(summary = "特征类型枚举")
    @GetMapping("/featureType")
    @Permission
    public ResponseContent<List<Map<String, Object>>> featureType() {
        return ResponseContent.success(FeatureTypeEnum.allInstance());
    }

    @Operation(summary = "AI 密钥有效期枚举")
    @GetMapping("/aiKeyValidPeriod")
    @Permission
    public ResponseContent<List<Map<String, Object>>> aiKeyValidPeriod() {
        return ResponseContent.success(AiKeyValidPeriod.allInstance());
    }

}
