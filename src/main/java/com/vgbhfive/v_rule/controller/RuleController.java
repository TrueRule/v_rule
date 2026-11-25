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
import com.vgbhfive.v_rule.dto.rule.RuleQueryParam;
import com.vgbhfive.v_rule.entity.RuleEntity;
import com.vgbhfive.v_rule.service.RuleService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @Author vgbhfive
 * @Date 2025/11/27 16:00
 */
@Tag(name = "规则管理", description = "规则的列表、增改、生效失效与下拉")
@RestController
@RequestMapping("/rule")
public class RuleController {

    @Resource
    private RuleService ruleService;

    @Operation(summary = "规则列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "rule_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody RuleQueryParam param) {
        return ruleService.queryList(param);
    }

    @Operation(summary = "新增规则")
    @PostMapping("/create")
    @Log
    @Permission(sign = "rule_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.RULE)
    @OperationLog(type = "rule_manage_create")
    public ResponseContent create(@RequestBody RuleEntity ruleEntity) {
        return ruleService.create(ruleEntity, false);
    }

    @Operation(summary = "更新规则")
    @PostMapping("/update")
    @Log
    @Permission(sign = "rule_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.RULE, isUpdate = true)
    @OperationLog(type = "rule_manage_update")
    public ResponseContent update(@RequestBody RuleEntity ruleEntity) {
        return ruleService.update(ruleEntity);
    }

    @Operation(summary = "生效/失效规则")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "rule_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "rule_manage_valid")
    public ResponseContent valid(@RequestBody RuleEntity ruleEntity) {
        return ruleService.updateValid(ruleEntity.getId(), ruleEntity.getIsValid());
    }

    @Operation(summary = "规则下拉列表")
    @PostMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList(@RequestBody RuleQueryParam param) {
        return ruleService.dropdownList(param);
    }

}
