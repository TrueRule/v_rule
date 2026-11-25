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
@Tag(name = "数据分类管理", description = "数据分类的列表、增改、详情、试算及本地库表/字段查询")
@RestController
@RequestMapping("/dataCategory")
public class DataCategoryController {

    @Resource
    private DataCategoryService dataCategoryService;

    @Operation(summary = "数据分类列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "data_category_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody DataCategoryQueryParam param) {
        return dataCategoryService.queryList(param);
    }

    @Operation(summary = "新增数据分类")
    @PostMapping("/create")
    @Log
    @Permission(sign = "data_category_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.DATA_CATEGORY)
    @OperationLog(type = "data_category_manage_create")
    public ResponseContent create(@RequestBody DataCategoryEntity dataCategoryEntity) {
        return dataCategoryService.create(dataCategoryEntity, false);
    }

    @Operation(summary = "更新数据分类")
    @PostMapping("/update")
    @Log
    @Permission(sign = "data_category_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.DATA_CATEGORY, isUpdate = true)
    @OperationLog(type = "data_category_manage_update")
    public ResponseContent update(@RequestBody DataCategoryEntity dataCategoryEntity) {
        return dataCategoryService.update(dataCategoryEntity);
    }

    @Operation(summary = "生效/失效数据分类")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "data_category_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "data_category_manage_valid")
    public ResponseContent valid(@RequestBody DataCategoryEntity dataCategoryEntity) {
        return dataCategoryService.updateValid(dataCategoryEntity.getId(), dataCategoryEntity.getIsValid());
    }

    @Operation(summary = "数据分类详情")
    @PostMapping("/detail/{id}")
    @Log
    @Permission(sign = "data_category_manage_detail", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent detail(@PathVariable("id") Integer id) {
        return dataCategoryService.detail(id);
    }

    @Operation(summary = "数据分类下拉列表")
    @PostMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList(@RequestBody DataCategoryQueryParam param) {
        return dataCategoryService.dropdownList(param);
    }

    @Operation(summary = "数据分类试算")
    @PostMapping("/trial")
    @Log
    @Permission(sign = "data_category_manage_trial", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent trial(@RequestBody DataCategoryEntity dataCategoryEntity) {
        return dataCategoryService.trial(dataCategoryEntity);
    }

    @Operation(summary = "本地库表列表")
    @PostMapping("/local/table/tables")
    @Log
    @Permission
    public ResponseContent localTableTables(@RequestBody DataCategoryQueryParam param) {
        return dataCategoryService.localTableTables(param);
    }

    @Operation(summary = "本地库表字段列表")
    @PostMapping("/local/table/columns")
    @Log
    @Permission
    public ResponseContent localTableColumns(@RequestBody DataCategoryQueryParam param) {
        return dataCategoryService.localTableColumns(param);
    }

}
