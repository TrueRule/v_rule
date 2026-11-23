package com.vgbhfive.v_rule.controller;

import com.vgbhfive.v_rule.common.aop.CheckParams;
import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.model.ModelListQueryParam;
import com.vgbhfive.v_rule.entity.ModelEntity;
import com.vgbhfive.v_rule.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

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

    @PostMapping(value = "/create", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Log
    @Permission(sign = "model_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.MODEL)
    public ResponseContent create(@ModelAttribute ModelEntity modelEntity) {
        return modelService.create(modelEntity, false);
    }

    @PostMapping(value = "/update", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Log
    @Permission(sign = "model_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.MODEL, isUpdate = true)
    public ResponseContent update(@ModelAttribute ModelEntity modelEntity) {
        return modelService.update(modelEntity);
    }

    @PostMapping("/detail/{id}")
    @Log
    @Permission
    public ResponseContent info(@PathVariable("id") Integer id) {
        return modelService.info(id);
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
