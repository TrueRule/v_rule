package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.list.WhiteListOperateParam;
import com.vgbhfive.v_rule.dto.list.WhiteListQueryParam;

/**
 * @Author vgbhfive
 * @Date 2026/5/28 12:04
 */
public interface WhiteListService {

    ResponseContent queryWhiteList(WhiteListQueryParam param);

    ResponseContent addWhite(WhiteListOperateParam operateParam);

    ResponseContent valid(WhiteListOperateParam operateParam);

}
