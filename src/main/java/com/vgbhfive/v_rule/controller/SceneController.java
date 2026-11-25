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
import com.vgbhfive.v_rule.dto.scene.SceneQueryParam;
import com.vgbhfive.v_rule.entity.SceneEntity;
import com.vgbhfive.v_rule.service.SceneService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2025/11/23 22:53
 */
@Tag(name = "场景管理", description = "场景的列表、增改、生效失效与下拉")
@RestController
@RequestMapping("/scene")
public class SceneController {

    @Resource
    private SceneService sceneService;

    @Operation(summary = "场景列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "scene_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@RequestBody SceneQueryParam param) {
        return sceneService.queryList(param);
    }

    @Operation(summary = "新增场景")
    @PostMapping("/create")
    @Log
    @Permission(sign = "scene_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.SCENE)
    @OperationLog(type = "scene_manage_create")
    public ResponseContent create(@RequestBody SceneEntity sceneEntity) {
        return sceneService.create(sceneEntity, false);
    }

    @Operation(summary = "更新场景")
    @PostMapping("/update")
    @Log
    @Permission(sign = "scene_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.SCENE, isUpdate = true)
    @OperationLog(type = "scene_manage_update")
    public ResponseContent update(@RequestBody SceneEntity sceneEntity) {
        return sceneService.update(sceneEntity);
    }

    @Operation(summary = "生效/失效场景")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "scene_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "scene_manage_valid")
    public ResponseContent valid(@RequestBody SceneEntity sceneEntity) {
        return sceneService.updateValid(sceneEntity.getId(), sceneEntity.getIsValid());
    }

    @Operation(summary = "场景下拉列表")
    @PostMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList(@RequestBody SceneQueryParam param) {
        return sceneService.dropdownList(param);
    }

}
