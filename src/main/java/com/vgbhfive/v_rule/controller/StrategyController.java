package com.vgbhfive.v_rule.controller;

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
@RestController
@RequestMapping("/strategy")
public class StrategyController {

    @Resource
    private StrategyService strategyService;

    @PostMapping("/list")
    @Log
    @Permission(sign = "strategy_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody StrategyQueryParam param) {
        return strategyService.queryList(param);
    }

    @PostMapping("/create")
    @Log
    @Permission(sign = "strategy_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.STRATEGY)
    @OperationLog(type = "strategy_manage_create")
    public ResponseContent create(@RequestBody StrategyEntity strategyEntity) {
        return strategyService.create(strategyEntity, false);
    }

    @GetMapping("/detail/{id}")
    @Log
    @Permission(sign = "strategy_manage_detail", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent detail(@PathVariable("id") Integer id) {
        return strategyService.detail(id);
    }

    @PostMapping("/update")
    @Log
    @Permission(sign = "strategy_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.STRATEGY, isUpdate = true)
    @OperationLog(type = "strategy_manage_update")
    public ResponseContent update(@RequestBody StrategyEntity strategyEntity) {
        return strategyService.update(strategyEntity);
    }

    @PostMapping("/valid")
    @Log
    @Permission(sign = "strategy_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "strategy_manage_valid")
    public ResponseContent updateValid(@RequestBody StrategyEntity strategyEntity) {
        return strategyService.updateValid(strategyEntity.getId(), strategyEntity.getIsValid());
    }

    @PostMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList(@RequestBody StrategyQueryParam param) {
        return strategyService.dropdownList(param);
    }

}
