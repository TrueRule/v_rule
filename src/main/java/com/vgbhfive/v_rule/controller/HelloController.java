package com.vgbhfive.v_rule.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletResponse;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2025/11/26 21:10
 */
@Tag(name = "系统探活", description = "服务存活检查与探活开关")
@RestController
@RequestMapping
public class HelloController {

    private static Boolean flag = true;

    @Operation(summary = "服务存活检查")
    @GetMapping("/alive")
    @Log
    public ResponseContent alive(HttpServletResponse servletResponse) {
        if (flag) {
            return ResponseContent.success();
        }
        servletResponse.setStatus(500);
        return ResponseContent.error();
    }

    @Operation(summary = "停止服务探活")
    @GetMapping("/stop")
    @Permission(sign = "system_alive_manage", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent stop(HttpServletResponse servletResponse) {
        flag = false;
        return ResponseContent.success("stop server!");
    }

    @Operation(summary = "恢复服务探活")
    @GetMapping("/start")
    @Permission(sign = "system_alive_manage", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent start(HttpServletResponse servletResponse) {
        flag = true;
        return ResponseContent.success("start server!");
    }

}
