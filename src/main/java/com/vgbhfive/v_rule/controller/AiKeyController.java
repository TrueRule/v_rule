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
import com.vgbhfive.v_rule.dto.aiKey.AiKeyQueryParam;
import com.vgbhfive.v_rule.entity.AiKeyEntity;
import com.vgbhfive.v_rule.service.AiKeyService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * AI 密钥管理
 *
 * @author vgbhfive
 */
@Tag(name = "AI 密钥管理", description = "AI 密钥的列表查询、生成、生效/失效与删除")
@RestController
@RequestMapping("/aiKey")
public class AiKeyController {

    @Resource
    private AiKeyService aiKeyService;

    /**
     * 密钥列表
     */
    @Operation(summary = "密钥列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "ai_key_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent list(@Valid @RequestBody AiKeyQueryParam param) {
        return aiKeyService.list(param);
    }

    /**
     * 全部密钥列表
     */
    @Operation(summary = "全部密钥列表")
    @PostMapping("/list/all")
    @Log
    @Permission(sign = "ai_key_manage_all", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent listAll(@Valid @RequestBody AiKeyQueryParam param) {
        return aiKeyService.listAll(param);
    }

    /**
     * 生成（保存）密钥
     */
    @Operation(summary = "生成密钥")
    @PostMapping("/create")
    @Log
    @Permission(sign = "ai_key_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.AI_KEY)
    @OperationLog(type = "ai_key_manage_create")
    public ResponseContent create(@Valid @RequestBody AiKeyEntity param) {
        return aiKeyService.create(param);
    }

    /**
     * 生效 / 失效（本人权限）
     */
    @Operation(summary = "生效/失效（本人密钥）")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "ai_key_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.AI_KEY, isUpdate = true)
    @OperationLog(type = "ai_key_manage_valid")
    public ResponseContent valid(@RequestBody AiKeyEntity param) {
        return aiKeyService.valid(param, true);
    }

    /**
     * 生效 / 失效（他人权限）
     */
    @Operation(summary = "生效/失效（他人密钥）")
    @PostMapping("/valid_all")
    @Log
    @Permission(sign = "ai_key_manage_all_valid", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.AI_KEY, isUpdate = true)
    @OperationLog(type = "ai_key_manage_all_valid")
    public ResponseContent validAll(@RequestBody AiKeyEntity param) {
        return aiKeyService.valid(param, false);
    }

    /**
     * 删除本人密钥
     */
    @Operation(summary = "删除本人密钥")
    @PostMapping("/delete")
    @Log
    @Permission(sign = "ai_key_manage_delete", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.AI_KEY, isUpdate = true)
    @OperationLog(type = "ai_key_manage_delete")
    public ResponseContent delete(@RequestBody AiKeyEntity param) {
        return aiKeyService.delete(param, true);
    }

    /**
     * 删除他人密钥
     */
    @Operation(summary = "删除他人密钥")
    @PostMapping("/delete_all")
    @Log
    @Permission(sign = "ai_key_manage_all_delete", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.AI_KEY, isUpdate = true)
    @OperationLog(type = "ai_key_manage_all_delete")
    public ResponseContent deleteAll(@RequestBody AiKeyEntity param) {
        return aiKeyService.delete(param, false);
    }

}
