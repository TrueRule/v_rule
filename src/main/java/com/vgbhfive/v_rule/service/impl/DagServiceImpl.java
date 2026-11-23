package com.vgbhfive.v_rule.service.impl;

import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.dag.DagParams;
import com.vgbhfive.v_rule.service.DagService;
import com.vgbhfive.v_rule.service.DeployService;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/4/3 10:36
 */
@Service
public class DagServiceImpl implements DagService {

    @Resource
    private DeployService deployService;

    @Override
    public ResponseContent sceneInfo(DagParams dagParams) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        if (Objects.nonNull(lineList) && !lineList.contains(dagParams.getLineNo())) {
            return ResponseContent.error("你没有此权限，请联系管理员");
        }
        return ResponseContent.success(deployService.buildSceneParams(dagParams.getSceneNo()));
    }

}
