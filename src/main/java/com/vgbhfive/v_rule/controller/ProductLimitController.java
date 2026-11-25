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
import com.vgbhfive.v_rule.entity.ProductInterestEntity;
import com.vgbhfive.v_rule.entity.ProductLimitEntity;
import com.vgbhfive.v_rule.service.ProductLimitService;
import com.vgbhfive.v_rule.service.ProductService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * 额度
 * @Author vgbhfive
 * @Date 2025/11/28 11:33
 */
@Tag(name = "额度产品", description = "额度产品的列表、增改与生效失效")
@RestController
@RequestMapping("/product/limit")
public class ProductLimitController {

    @Resource
    private ProductLimitService productLimitService;
    @Resource
    private ProductService productService;

    @Operation(summary = "额度产品列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "product_limit_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody ProductQueryParam param) {
        return productLimitService.queryList(param);
    }

    @Operation(summary = "新增额度产品")
    @PostMapping("/create")
    @Log
    @Permission(sign = "product_limit_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_LIMIT)
    @OperationLog(type = "product_limit_manage_create")
    public ResponseContent create(@RequestBody ProductLimitEntity productLimitEntity) {
        return productLimitService.create(productLimitEntity, false);
    }

    @Operation(summary = "更新额度产品")
    @PostMapping("/update")
    @Log
    @Permission(sign = "product_limit_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_LIMIT, isUpdate = true)
    @OperationLog(type = "product_limit_manage_update")
    public ResponseContent update(@RequestBody ProductLimitEntity productLimitEntity) {
        return productLimitService.update(productLimitEntity);
    }

    @Operation(summary = "生效/失效额度产品")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "product_limit_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "product_limit_manage_valid")
    public ResponseContent valid(@RequestBody ProductInterestEntity productInterestEntity) {
        return productService.updateValid(productInterestEntity.getId(), productInterestEntity.getIsValid());
    }

}
