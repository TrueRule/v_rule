package com.vgbhfive.v_rule.service.valid;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.vgbhfive.v_rule.common.aop.Valid;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.entity.ResultActionEntity;
import com.vgbhfive.v_rule.mapper.ResultActionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * @author: vgbhfive
 * @date: 2026/7/8 23:11
 */
@Service
@Valid(type = ElementTypes.RESULT_ACTION)
public class ResultActionValid implements ValidService<ResultActionEntity> {

    @Autowired
    private ResultActionMapper resultActionMapper;

    @Override
    public void checkParams(ResultActionEntity resultActionEntity, boolean isUpdate) {
        // 同一业务线下action不能重复
        List<ResultActionEntity> objectList = resultActionMapper.selectList(new QueryWrapper<ResultActionEntity>()
                .eq("action", resultActionEntity.getAction()).eq("line_no", resultActionEntity.getLineNo()).eq("is_delete", 0));
        if (isUpdate) {
            for (ResultActionEntity entity : objectList) {
                if (!entity.getId().equals(entity.getId())) {
                    throw new ParamException("同一业务线下不允许处置动作相同:" + resultActionEntity.getAction());
                }
            }
        } else {
            // 新增
            if (Objects.nonNull(objectList) && !objectList.isEmpty()) {
                throw new ParamException("同一业务线下不允许处置动作相同:" + resultActionEntity.getAction());
            }
        }
    }

}
