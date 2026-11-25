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
import com.vgbhfive.v_rule.entity.ProductEntity;
import com.vgbhfive.v_rule.entity.ProductInterestEntity;
import com.vgbhfive.v_rule.service.ProductCustomService;
import com.vgbhfive.v_rule.service.ProductService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * 自定义
 * @Author vgbhfive
 * @Date 2025/11/28 11:33
 */
@Tag(name = "自定义产品", description = "自定义产品的列表、增改、详情与生效失效")
@RestController
@RequestMapping("/product/custom")
public class ProductCustomController {

    @Resource
    private ProductCustomService productCustomService;
    @Resource
    private ProductService productService;

    @Operation(summary = "自定义产品列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "product_custom_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody ProductQueryParam param) {
        return productCustomService.queryList(param);
    }

    @Operation(summary = "新增自定义产品")
    @PostMapping("/create")
    @Log
    @Permission(sign = "product_custom_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_CUSTOM)
    @OperationLog(type = "product_custom_manage_create")
    public ResponseContent create(@RequestBody ProductEntity productEntity) {
        return productCustomService.create(productEntity, false);
    }

    @Operation(summary = "自定义产品详情")
    @GetMapping("/detail/{id}")
    @Log
    @Permission(sign = "product_custom_manage_detail", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent detail(@PathVariable("id") Integer id) {
        return productCustomService.detail(id);
    }

    @Operation(summary = "更新自定义产品")
    @PostMapping("/update")
    @Log
    @Permission(sign = "product_custom_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_CUSTOM, isUpdate = true)
    @OperationLog(type = "product_custom_manage_update")
    public ResponseContent update(@RequestBody ProductEntity productEntity) {
        return productCustomService.update(productEntity);
    }

    @Operation(summary = "生效/失效自定义产品")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "product_custom_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "product_custom_manage_valid")
    public ResponseContent valid(@RequestBody ProductInterestEntity productInterestEntity) {
        return productService.updateValid(productInterestEntity.getId(), productInterestEntity.getIsValid());
    }

}
