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
import com.vgbhfive.v_rule.dto.line.LineQueryParam;
import com.vgbhfive.v_rule.entity.LineEntity;
import com.vgbhfive.v_rule.service.LineService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2025/11/24 23:12
 */
@Tag(name = "业务线管理", description = "业务线的列表、增改、下拉与连通性测试")
@RestController
@RequestMapping("/line")
public class LineController {

    @Resource
    private LineService lineService;

    @Operation(summary = "业务线列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "line_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@RequestBody LineQueryParam param) {
        return lineService.queryList(param);
    }

    @Operation(summary = "新增业务线")
    @PostMapping("/create")
    @Log
    @Permission(sign = "line_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.LINE)
    @OperationLog(type = "line_manage_create")
    public ResponseContent create(@Valid @RequestBody LineEntity lineEntity) {
        return lineService.create(lineEntity, false);
    }

    @Operation(summary = "更新业务线")
    @PostMapping("/update")
    @Log
    @Permission(sign = "line_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.LINE, isUpdate = true)
    @OperationLog(type = "line_manage_update")
    public ResponseContent update(@Valid @RequestBody LineEntity lineEntity) {
        return lineService.update(lineEntity);
    }

    @Operation(summary = "业务线下拉列表")
    @GetMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList() {
        return lineService.dropdownList();
    }

    @Operation(summary = "业务线连通性测试")
    @PostMapping("/test")
    @Log
    @Permission
    public ResponseContent testAlive(@Valid @RequestBody LineEntity lineEntity) {
        return lineService.testAlive(lineEntity);
    }

}
