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
import com.vgbhfive.v_rule.dto.product.ProductQueryParam;
import com.vgbhfive.v_rule.entity.ProductDynamicLimitEntity;
import com.vgbhfive.v_rule.service.ProductDynamicLimitService;
import com.vgbhfive.v_rule.service.ProductService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * 动态额度
 * @Author vgbhfive
 * @Date 2026/03/31 17:31
 */
@Tag(name = "动态额度产品", description = "动态额度产品的列表、增改与生效失效")
@RestController
@RequestMapping("/product/dynamic_limit")
public class ProductDynamicLimitController {

    @Resource
    private ProductService productService;
    @Resource
    private ProductDynamicLimitService productDynamicLimitService;

    @Operation(summary = "动态额度产品列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "product_dynamic_limit_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody ProductQueryParam param) {
        return productDynamicLimitService.queryList(param);
    }

    @Operation(summary = "新增动态额度产品")
    @PostMapping("/create")
    @Log
    @Permission(sign = "product_dynamic_limit_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_DYNAMIC_LIMIT)
    @OperationLog(type = "product_dynamic_limit_manage_create")
    public ResponseContent create(@RequestBody ProductDynamicLimitEntity productDynamicLimitEntity) {
        return productDynamicLimitService.create(productDynamicLimitEntity, false);
    }

    @Operation(summary = "更新动态额度产品")
    @PostMapping("/update")
    @Log
    @Permission(sign = "product_dynamic_limit_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_DYNAMIC_LIMIT, isUpdate = true)
    @OperationLog(type = "product_dynamic_limit_manage_update")
    public ResponseContent update(@RequestBody ProductDynamicLimitEntity productDynamicLimitEntity) {
        return productDynamicLimitService.update(productDynamicLimitEntity);
    }

    @Operation(summary = "生效/失效动态额度产品")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "product_dynamic_limit_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "product_dynamic_limit_manage_valid")
    public ResponseContent valid(@RequestBody ProductDynamicLimitEntity productDynamicLimitEntity) {
        return productService.updateValid(productDynamicLimitEntity.getId(), productDynamicLimitEntity.getIsValid());
    }

}
