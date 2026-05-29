package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.list.BlackListQueryParam;

/**
 * @Author vgbhfive
 * @Date 2026/5/28 12:04
 */
public interface BlackListService {

    ResponseContent queryList(BlackListQueryParam param);

}
