package com.vgbhfive.v_rule.controller;

import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.OperationLog;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.list.ListManageQueryParam;
import com.vgbhfive.v_rule.entity.ListManageEntity;
import com.vgbhfive.v_rule.entity.RuleEntity;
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
@RestController
@RequestMapping("/listManage")
public class ListManageController {

    @Resource
    private ListManageService listManageService;

    @PostMapping("/list")
    @Log
    @Permission(sign = "list_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@RequestBody ListManageQueryParam param) {
        return listManageService.queryList(param);
    }

    @PostMapping("/create")
    @Log
    @Permission(sign = "list_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "list_manage_create")
    public ResponseContent create(@Valid @RequestBody ListManageEntity listManageEntity) {
        return listManageService.create(listManageEntity, false);
    }

    @PostMapping("/update")
    @Log
    @Permission(sign = "list_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "list_manage_update")
    public ResponseContent update(@Valid @RequestBody ListManageEntity listManageEntity) {
        return listManageService.update(listManageEntity);
    }

    @PostMapping("/valid")
    @Log
    @Permission(sign = "list_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "list_manage_valid")
    public ResponseContent valid(@RequestBody RuleEntity ruleEntity) {
        return listManageService.updateValid(ruleEntity.getId(), ruleEntity.getIsValid());
    }

}
