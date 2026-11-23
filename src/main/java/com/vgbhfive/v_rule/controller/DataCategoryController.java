package com.vgbhfive.v_rule.controller;

import com.vgbhfive.v_rule.common.aop.CheckParams;
import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.OperationLog;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.datacategory.DataCategoryQueryParam;
import com.vgbhfive.v_rule.entity.DataCategoryEntity;
import com.vgbhfive.v_rule.service.DataCategoryService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2025/11/26 21:27
 */
@RestController
@RequestMapping("/dataCategory")
public class DataCategoryController {

    @Resource
    private DataCategoryService dataCategoryService;

    @PostMapping("/list")
    @Log
    @Permission(sign = "data_category_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody DataCategoryQueryParam param) {
        return dataCategoryService.queryList(param);
    }

    @PostMapping("/create")
    @Log
    @Permission(sign = "data_category_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.DATA_CATEGORY)
    @OperationLog(type = "data_category_manage_create")
    public ResponseContent create(@RequestBody DataCategoryEntity dataCategoryEntity) {
        return dataCategoryService.create(dataCategoryEntity, false);
    }

    @PostMapping("/update")
    @Log
    @Permission(sign = "data_category_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.DATA_CATEGORY, isUpdate = true)
    @OperationLog(type = "data_category_manage_update")
    public ResponseContent update(@RequestBody DataCategoryEntity dataCategoryEntity) {
        return dataCategoryService.update(dataCategoryEntity);
    }

    @PostMapping("/valid")
    @Log
    @Permission(sign = "data_category_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "data_category_manage_valid")
    public ResponseContent valid(@RequestBody DataCategoryEntity dataCategoryEntity) {
        return dataCategoryService.updateValid(dataCategoryEntity.getId(), dataCategoryEntity.getIsValid());
    }

    @PostMapping("/detail/{id}")
    @Log
    @Permission(sign = "data_category_manage_detail", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent detail(@PathVariable("id") Integer id) {
        return dataCategoryService.detail(id);
    }

    @PostMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList(@RequestBody DataCategoryQueryParam param) {
        return dataCategoryService.dropdownList(param);
    }

    @PostMapping("/trial")
    @Log
    @Permission(sign = "data_category_manage_trial", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent trial(@RequestBody DataCategoryEntity dataCategoryEntity) {
        return dataCategoryService.trial(dataCategoryEntity);
    }

    @PostMapping("/local/table/tables")
    @Log
    @Permission
    public ResponseContent localTableTables(@RequestBody DataCategoryQueryParam param) {
        return dataCategoryService.localTableTables(param);
    }

    @PostMapping("/local/table/columns")
    @Log
    @Permission
    public ResponseContent localTableColumns(@RequestBody DataCategoryQueryParam param) {
        return dataCategoryService.localTableColumns(param);
    }

}
