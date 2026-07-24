package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.model.ModelListQueryParam;
import com.vgbhfive.v_rule.entity.ModelEntity;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2026/7/10 0:25
 */
public interface ModelService {

    ResponseContent queryList(ModelListQueryParam param);

    ResponseContent create(ModelEntity modelEntity, Boolean isUpdate);

    ResponseContent update(ModelEntity modelEntity);

    ResponseContent info(ModelEntity modelEntity);

    /**
     * 模型试算
     * @param modelEntity
     * @return
     */
    ResponseContent trial(ModelEntity modelEntity);

    /**
     * 模型部署上线
     * @param modelEntity
     * @return
     */
    ResponseContent deploy(ModelEntity modelEntity);

}
