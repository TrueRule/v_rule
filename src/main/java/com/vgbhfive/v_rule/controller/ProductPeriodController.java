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
import com.vgbhfive.v_rule.entity.ProductPeriodEntity;
import com.vgbhfive.v_rule.service.ProductPeriodService;
import com.vgbhfive.v_rule.service.ProductService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * 账期
 * @Author vgbhfive
 * @Date 2025/11/28 11:33
 */
@Tag(name = "账期产品", description = "账期产品的列表、增改与生效失效")
@RestController
@RequestMapping("/product/period")
public class ProductPeriodController {

    @Resource
    private ProductPeriodService productPeriodService;
    @Resource
    private ProductService productService;

    @Operation(summary = "账期产品列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "product_period_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody ProductQueryParam param) {
        return productPeriodService.queryList(param);
    }

    @Operation(summary = "新增账期产品")
    @PostMapping("/create")
    @Log
    @Permission(sign = "product_period_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_PERIOD)
    @OperationLog(type = "product_period_manage_create")
    public ResponseContent create(@RequestBody ProductPeriodEntity productPeriodEntity) {
        return productPeriodService.create(productPeriodEntity, false);
    }

    @Operation(summary = "更新账期产品")
    @PostMapping("/update")
    @Log
    @Permission(sign = "product_period_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_PERIOD, isUpdate = true)
    @OperationLog(type = "product_period_manage_update")
    public ResponseContent update(@RequestBody ProductPeriodEntity productPeriodEntity) {
        return productPeriodService.update(productPeriodEntity);
    }

    @Operation(summary = "生效/失效账期产品")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "product_period_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "product_period_manage_valid")
    public ResponseContent valid(@RequestBody ProductInterestEntity productInterestEntity) {
        return productService.updateValid(productInterestEntity.getId(), productInterestEntity.getIsValid());
    }

}
