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
import com.vgbhfive.v_rule.dto.strategy.StrategyQueryParam;
import com.vgbhfive.v_rule.entity.StrategyEntity;
import com.vgbhfive.v_rule.service.StrategyService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @Author vgbhfive
 * @Date 2025/11/28 12:24
 */
@Tag(name = "策略管理", description = "策略的列表、增改、详情、生效失效与下拉")
@RestController
@RequestMapping("/strategy")
public class StrategyController {

    @Resource
    private StrategyService strategyService;

    @Operation(summary = "策略列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "strategy_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody StrategyQueryParam param) {
        return strategyService.queryList(param);
    }

    @Operation(summary = "新增策略")
    @PostMapping("/create")
    @Log
    @Permission(sign = "strategy_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.STRATEGY)
    @OperationLog(type = "strategy_manage_create")
    public ResponseContent create(@RequestBody StrategyEntity strategyEntity) {
        return strategyService.create(strategyEntity, false);
    }

    @Operation(summary = "策略详情")
    @GetMapping("/detail/{id}")
    @Log
    @Permission(sign = "strategy_manage_detail", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent detail(@PathVariable("id") Integer id) {
        return strategyService.detail(id);
    }

    @Operation(summary = "更新策略")
    @PostMapping("/update")
    @Log
    @Permission(sign = "strategy_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.STRATEGY, isUpdate = true)
    @OperationLog(type = "strategy_manage_update")
    public ResponseContent update(@RequestBody StrategyEntity strategyEntity) {
        return strategyService.update(strategyEntity);
    }

    @Operation(summary = "生效/失效策略")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "strategy_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "strategy_manage_valid")
    public ResponseContent updateValid(@RequestBody StrategyEntity strategyEntity) {
        return strategyService.updateValid(strategyEntity.getId(), strategyEntity.getIsValid());
    }

    @Operation(summary = "策略下拉列表")
    @PostMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList(@RequestBody StrategyQueryParam param) {
        return strategyService.dropdownList(param);
    }

}
