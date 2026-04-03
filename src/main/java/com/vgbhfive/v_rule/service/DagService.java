package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.dag.DagParams;

/**
 * @Author vgbhfive
 * @Date 2026/4/3 10:36
 */
public interface DagService {

    ResponseContent sceneInfo(DagParams dagParams);

}
