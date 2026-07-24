package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.operation.OperationLogQueryParam;
import com.vgbhfive.v_rule.entity.OperationLogEntity;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2026/7/20 23:31
 */
public interface OperationLogService {

    ResponseContent queryList(OperationLogQueryParam param);

    void insertLog(OperationLogEntity operationLogEntity);

}
