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
@Tag(name = "模型管理", description = "模型的列表、增改、详情、试算与发布")
@RestController
@RequestMapping("/model")
public class ModelController {

    @Autowired
    private ModelService modelService;

    @Operation(summary = "模型列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "model_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@RequestBody ModelListQueryParam param) {
        return modelService.queryList(param);
    }

    @Operation(summary = "新增模型（文件上传）")
    @PostMapping(value = "/create", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Log
    @Permission(sign = "model_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.MODEL)
    @OperationLog(type = "model_manage_create", missingBody = true)
    public ResponseContent create(@ModelAttribute ModelEntity modelEntity) {
        return modelService.create(modelEntity, false);
    }

    @Operation(summary = "更新模型（文件上传）")
    @PostMapping(value = "/update", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Log
    @Permission(sign = "model_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.MODEL, isUpdate = true)
    @OperationLog(type = "model_manage_update", missingBody = true)
    public ResponseContent update(@ModelAttribute ModelEntity modelEntity) {
        return modelService.update(modelEntity);
    }

    @Operation(summary = "模型详情")
    @PostMapping("/detail/{id}")
    @Log
    @Permission
    public ResponseContent info(@PathVariable("id") Integer id) {
        return modelService.info(id);
    }

    @Operation(summary = "模型试算")
    @PostMapping("/trial")
    @Log
    @Permission(sign = "model_manage_trial", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "model_manage_trial")
    public ResponseContent trial(@Valid @RequestBody ModelEntity modelEntity) {
        return modelService.trial(modelEntity);
    }

    @Operation(summary = "发布模型")
    @PostMapping("/deploy")
    @Log
    @Permission(sign = "model_manage_deploy", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "model_manage_deploy")
    public ResponseContent deploy(@Valid @RequestBody ModelEntity modelEntity) {
        return modelService.deploy(modelEntity);
    }

}
