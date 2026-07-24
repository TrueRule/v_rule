package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.exception.DataBaseException;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.PageResponse;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.resultAction.ResultActionQueryParam;
import com.vgbhfive.v_rule.dto.resultAction.ReviewActionListDto;
import com.vgbhfive.v_rule.entity.ResultActionEntity;
import com.vgbhfive.v_rule.mapper.ResultActionMapper;
import com.vgbhfive.v_rule.service.ResulActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * @author: vgbhfive
 * @date: 2026/6/29 23:46
 */
@Service
public class ReviewActionServiceImpl implements ResulActionService {

    @Autowired
    private ResultActionMapper resultActionMapper;

    @Override
    public ResponseContent queryList(ResultActionQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<ReviewActionListDto> reviewOperateListDtoList = Objects.isNull(lineList) || !lineList.isEmpty() ?
                resultActionMapper.queryList(param, start, limit) : new ArrayList<>();
        int totalCount = Objects.isNull(lineList) || !lineList.isEmpty() ?
                resultActionMapper.queryTotalCount(param) : 0;

        int totalPage = (totalCount - 1) / limit + 1;
        PageResponse<ReviewActionListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, reviewOperateListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    public ResponseContent create(ResultActionEntity reviewOperateEntity, boolean isUpdate) {
        Date now = new Date();
        if (isUpdate) {
            reviewOperateEntity.setVersion(reviewOperateEntity.getVersion() + 1);
        } else {
            reviewOperateEntity.setVersion(1);
            reviewOperateEntity.setCreateAt(now);
        }
        reviewOperateEntity.setId(null);
        reviewOperateEntity.setIsDelete(0);
        reviewOperateEntity.setUpdateAt(now);
        int insert = resultActionMapper.insert(reviewOperateEntity);
        if (insert < 1) {
            throw new DataBaseException("创建结果动作失败");
        }
        return ResponseContent.success(String.format("%s结果动作成功", isUpdate ? "修改" : "新增"));
    }

    @Override
    public ResponseContent update(ResultActionEntity reviewOperateEntity) {
        ResultActionEntity oldResultActionEntity = new ResultActionEntity();
        oldResultActionEntity.setIsDelete(1);
        oldResultActionEntity.setUpdateAt(new Date());
        int update = resultActionMapper.update(oldResultActionEntity,
                new UpdateWrapper<ResultActionEntity>().eq("id", reviewOperateEntity.getId()).eq("is_delete", 0));
        if (update < 1) {
            throw new DataBaseException("更新结果动作失败");
        }
        return this.create(reviewOperateEntity, true);
    }

    @Override
    public ResponseContent updateValid(Integer id, Integer status) {
        if (Objects.isNull(id)) {
            throw new ParamException("无效参数");
        }
        ResultActionEntity oldResultActionEntity = new ResultActionEntity();
        oldResultActionEntity.setIsValid(status);
        oldResultActionEntity.setUpdateAt(new Date());
        int update = resultActionMapper.update(oldResultActionEntity,
                new UpdateWrapper<ResultActionEntity>().eq("id", id));
        if (update < 1) {
            throw new DataBaseException("更新结果动作状态失败");
        }
        return ResponseContent.success();
    }

    @Override
    public ResponseContent dropdownList(ResultActionQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        return ResponseContent.success(resultActionMapper.selectDropdownList(param.getLineNo(), param.getResult(), lineList));
    }
}
