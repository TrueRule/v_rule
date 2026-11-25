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
import com.vgbhfive.v_rule.dto.datasource.DataSourceQueryParam;
import com.vgbhfive.v_rule.entity.DataSourceEntity;
import com.vgbhfive.v_rule.entity.DataSourceFunctionEntity;
import com.vgbhfive.v_rule.service.DataSourceService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @Author vgbhfive
 * @Date 2025/11/26 12:12
 */
@Tag(name = "数据源管理", description = "数据源的列表、增改、详情、生效失效与连接试算")
@RestController
@RequestMapping("/dataSource")
public class DataSourceController {

    @Resource
    private DataSourceService dataSourceService;

    @Operation(summary = "数据源列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "data_source_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent queryList(@Valid @RequestBody DataSourceQueryParam param) {
        return dataSourceService.queryList(param);
    }

    @Operation(summary = "新增数据源")
    @PostMapping("/create")
    @Log
    @Permission(sign = "data_source_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.DATA_SOURCE)
    @OperationLog(type = "data_source_manage_create")
    public ResponseContent create(@RequestBody DataSourceEntity dataSourceEntity) {
        return dataSourceService.create(dataSourceEntity, false);
    }

    @Operation(summary = "更新数据源")
    @PostMapping("/update")
    @Log
    @Permission(sign = "data_source_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.DATA_SOURCE, isUpdate = true)
    @OperationLog(type = "data_source_manage_update")
    public ResponseContent update(@RequestBody DataSourceEntity dataSourceEntity) {
        return dataSourceService.update(dataSourceEntity);
    }

    @Operation(summary = "数据源详情")
    @PostMapping("/detail/{id}")
    @Log
    @Permission(sign = "data_source_manage_detail", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent info(@PathVariable("id") Integer id) {
        return dataSourceService.detail(id);
    }

    @Operation(summary = "生效/失效数据源")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "data_source_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "data_source_manage_valid")
    public ResponseContent valid(@RequestBody DataSourceEntity dataSourceEntity) {
        return dataSourceService.updateValid(dataSourceEntity.getId(), dataSourceEntity.getIsValid());
    }

    @Operation(summary = "数据源连接试算")
    @PostMapping("/trial")
    @Log
    @Permission(sign = "data_source_manage_trial", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent trial(@RequestBody DataSourceFunctionEntity dataSourceFunctionEntity) {
        return ResponseContent.success();
    }

    @Operation(summary = "数据源下拉列表")
    @PostMapping("/dropdown/list")
    @Log
    @Permission
    public ResponseContent dropdownList(@RequestBody DataSourceQueryParam param) {
        return dataSourceService.dropdownList(param);
    }

}
