package com.vgbhfive.v_rule.controller;

import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.model.ModelListQueryParam;
import com.vgbhfive.v_rule.entity.ModelEntity;
import com.vgbhfive.v_rule.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * @author: vgbhfive
 * @date: 2026/7/9 23:41
 */
@RestController
@RequestMapping("/model")
public class ModelController {

    @Autowired
    private ModelService modelService;

    @PostMapping("/list")
    @Log
    @Permission(sign = "model_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@RequestBody ModelListQueryParam param) {
        return modelService.queryList(param);
    }

    @PostMapping("/create")
    @Log
    @Permission(sign = "model_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent create(@Valid @RequestBody ModelEntity modelEntity) {
        return modelService.create(modelEntity, false);
    }

    @PostMapping("/update")
    @Log
    @Permission(sign = "model_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent update(@Valid @RequestBody ModelEntity modelEntity) {
        return modelService.update(modelEntity);
    }

    @PostMapping("/info")
    @Log
    @Permission
    public ResponseContent info(@Valid @RequestBody ModelEntity modelEntity) {
        return modelService.info(modelEntity);
    }

    @PostMapping("/trial")
    @Log
    @Permission(sign = "model_manage_trial", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent trial(@Valid @RequestBody ModelEntity modelEntity) {
        return modelService.trial(modelEntity);
    }

    @PostMapping("/deploy")
    @Log
    @Permission(sign = "model_manage_deploy", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent deploy(@Valid @RequestBody ModelEntity modelEntity) {
        return modelService.deploy(modelEntity);
    }

}
