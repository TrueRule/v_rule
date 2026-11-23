package com.vgbhfive.v_rule.controller;

import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.common.enums.PermissionType;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.dag.DagParams;
import com.vgbhfive.v_rule.service.DagService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

/**
 * @Author vgbhfive
 * @Date 2026/4/3 10:29
 */
@RestController
@RequestMapping("/dag")
public class DagController {

    @Resource
    private DagService dagService;

    @PostMapping("/info")
    @Log
    @Permission(sign = "dag_info", checkPermission = true, type = PermissionType.BUTTON)
    public ResponseContent getSceneInfo(@RequestBody DagParams dagParams) {
        return dagService.sceneInfo(dagParams);
    }

}
