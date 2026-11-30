package com.vgbhfive.v_rule.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.OperationLog;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.user.ChangePasswordParam;
import com.vgbhfive.v_rule.dto.user.LoginReq;
import com.vgbhfive.v_rule.dto.user.UserQueryParam;
import com.vgbhfive.v_rule.entity.UserEntity;
import com.vgbhfive.v_rule.service.UserService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2025/11/30 14:56
 */
@Tag(name = "用户管理", description = "用户登录注册、信息、密码、冻结解冻、列表与下拉")
@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @Operation(summary = "用户登录")
    @PostMapping("/login")
    @Log
    public ResponseContent login(@RequestBody LoginReq loginReq) {
        return userService.login(loginReq);
    }

    /**
     * MCP 登录：Authorization: Bearer vk_xxx 换取 Redis 访问令牌
     */
    @Operation(summary = "MCP 登录（密钥换取访问令牌）")
    @PostMapping("/mcp/login")
    @Log
    public ResponseContent mcpLogin(@RequestHeader(value = "Authorization", required = false) String authorization) {
        return userService.mcpLogin(authorization);
    }

    @Operation(summary = "获取当前用户信息")
    @GetMapping("/info")
    @Log
    @Permission
    public ResponseContent info(HttpServletRequest httpServletRequest) {
        return userService.info(httpServletRequest);
    }

    @Operation(summary = "注册用户")
    @PostMapping("/register")
    @Log
    @Permission(sign = "user_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent register(@RequestBody UserEntity userEntity) {
        return userService.register(userEntity);
    }

    @Operation(summary = "重置用户密码")
    @PostMapping("/resetPassword")
    @Log
    @Permission(sign = "user_manage_reset_password", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "user_manage_reset_password")
    public ResponseContent resetPassword(@RequestBody UserQueryParam param) {
        return userService.resetPassword(param.getEmail());
    }

    @Operation(summary = "冻结用户")
    @PostMapping("/freeze")
    @Log
    @Permission(sign = "user_manage_freeze", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "user_manage_freeze")
    public ResponseContent freeze(@RequestBody UserQueryParam param) {
        return userService.freeze(param.getEmail());
    }

    @Operation(summary = "解冻用户")
    @PostMapping("/normal")
    @Log
    @Permission(sign = "user_manage_normal", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "user_manage_normal")
    public ResponseContent normal(@RequestBody UserQueryParam param) {
        return userService.normal(param.getEmail());
    }

    @Operation(summary = "修改当前用户密码")
    @PostMapping("/changePassword")
    @Log
    public ResponseContent changePassword(@RequestBody ChangePasswordParam param) {
        return userService.changePassword(param);
    }

    @Operation(summary = "刷新令牌")
    @PostMapping("/refreshToken")
    @Log
    @Permission
    public ResponseContent refreshToken(HttpServletRequest httpServletRequest) {
        return userService.refreshToken(httpServletRequest);
    }

    @Operation(summary = "用户列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "user_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent list(@Valid @RequestBody UserQueryParam param) {
        return userService.list(param);
    }

    @Operation(summary = "用户下拉列表")
    @PostMapping("/dropdown")
    @Log
    @Permission
    public ResponseContent dropdownList() {
        return userService.dropdownList();
    }

}
