package com.vgbhfive.v_rule.controller;

import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.list.BlackListQueryParam;
import com.vgbhfive.v_rule.service.BlackListService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author vgbhfive
 * @Date 2026/5/28 12:02
 */
@RestController
@RequestMapping("/black")
public class BlackListController {

    @Resource
    private BlackListService blackListService;

    @PostMapping("/list")
    @Log
    @Permission
    public ResponseContent queryList(@RequestBody BlackListQueryParam param) {
        return blackListService.queryList(param);
    }

}
