package com.vgbhfive.v_rule.service.impl;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.utils.HttpUtil;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.list.BlackListQueryParam;
import com.vgbhfive.v_rule.entity.LineEntity;
import com.vgbhfive.v_rule.mapper.LineMapper;
import com.vgbhfive.v_rule.service.BlackListService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/5/28 12:04
 */
@Service
public class BlackListServiceImpl implements BlackListService {

    @Autowired
    private Gson gson;
    @Autowired
    private HttpUtil httpUtil;
    @Autowired
    private LineMapper lineMapper;

    @Override
    public ResponseContent queryList(BlackListQueryParam param) {
        LineEntity line = lineMapper.selectByLineNo(param.getLineNo());
        if (Objects.isNull(line) || StringUtils.isBlank(line.getGatewayUrl())) {
            return ResponseContent.success("配置信息有误，请稍后重试");
        }

        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        String url = line.getGatewayUrl() + "/black/query";
        String resp = httpUtil.post(url, gson.toJson(param));
        return gson.fromJson(resp, ResponseContent.class);
    }

}
