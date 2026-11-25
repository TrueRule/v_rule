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
import com.vgbhfive.v_rule.dto.ruleSet.RuleSetQueryParam;
import com.vgbhfive.v_rule.entity.RuleSetEntity;
import com.vgbhfive.v_rule.service.RuleSetService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @Author vgbhfive
 * @Date 2025/11/27 16:42
 */
@Tag(name = "规则集管理", description = "规则集的列表、增改、生效失效与下拉")
@RestController
@RequestMapping("/rule_set")
public class RuleSetController {

    @Resource
    private RuleSetService ruleSetService;

    @Operation(summary = "规则集列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "rule_set_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody RuleSetQueryParam param) {
        return ruleSetService.queryList(param);
    }

    @Operation(summary = "新增规则集")
    @PostMapping("/create")
    @Log
    @Permission(sign = "rule_set_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.RULE_SET)
    @OperationLog(type = "rule_set_manage_create")
    public ResponseContent create(@RequestBody RuleSetEntity ruleSetEntity) {
        return ruleSetService.create(ruleSetEntity, false);
    }

    @Operation(summary = "更新规则集")
    @PostMapping("/update")
    @Log
    @Permission(sign = "rule_set_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.RULE_SET, isUpdate = true)
    @OperationLog(type = "rule_set_manage_update")
    public ResponseContent update(@RequestBody RuleSetEntity ruleSetEntity) {
        return ruleSetService.update(ruleSetEntity);
    }

    @Operation(summary = "生效/失效规则集")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "rule_set_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "rule_set_manage_valid")
    public ResponseContent valid(@RequestBody RuleSetEntity ruleSetEntity) {
        return ruleSetService.updateValid(ruleSetEntity.getId(), ruleSetEntity.getIsValid());
    }

    @Operation(summary = "规则集下拉列表")
    @PostMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList(@RequestBody RuleSetQueryParam param) {
        return ruleSetService.dropdownList(param);
    }

}
