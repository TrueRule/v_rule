package com.vgbhfive.v_rule.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.vgbhfive.v_rule.common.aop.CheckParams;
import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.OperationLog;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.ruleTree.RuleTreeQueryParam;
import com.vgbhfive.v_rule.entity.RuleTreeEntity;
import com.vgbhfive.v_rule.service.RuleTreeService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @Author vgbhfive
 * @Date 2026/4/9 16:25
 */
@Tag(name = "规则树管理", description = "规则树的列表、增改、详情、生效失效与下拉")
@RestController
@RequestMapping("/rule_tree")
public class RuleTreeController {

    @Resource
    private RuleTreeService ruleTreeService;

    @Operation(summary = "规则树列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "rule_tree_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody RuleTreeQueryParam param) {
        return ruleTreeService.queryList(param);
    }

    @Operation(summary = "新增规则树")
    @PostMapping("/create")
    @Log
    @Permission(sign = "rule_tree_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.RULE_TREE)
    @OperationLog(type = "rule_tree_manage_create")
    public ResponseContent create(@RequestBody RuleTreeEntity ruleTreeEntity) {
        return ruleTreeService.create(ruleTreeEntity, false);
    }

    @Operation(summary = "更新规则树")
    @PostMapping("/update")
    @Log
    @Permission(sign = "rule_tree_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.RULE_TREE, isUpdate = true)
    @OperationLog(type = "rule_tree_manage_update")
    public ResponseContent update(@RequestBody RuleTreeEntity ruleTreeEntity) {
        return ruleTreeService.update(ruleTreeEntity);
    }

    @Operation(summary = "生效/失效规则树")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "rule_tree_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "rule_tree_manage_valid")
    public ResponseContent valid(@RequestBody RuleTreeEntity ruleTreeEntity) {
        return ruleTreeService.updateValid(ruleTreeEntity.getId(), ruleTreeEntity.getIsValid());
    }

    @Operation(summary = "规则树详情")
    @PostMapping("/detail/{id}")
    @Log
    @Permission(sign = "rule_tree_manage_detail", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent detail(@PathVariable("id") Integer id) {
        return ruleTreeService.detail(id);
    }

    @Operation(summary = "规则树下拉列表")
    @PostMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList(@RequestBody RuleTreeQueryParam param) {
        return ruleTreeService.dropdownList(param);
    }

}
