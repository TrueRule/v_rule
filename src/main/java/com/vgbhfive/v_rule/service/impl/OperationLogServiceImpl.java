package com.vgbhfive.v_rule.service.impl;

import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.PageResponse;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.operation.OperationLogListDto;
import com.vgbhfive.v_rule.dto.operation.OperationLogQueryParam;
import com.vgbhfive.v_rule.entity.OperationLogEntity;
import com.vgbhfive.v_rule.mapper.OperationLogMapper;
import com.vgbhfive.v_rule.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author: vgbhfive
 * @date: 2026/7/20 23:31
 */
@Service
public class OperationLogServiceImpl implements OperationLogService {

    @Autowired
    private OperationLogMapper operationLogMapper;

    @Override
    public ResponseContent queryList(OperationLogQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<OperationLogListDto> operationLogListDtoList = Objects.isNull(lineList) || !lineList.isEmpty() ?
                operationLogMapper.queryList(param, start, limit) : new ArrayList<>();
        int totalCount = Objects.isNull(lineList) || !lineList.isEmpty() ?
                operationLogMapper.queryTotalCount(param) : 0;

        int totalPage = totalCount == 0 ? 0 : (totalCount - 1) / limit + 1;
        PageResponse<OperationLogListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, operationLogListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    @Async
    public void insertLog(OperationLogEntity operationLogEntity) {
        operationLogMapper.insert(operationLogEntity);
    }

}
