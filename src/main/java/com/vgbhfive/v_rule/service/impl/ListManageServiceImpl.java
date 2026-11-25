package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.exception.DataBaseException;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.PageResponse;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.list.ListManageListDto;
import com.vgbhfive.v_rule.dto.list.ListManageQueryParam;
import com.vgbhfive.v_rule.entity.ListManageEntity;
import com.vgbhfive.v_rule.mapper.ListManageMapper;
import com.vgbhfive.v_rule.service.ListManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/5/28 12:04
 */
@Service
public class ListManageServiceImpl implements ListManageService {

    @Autowired
    private ListManageMapper listManageMapper;

    @Override
    public ResponseContent queryList(ListManageQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<ListManageListDto> listManageListDtoList = Objects.isNull(lineList) || !lineList.isEmpty() ?
                listManageMapper.queryList(param, start, limit) : new ArrayList<>();
        int totalCount = Objects.isNull(lineList) || !lineList.isEmpty() ?
                listManageMapper.queryTotalCount(param) : 0;

        int totalPage = totalCount == 0 ? 0 : (totalCount - 1) / limit + 1;
        PageResponse<ListManageListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, listManageListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    public ResponseContent create(ListManageEntity listManageEntity, boolean isUpdate) {
        if (isUpdate) {
            listManageEntity.setVersion(listManageEntity.getVersion() + 1);
        } else {
            listManageEntity.setVersion(1);
        }
        listManageEntity.setId(null);
        listManageEntity.setIsDelete(0);
        int insert = listManageMapper.insert(listManageEntity);
        if (insert < 1) {
            throw new DataBaseException("创建名单管理配置失败");
        }
        return ResponseContent.success(String.format("%s名单管理配置成功", isUpdate ? "修改" : "新增"));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ResponseContent update(ListManageEntity entity) {
        if (Objects.isNull(entity.getVersion())) {
            throw new ParamException("版本号不能为空");
        }
        ListManageEntity current = listManageMapper.selectById(entity.getId());
        if (Objects.isNull(current) || !Objects.equals(current.getIsDelete(), 0)) {
            throw new DataBaseException("修改名单管理配置失败");
        }
        if (!Objects.equals(current.getVersion(), entity.getVersion())) {
            throw new ParamException("数据已被修改，请刷新后重试");
        }
        ListManageEntity oldListManageEntity = new ListManageEntity();
        oldListManageEntity.setIsDelete(1);
        int update = listManageMapper.update(oldListManageEntity,
                new UpdateWrapper<ListManageEntity>().eq("id", entity.getId()).eq("is_delete", "0"));
        if (update < 1) {
            throw new DataBaseException("修改名单管理配置失败");
        }
        return this.create(entity, true);
    }

    @Override
    public ResponseContent updateValid(Integer id, Integer status) {
        if (Objects.isNull(id)) {
            throw new ParamException("无效参数");
        }
        ListManageEntity oldListManageEntity = new ListManageEntity();
        oldListManageEntity.setIsValid(status);
        int update = listManageMapper.update(oldListManageEntity,
                new UpdateWrapper<ListManageEntity>().eq("id", id).eq("is_delete", 0));
        if (update < 1) {
            throw new DataBaseException("更新名单管理状态失败");
        }
        return ResponseContent.success("更新名单管理状态成功");
    }

}
