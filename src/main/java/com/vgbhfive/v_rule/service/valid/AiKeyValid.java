package com.vgbhfive.v_rule.service.valid;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.vgbhfive.v_rule.common.aop.Valid;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.enums.AiKeyValidPeriod;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.user.UserInfo;
import org.apache.commons.lang3.StringUtils;
import com.vgbhfive.v_rule.entity.AiKeyEntity;
import com.vgbhfive.v_rule.mapper.AiKeyMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * AI 密钥参数及业务规则校验
 *
 * @author vgbhfive
 */
@Service
@Valid(type = ElementTypes.AI_KEY)
public class AiKeyValid implements ValidService<AiKeyEntity> {

    private static final int MAX_KEY_COUNT_PER_USER = 3;

    @Autowired
    private AiKeyMapper aiKeyMapper;

    @Override
    public void checkParams(AiKeyEntity param, boolean isUpdate) {
        if (!isUpdate) {
            // 校验有效期枚举合法性，避免 service 中 getInstance 返回 null 后 NPE
            if (param.getValidPeriod() == null
                    || AiKeyValidPeriod.getInstance(param.getValidPeriod()) == null) {
                throw new ParamException("有效期不合法");
            }
            if (StringUtils.isBlank(param.getKeyValue())) {
                throw new ParamException("密钥不能为空");
            }
            Long dupCount = aiKeyMapper.selectCount(new QueryWrapper<AiKeyEntity>()
                    .eq("key_value", param.getKeyValue().trim())
                    .eq("is_delete", 0));
            if (dupCount != null && dupCount > 0) {
                throw new ParamException("密钥已存在");
            }
            UserInfo userInfo = (UserInfo) RequestHolder.get().get(Constant.USER_INFO);
            Long keyCount = aiKeyMapper.selectCount(new QueryWrapper<AiKeyEntity>()
                    .eq("create_by_id", userInfo.getId())
                    .eq("is_delete", 0));
            if (keyCount != null && keyCount >= MAX_KEY_COUNT_PER_USER) {
                throw new ParamException("每个用户最多生成 3 个密钥");
            }
        } else {
            if (param.getId() == null) {
                throw new ParamException("密钥ID不能为空");
            }
            AiKeyEntity entity = aiKeyMapper.selectById(param.getId());
            if (entity == null || Integer.valueOf(1).equals(entity.getIsDelete())) {
                throw new ParamException("密钥不存在");
            }
            // isValid 非空时仅允许 0/1，避免 null 拆箱 NPE 及非法值落库
            if (param.getIsValid() != null
                    && !Integer.valueOf(0).equals(param.getIsValid())
                    && !Integer.valueOf(1).equals(param.getIsValid())) {
                throw new ParamException("状态取值不合法");
            }
            // 仅当操作为“生效(isValid=1)”时才校验是否过期，
            // 避免已过期密钥无法被失效或删除
            if (Integer.valueOf(1).equals(param.getIsValid())
                    && (entity.getExpireAt() == null || !entity.getExpireAt().after(new Date()))) {
                throw new ParamException("密钥已过期，无法生效");
            }
        }
    }

}
