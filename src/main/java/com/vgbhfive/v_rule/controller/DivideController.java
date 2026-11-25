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
import com.vgbhfive.v_rule.dto.divide.DivideQueryParam;
import com.vgbhfive.v_rule.entity.DivideEntity;
import com.vgbhfive.v_rule.service.DivideService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @Author vgbhfive
 * @Date 2025/11/28 12:24
 */
@Tag(name = "分流管理", description = "分流规则的列表、增改、详情、生效失效与下拉")
@RestController
@RequestMapping("/divide")
public class DivideController {

    @Resource
    private DivideService divideService;

    @Operation(summary = "分流列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "divide_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody DivideQueryParam param) {
        return divideService.queryList(param);
    }

    @Operation(summary = "新增分流")
    @PostMapping("/create")
    @Log
    @Permission(sign = "divide_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.DIVIDE)
    @OperationLog(type = "divide_manage_create")
    public ResponseContent create(@RequestBody DivideEntity divideEntity) {
        return divideService.create(divideEntity, false);
    }

    @Operation(summary = "更新分流")
    @PostMapping("/update")
    @Log
    @Permission(sign = "divide_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.DIVIDE, isUpdate = true)
    @OperationLog(type = "divide_manage_update")
    public ResponseContent update(@RequestBody DivideEntity divideEntity) {
        return divideService.update(divideEntity);
    }

    @Operation(summary = "分流详情")
    @GetMapping("/detail/{id}")
    @Log
    @Permission(sign = "divide_manage_detail", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent detail(@PathVariable("id") Integer id) {
        return divideService.detail(id);
    }

    @Operation(summary = "生效/失效分流")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "divide_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "divide_manage_valid")
    public ResponseContent valid(@RequestBody DivideEntity divideEntity) {
        return divideService.updateValid(divideEntity.getId(), divideEntity.getIsValid());
    }

    @Operation(summary = "分流下拉列表")
    @GetMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList() {
        return divideService.dropdownList();
    }

}
