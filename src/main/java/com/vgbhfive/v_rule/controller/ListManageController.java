package com.vgbhfive.v_rule.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.OperationLog;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.list.ListManageQueryParam;
import com.vgbhfive.v_rule.dto.list.ListManageValidParam;
import com.vgbhfive.v_rule.entity.ListManageEntity;
import com.vgbhfive.v_rule.service.ListManageService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @Author vgbhfive
 * @Date 2026/5/28 12:02
 */
@Tag(name = "名单管理", description = "名单的列表、增改与生效失效")
@RestController
@RequestMapping("/listManage")
public class ListManageController {

    @Resource
    private ListManageService listManageService;

    @Operation(summary = "名单列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "list_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody ListManageQueryParam param) {
        return listManageService.queryList(param);
    }

    @Operation(summary = "新增名单")
    @PostMapping("/create")
    @Log
    @Permission(sign = "list_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "list_manage_create")
    public ResponseContent create(@Valid @RequestBody ListManageEntity listManageEntity) {
        return listManageService.create(listManageEntity, false);
    }

    @Operation(summary = "更新名单")
    @PostMapping("/update")
    @Log
    @Permission(sign = "list_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "list_manage_update")
    public ResponseContent update(@Valid @RequestBody ListManageEntity listManageEntity) {
        return listManageService.update(listManageEntity);
    }

    @Operation(summary = "生效/失效名单")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "list_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "list_manage_valid")
    public ResponseContent valid(@Valid @RequestBody ListManageValidParam param) {
        return listManageService.updateValid(param.getId(), param.getIsValid());
    }

}
