package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.resultAction.ResultActionQueryParam;
import com.vgbhfive.v_rule.entity.ResultActionEntity;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2026/6/29 22:25
 */
public interface ResulActionService {

    ResponseContent queryList(ResultActionQueryParam param);

    ResponseContent create(ResultActionEntity reviewOperateEntity, boolean isUpdate);

    ResponseContent update(ResultActionEntity reviewOperateEntity);

    ResponseContent updateValid(Integer id, Integer status);

    ResponseContent dropdownList(ResultActionQueryParam param);

}
