package com.vgbhfive.v_rule.controller;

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
@RestController
@RequestMapping("/product/dynamic_limit")
public class ProductDynamicLimitController {

    @Resource
    private ProductService productService;
    @Resource
    private ProductDynamicLimitService productDynamicLimitService;

    @PostMapping("/list")
    @Log
    @Permission(sign = "product_dynamic_limit_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody ProductQueryParam param) {
        return productDynamicLimitService.queryList(param);
    }

    @PostMapping("/create")
    @Log
    @Permission(sign = "product_dynamic_limit_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_DYNAMIC_LIMIT)
    @OperationLog(type = "product_dynamic_limit_manage_create")
    public ResponseContent create(@RequestBody ProductDynamicLimitEntity productDynamicLimitEntity) {
        return productDynamicLimitService.create(productDynamicLimitEntity, false);
    }

    @PostMapping("/update")
    @Log
    @Permission(sign = "product_dynamic_limit_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_DYNAMIC_LIMIT, isUpdate = true)
    @OperationLog(type = "product_dynamic_limit_manage_update")
    public ResponseContent update(@RequestBody ProductDynamicLimitEntity productDynamicLimitEntity) {
        return productDynamicLimitService.update(productDynamicLimitEntity);
    }

    @PostMapping("/valid")
    @Log
    @Permission(sign = "product_dynamic_limit_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "product_dynamic_limit_manage_valid")
    public ResponseContent valid(@RequestBody ProductDynamicLimitEntity productDynamicLimitEntity) {
        return productService.updateValid(productDynamicLimitEntity.getId(), productDynamicLimitEntity.getIsValid());
    }

}
