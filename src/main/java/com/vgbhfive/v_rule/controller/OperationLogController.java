package com.vgbhfive.v_rule.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.operation.OperationLogQueryParam;
import com.vgbhfive.v_rule.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: vgbhfive
 * @date: 2026/7/21 21:15
 */
@Tag(name = "操作日志", description = "系统操作日志查询")
@RestController
@RequestMapping("/operation")
public class OperationLogController {

    @Autowired
    private OperationLogService operationLogService;

    @Operation(summary = "操作日志列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "operation_log_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@RequestBody OperationLogQueryParam param) {
        return operationLogService.queryList(param);
    }

}
