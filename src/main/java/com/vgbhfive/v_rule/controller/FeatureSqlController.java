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
import com.vgbhfive.v_rule.dto.feature.FeatureQueryParam;
import com.vgbhfive.v_rule.entity.FeatureEntity;
import com.vgbhfive.v_rule.service.FeatureService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

/**
 * @author: vgbhfive
 * @date: 2026/8/3 21:24
 */
@Tag(name = "SQL 特征管理", description = "SQL 特征的列表、增改、详情、试算、发布与生效失效")
@RestController
@RequestMapping("/feature/sql")
public class FeatureSqlController {

    @Resource
    private FeatureService featureService;

    @Operation(summary = "SQL 特征列表")
    @PostMapping("/list")
    @Log
    @Permission(sign = "feature_sql_manage", checkPermission = true, type = PermissionType.PAGE)
    public ResponseContent querySqlList(@RequestBody FeatureQueryParam param) {
        return featureService.queryList(param);
    }

    @Operation(summary = "新增 SQL 特征")
    @PostMapping("/create")
    @Log
    @Permission(sign = "feature_sql_manage_create", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.FEATURE_SQL)
    @OperationLog(type = "feature_sql_manage_create")
    public ResponseContent create(@Valid @RequestBody FeatureEntity featureEntity) {
        return featureService.create(featureEntity, false);
    }

    @Operation(summary = "更新 SQL 特征")
    @PostMapping("/update")
    @Log
    @Permission(sign = "feature_sql_manage_update", checkPermission = true, type = PermissionType.BUTTON)
    @CheckParams(type = ElementTypes.FEATURE_SQL, isUpdate = true)
    @OperationLog(type = "feature_sql_manage_update")
    public ResponseContent update(@Valid @RequestBody FeatureEntity featureEntity) {
        return featureService.update(featureEntity);
    }

    @Operation(summary = "SQL 特征详情")
    @PostMapping("/detail/{id}")
    @Log
    @Permission
    public ResponseContent detail(@PathVariable("id") Integer id) {
        return  featureService.detail(id);
    }

    @Operation(summary = "生效/失效 SQL 特征")
    @PostMapping("/valid")
    @Log
    @Permission(sign = "feature_sql_manage_valid", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "feature_sql_manage_valid")
    public ResponseContent valid(@RequestBody FeatureEntity featureEntity) {
        return featureService.updateValid(featureEntity.getId(), featureEntity.getIsValid());
    }

    @Operation(summary = "SQL 特征试算")
    @PostMapping("/trial")
    @Log
    @Permission(sign = "feature_sql_manage_trial", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "feature_sql_manage_trial")
    public ResponseContent trial(@Valid @RequestBody FeatureEntity featureEntity) {
        return featureService.trial(featureEntity);
    }

    @Operation(summary = "发布 SQL 特征")
    @PostMapping("/deploy")
    @Log
    @Permission(sign = "feature_sql_manage_deploy", checkPermission = true, type = PermissionType.BUTTON)
    @OperationLog(type = "feature_sql_manage_deploy")
    public ResponseContent deploy(@Valid @RequestBody FeatureEntity featureEntity) {
        return featureService.deploy(featureEntity);
    }

}
