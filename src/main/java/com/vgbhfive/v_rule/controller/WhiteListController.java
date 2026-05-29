package com.vgbhfive.v_rule.controller;

import com.vgbhfive.v_rule.common.aop.Log;
import com.vgbhfive.v_rule.common.aop.Permission;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.list.WhiteListOperateParam;
import com.vgbhfive.v_rule.dto.list.WhiteListQueryParam;
import com.vgbhfive.v_rule.service.WhiteListService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author vgbhfive
 * @Date 2026/5/28 12:01
 */
@RestController
@RequestMapping("/white")
public class WhiteListController {

    @Resource
    private WhiteListService whiteListService;

    @PostMapping("/list")
    @Log
    @Permission
    public ResponseContent queryList(@RequestBody WhiteListQueryParam param) {
        return whiteListService.queryWhiteList(param);
    }

    @PostMapping("/add")
    @Log
    @Permission
    public ResponseContent addWhite(@RequestBody WhiteListOperateParam operateParam) {
        return whiteListService.addWhite(operateParam);
    }

    @PostMapping("/valid")
    @Log
    @Permission
    public ResponseContent valid(@RequestBody WhiteListOperateParam operateParam) {
        return whiteListService.valid(operateParam);
    }

}
