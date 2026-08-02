package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.list.ListManageQueryParam;
import com.vgbhfive.v_rule.entity.ListManageEntity;

/**
 * @Author vgbhfive
 * @Date 2026/5/28 12:04
 */
public interface ListManageService {

    ResponseContent queryList(ListManageQueryParam param);

    ResponseContent create(ListManageEntity entity, boolean isUpdate);

    ResponseContent update(ListManageEntity entity);

    ResponseContent updateValid(Integer id, Integer status);

}
