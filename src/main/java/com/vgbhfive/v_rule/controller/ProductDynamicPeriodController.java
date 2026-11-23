package com.vgbhfive.v_rule.controller;

import com.vgbhfive.v_rule.common.aop.CheckParams;
import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.OperationLog;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.product.ProductQueryParam;
import com.vgbhfive.v_rule.entity.ProductDynamicPeriodEntity;
import com.vgbhfive.v_rule.service.ProductDynamicPeriodService;
import com.vgbhfive.v_rule.service.ProductService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @Author vgbhfive
 * @Date 2026/3/31 20:20
 */
@RestController
@RequestMapping("/product/dynamic_period")
public class ProductDynamicPeriodController {

    @Resource
    private ProductService productService;
    @Resource
    private ProductDynamicPeriodService productDynamicPeriodService;

    @PostMapping("/list")
    @Log
    @Permission(sign = "product_dynamic_period_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody ProductQueryParam param) {
        return productDynamicPeriodService.queryList(param);
    }

    @PostMapping("/create")
    @Log
    @Permission(sign = "product_dynamic_period_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_DYNAMIC_PERIOD)
    @OperationLog(type = "product_dynamic_period_manage_create")
    public ResponseContent create(@RequestBody ProductDynamicPeriodEntity productDynamicPeriodEntity) {
        return productDynamicPeriodService.create(productDynamicPeriodEntity, false);
    }

    @PostMapping("/update")
    @Log
    @Permission(sign = "product_dynamic_period_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_DYNAMIC_PERIOD, isUpdate = true)
    @OperationLog(type = "product_dynamic_period_manage_update")
    public ResponseContent update(@RequestBody ProductDynamicPeriodEntity productDynamicPeriodEntity) {
        return productDynamicPeriodService.update(productDynamicPeriodEntity);
    }

    @PostMapping("/valid")
    @Log
    @Permission(sign = "product_dynamic_period_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "product_dynamic_period_manage_valid")
    public ResponseContent valid(@RequestBody ProductDynamicPeriodEntity productDynamicPeriodEntity) {
        return productService.updateValid(productDynamicPeriodEntity.getId(), productDynamicPeriodEntity.getIsValid());
    }

}
