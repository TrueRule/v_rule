package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.google.gson.Gson;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.enums.ListOperateTypeEnum;
import com.vgbhfive.v_rule.common.utils.HttpUtil;
import com.vgbhfive.v_rule.common.utils.NoticeUtil;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.list.WhiteListOperateParam;
import com.vgbhfive.v_rule.dto.list.WhiteListQueryParam;
import com.vgbhfive.v_rule.entity.LineEntity;
import com.vgbhfive.v_rule.mapper.LineMapper;
import com.vgbhfive.v_rule.service.WhiteListService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/5/28 12:04
 */
@Service
public class WhiteListServiceImpl implements WhiteListService {

    private static Logger logger = LoggerFactory.getLogger(WhiteListServiceImpl.class);

    private static final String noticeTitle = "白名单操作";

    @Autowired
    private Gson gson;
    @Autowired
    private HttpUtil httpUtil;
    @Autowired
    private LineMapper lineMapper;

    @Override
    public ResponseContent queryWhiteList(WhiteListQueryParam param) {
        LineEntity line = lineMapper.selectByLineNo(param.getLineNo());
        if (Objects.isNull(line) || StringUtils.isBlank(line.getGatewayUrl())) {
            return ResponseContent.success("配置信息有误，请稍后重试");
        }

        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        String url = line.getGatewayUrl() + "/white/query";
        String resp = httpUtil.post(url, gson.toJson(param));
        return gson.fromJson(resp, ResponseContent.class);
    }

    @Override
    public ResponseContent addWhite(WhiteListOperateParam operateParam) {
        LineEntity line = lineMapper.selectByLineNo(operateParam.getLineNo());
        if (Objects.isNull(line) ||
                StringUtils.isBlank(line.getGatewayUrl()) ||
                StringUtils.isBlank(line.getWebhookUrl()) ||
                !ListOperateTypeEnum.ADD.getType().equals(operateParam.getOperateType())) {
            return ResponseContent.success("配置信息有误，请稍后重试");
        }

        String url = line.getGatewayUrl() + "/white/add";
        String resp = httpUtil.post(url, gson.toJson(operateParam));
        NoticeUtil.sendNotice(line.getWebhookUrl(), noticeTitle, operateParam.getPhone(), ListOperateTypeEnum.getByType(operateParam.getOperateType()).getDesc());
        return gson.fromJson(resp, ResponseContent.class);
    }

    @Override
    public ResponseContent valid(WhiteListOperateParam operateParam) {
        LineEntity line = lineMapper.selectByLineNo(operateParam.getLineNo());
        if (Objects.isNull(line) ||
                StringUtils.isBlank(line.getGatewayUrl()) ||
                StringUtils.isBlank(line.getWebhookUrl())) {
            return ResponseContent.success("配置信息有误，请稍后重试");
        }

        String url = line.getGatewayUrl() + "/white/valid";
        String resp = httpUtil.post(url, gson.toJson(operateParam));
        NoticeUtil.sendNotice(line.getWebhookUrl(), noticeTitle, operateParam.getPhone(), ListOperateTypeEnum.getByType(operateParam.getOperateType()).getDesc());
        return gson.fromJson(resp, ResponseContent.class);
    }

}
