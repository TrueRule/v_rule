package com.vgbhfive.v_rule.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.deploy.DeployQueryParam;
import com.vgbhfive.v_rule.dto.deploy.DeployRollBack;
import com.vgbhfive.v_rule.entity.DeployEntity;
import com.vgbhfive.v_rule.service.DeployService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2025/11/29 1:09
 */
@Tag(name = "发布管理", description = "场景上线、版本差异、发布记录与回滚")
@RestController
@RequestMapping("/deploy")
public class DeployController {

    @Resource
    private DeployService deployService;

    /**
     * 查询可上线的场景列表
     * @param param
     * @return
     */
    @Operation(summary = "可上线场景列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "deploy_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody DeployQueryParam param) {
        return deployService.queryList(param);
    }

    /**
     * 查询已上线的场景记录
     * @param param
     * @return
     */
    @Operation(summary = "已上线场景记录")
    @PostMapping("/done/list")
    @Log
    @Permission
    public ResponseContent queryDeployList(@Valid @RequestBody DeployQueryParam param) {
        return deployService.queryDoneList(param);
    }

    @Operation(summary = "发布下拉列表")
    @PostMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList(@RequestBody DeployQueryParam param) {
        return deployService.dropdownList(param);
    }

    /**
     * 上次上线版本与当前版本的差异
     * @param sceneNo
     * @param sceneType
     * @return
     */
    @Operation(summary = "版本差异对比")
    @PostMapping("/diff")
    @Log
    @Permission(sign = "deploy_manage_diff", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent diff(@RequestParam("no") String sceneNo, @RequestParam("type") String sceneType) throws Exception {
        return deployService.diff(sceneNo, sceneType);
    }

    /**
     * 通过审核并构建场景的策略数据
     * @param deployEntity
     * @return
     */
    @Operation(summary = "审核通过并构建策略")
    @PostMapping("/pass")
    @Log
    @Permission(sign = "deploy_manage_deploy", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent pass(@RequestBody DeployEntity deployEntity) {
        return deployService.pass(deployEntity);
    }

    /**
     * 回滚场景版本列表
     * @param deployEntity
     * @return
     */
    @Operation(summary = "可回滚版本列表")
    @PostMapping("/rollback/versions")
    @Log
    @Permission
    public ResponseContent rollbackVersionList(@RequestBody DeployEntity deployEntity) {
        return deployService.rollbackVersionList(deployEntity.getDeployNo());
    }

    /**
     * 回滚场景
     * @return
     */
    @Operation(summary = "回滚场景版本")
    @PostMapping("/rollback")
    @Log
    @Permission(sign = "deploy_manage_rollback", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent rollback(@RequestBody DeployRollBack deployRollBack) {
        return deployService.rollback(deployRollBack);
    }

}
