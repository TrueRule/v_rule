package com.vgbhfive.v_rule.service.valid;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.vgbhfive.v_rule.common.aop.Valid;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.entity.ModelEntity;
import com.vgbhfive.v_rule.mapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * @author: vgbhfive
 * @date: 2026/7/31 23:39
 */
@Service
@Valid(type = ElementTypes.MODEL)
public class ModelValid implements ValidService<ModelEntity> {

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public void checkParams(ModelEntity modelEntity, boolean isUpdate) {
        List<ModelEntity> objectList = modelMapper.selectList(new QueryWrapper<ModelEntity>().
                eq("line_no", modelEntity.getLineNo()).
                eq("model_version", modelEntity.getModelVersion()).
                eq("is_delete", 0));
        if (isUpdate) {
            for (ModelEntity entity : objectList) {
                if (!modelEntity.getId().equals(entity.getId())) {
                    throw new ParamException("不允许名称相同:" + modelEntity.getModelVersion());
                }
            }
        } else {
            // 新增
            if (Objects.nonNull(objectList) && !objectList.isEmpty()) {
                throw new ParamException("不允许名称相同:" + modelEntity.getModelVersion());
            }
        }
        // 检查模型版本与模型文件名不一致
        String[] names = modelEntity.getFile().getOriginalFilename().split("\\.");
        if (!names[0].equals(modelEntity.getModelVersion())) {
            throw new ParamException("模型版本与模型文件名不一致！");
        }
    }

}
