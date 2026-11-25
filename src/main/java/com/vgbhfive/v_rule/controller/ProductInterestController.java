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
import com.vgbhfive.v_rule.service.ProductInterestService;
import com.vgbhfive.v_rule.service.ProductService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * 利率
 * @author: vgbhfive
 * @date: 2025/11/27 23:02
 */
@Tag(name = "利率产品", description = "利率产品的列表、增改与生效失效")
@RestController
@RequestMapping("/product/interest")
public class ProductInterestController {

    @Resource
    private ProductInterestService productInterestService;
    @Resource
    private ProductService productService;

    @Operation(summary = "利率产品列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "product_interest_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody ProductQueryParam param) {
        return productInterestService.queryList(param);
    }

    @Operation(summary = "新增利率产品")
    @PostMapping("/create")
    @Log
    @Permission(sign = "product_interest_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_INTEREST)
    @OperationLog(type = "product_interest_manage_create")
    public ResponseContent create(@RequestBody ProductInterestEntity productInterestEntity) {
        return productInterestService.create(productInterestEntity, false);
    }

    @Operation(summary = "更新利率产品")
    @PostMapping("/update")
    @Log
    @Permission(sign = "product_interest_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.PRODUCT_INTEREST, isUpdate = true)
    @OperationLog(type = "product_interest_manage_update")
    public ResponseContent update(@RequestBody ProductInterestEntity productInterestEntity) {
        return productInterestService.update(productInterestEntity);
    }

    @Operation(summary = "生效/失效利率产品")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "product_interest_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "product_interest_manage_valid")
    public ResponseContent valid(@RequestBody ProductInterestEntity productInterestEntity) {
        return productService.updateValid(productInterestEntity.getId(), productInterestEntity.getIsValid());
    }

}
