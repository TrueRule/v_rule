package com.vgbhfive.v_rule.controller;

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
@RestController
@RequestMapping("/scene")
public class SceneController {

    @Resource
    private SceneService sceneService;

    @PostMapping("/list")
    @Log
    @Permission(sign = "scene_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@RequestBody SceneQueryParam param) {
        return sceneService.queryList(param);
    }

    @PostMapping("/create")
    @Log
    @Permission(sign = "scene_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.SCENE)
    @OperationLog(type = "scene_manage_create")
    public ResponseContent create(@RequestBody SceneEntity sceneEntity) {
        return sceneService.create(sceneEntity, false);
    }

    @PostMapping("/update")
    @Log
    @Permission(sign = "scene_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.SCENE, isUpdate = true)
    @OperationLog(type = "scene_manage_update")
    public ResponseContent update(@RequestBody SceneEntity sceneEntity) {
        return sceneService.update(sceneEntity);
    }

    @PostMapping("/valid")
    @Log
    @Permission(sign = "scene_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "scene_manage_valid")
    public ResponseContent valid(@RequestBody SceneEntity sceneEntity) {
        return sceneService.updateValid(sceneEntity.getId(), sceneEntity.getIsValid());
    }

    @PostMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList(@RequestBody SceneQueryParam param) {
        return sceneService.dropdownList(param);
    }

}
