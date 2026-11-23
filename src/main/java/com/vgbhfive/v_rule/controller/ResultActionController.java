package com.vgbhfive.v_rule.controller;

import com.vgbhfive.v_rule.common.aop.CheckParams;
import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.OperationLog;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.resultAction.ResultActionQueryParam;
import com.vgbhfive.v_rule.entity.ResultActionEntity;
import com.vgbhfive.v_rule.service.ResulActionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @author: vgbhfive
 * @date: 2026/6/29 22:23
 */
@RestController
@RequestMapping("/resultAction")
public class ResultActionController {

    @Resource
    private ResulActionService resulActionService;

    @PostMapping("/list")
    @Log
    @Permission(sign = "result_action_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody ResultActionQueryParam param) {
        return resulActionService.queryList(param);
    }

    @PostMapping("/create")
    @Log
    @Permission(sign = "result_action_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.RESULT_ACTION)
    @OperationLog(type = "result_action_create")
    public ResponseContent create(@Valid @RequestBody ResultActionEntity entity) {
        return resulActionService.create(entity, false);
    }

    @PostMapping("/update")
    @Log
    @Permission(sign = "result_action_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.RESULT_ACTION, isUpdate = true)
    @OperationLog(type = "result_action_update")
    public ResponseContent update(@Valid @RequestBody ResultActionEntity entity) {
        return resulActionService.update(entity);
    }

    @PostMapping("/valid")
    @Log
    @Permission(sign = "result_action_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "result_action_valid")
    public ResponseContent valid(@RequestBody ResultActionEntity entity) {
        return resulActionService.updateValid(entity.getId(), entity.getIsValid());
    }

    @PostMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList(@Valid @RequestBody ResultActionQueryParam param) {
        return resulActionService.dropdownList(param);
    }

}
