package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.enums.AiKeyValidPeriod;
import com.vgbhfive.v_rule.common.exception.DataBaseException;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.common.utils.AiKeyUtil;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.PageResponse;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.aiKey.AiKeyListDto;
import com.vgbhfive.v_rule.dto.aiKey.AiKeyQueryParam;
import com.vgbhfive.v_rule.dto.user.UserInfo;
import com.vgbhfive.v_rule.entity.AiKeyEntity;
import com.vgbhfive.v_rule.mapper.AiKeyMapper;
import com.vgbhfive.v_rule.service.AiKeyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * @author vgbhfive
 */
@Service
public class AiKeyServiceImpl implements AiKeyService {

    @Autowired
    private AiKeyMapper aiKeyMapper;

    @Override
    public ResponseContent list(AiKeyQueryParam param) {
        UserInfo userInfo = (UserInfo) RequestHolder.get().get(Constant.USER_INFO);
        param.setCreateById(userInfo.getId());
        return buildPage(param);
    }

    @Override
    public ResponseContent listAll(AiKeyQueryParam param) {
        param.setCreateById(null);
        return buildPage(param);
    }

    private ResponseContent buildPage(AiKeyQueryParam param) {
        if (param.getCurrPage() == null || param.getCurrPage() < 1) {
            param.setCurrPage(1);
        }
        if (param.getLimit() == null || param.getLimit() < 1) {
            param.setLimit(10);
        }
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<AiKeyListDto> dataList = aiKeyMapper.queryList(param, start, limit);
        if (dataList == null) {
            dataList = new ArrayList<>();
        }
        Date now = new Date();
        for (AiKeyListDto item : dataList) {
            item.setExpired(item.getExpireAt() == null || !item.getExpireAt().after(now));
            // 列表不返回密钥明文
            item.setKeyValue("***");
        }
        int totalCount = aiKeyMapper.queryTotalCount(param);
        int totalPage = totalCount == 0 ? 0 : (totalCount - 1) / limit + 1;
        PageResponse<AiKeyListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, dataList);
        return ResponseContent.success(result);
    }

    @Override
    public ResponseContent create(AiKeyEntity param) {
        AiKeyValidPeriod validPeriod = AiKeyValidPeriod.getInstance(param.getValidPeriod());
        Date now = new Date();
        String keyValue = AiKeyUtil.generate();
        AiKeyEntity entity = new AiKeyEntity();
        entity.setId(null);
        entity.setKeyValue(keyValue);
        entity.setKeyName(param.getKeyName());
        entity.setIsValid(1);
        entity.setExpireAt(addDays(now, validPeriod.getValue()));
        entity.setIsDelete(0);
        int insert = aiKeyMapper.insert(entity);
        if (insert < 1) {
            throw new DataBaseException("生成密钥失败");
        }
        return ResponseContent.success(keyValue);
    }

    private Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_YEAR, days);
        return calendar.getTime();
    }

    @Override
    public ResponseContent valid(AiKeyEntity param, boolean checkOwner) {
        if (param.getIsValid() == null) {
            throw new ParamException("状态不能为空");
        }
        AiKeyEntity update = new AiKeyEntity();
        update.setIsValid(param.getIsValid());
        UpdateWrapper<AiKeyEntity> wrapper = new UpdateWrapper<AiKeyEntity>()
                .eq("id", param.getId())
                .eq("is_delete", 0);
        appendOwnerCondition(wrapper, checkOwner);
        int rows = aiKeyMapper.update(update, wrapper);
        if (rows < 1) {
            throw new DataBaseException("操作失败");
        }
        return ResponseContent.success("操作成功");
    }

    @Override
    public ResponseContent delete(AiKeyEntity param, boolean checkOwner) {
        AiKeyEntity update = new AiKeyEntity();
        update.setIsDelete(1);
        UpdateWrapper<AiKeyEntity> wrapper = new UpdateWrapper<AiKeyEntity>()
                .eq("id", param.getId())
                .eq("is_delete", 0);
        appendOwnerCondition(wrapper, checkOwner);
        int rows = aiKeyMapper.update(update, wrapper);
        if (rows < 1) {
            throw new DataBaseException("删除失败");
        }
        return ResponseContent.success("删除成功");
    }

    /**
     * 非管理员且要求校验归属时，仅允许操作本人创建的密钥，防止越权（IDOR）
     */
    private void appendOwnerCondition(UpdateWrapper<AiKeyEntity> wrapper, boolean checkOwner) {
        if (!checkOwner) {
            return;
        }
        UserInfo userInfo = (UserInfo) RequestHolder.get().get(Constant.USER_INFO);
        if (userInfo == null || userInfo.isAdmin()) {
            return;
        }
        wrapper.eq("create_by_id", userInfo.getId());
    }

}
