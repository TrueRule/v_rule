package com.vgbhfive.v_rule.service.valid;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.vgbhfive.v_rule.common.aop.Valid;
import com.vgbhfive.v_rule.common.enums.CategoryType;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.enums.ThirdStatusType;
import com.vgbhfive.v_rule.common.enums.ValueType;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.entity.DataCategoryDetailEntity;
import com.vgbhfive.v_rule.entity.DataCategoryEntity;
import com.vgbhfive.v_rule.entity.DataSourceEntity;
import com.vgbhfive.v_rule.entity.ModelEntity;
import com.vgbhfive.v_rule.mapper.DataCategoryMapper;
import com.vgbhfive.v_rule.mapper.DataSourceMapper;
import com.vgbhfive.v_rule.mapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2026/2/6 12:17
 */
@Service
@Valid(type = ElementTypes.DATA_CATEGORY)
public class DataCategoryValid implements ValidService<com.vgbhfive.v_rule.entity.DataCategoryEntity> {

    @Autowired
    private DataCategoryMapper dataCategoryMapper;
    @Autowired
    private DataSourceMapper dataSourceMapper;
    @Autowired
    private ModelMapper  modelMapper;

    @Override
    public void checkParams(DataCategoryEntity dataCategoryEntity, boolean isUpdate) {
        List<DataCategoryEntity> objectList = dataCategoryMapper.selectList(new QueryWrapper<DataCategoryEntity>().
                eq("data_category_name", dataCategoryEntity.getDataCategoryName()).
                eq("line_no", dataCategoryEntity.getLineNo()).
                eq("is_delete", 0));
        if (isUpdate) {
            for (DataCategoryEntity entity : objectList) {
                if (!dataCategoryEntity.getId().equals(entity.getId())) {
                    throw new ParamException("同一业务线下不允许名称相同:" + dataCategoryEntity.getDataCategoryName());
                }
            }
        } else {
            // 新增
            if (Objects.nonNull(objectList) && !objectList.isEmpty()) {
                throw new ParamException("同一业务线下不允许名称相同:" + dataCategoryEntity.getDataCategoryName());
            }
        }

        // 一级来源与二级来源不能包含 [-]
        if (dataCategoryEntity.getSourceFrom().contains("-") || dataCategoryEntity.getSourceType().contains("-")) {
            throw new ParamException("来源中存在非法字符:" + (dataCategoryEntity.getSourceFrom().contains("-") ?
                    dataCategoryEntity.getSourceFrom() : dataCategoryEntity.getSourceType()));
        }

        // Python 数据源分类一级来源必须为【python】
        if (dataCategoryEntity.getCategoryType().equals(CategoryType.PYTHON.getType())) {
            if (!dataCategoryEntity.getSourceFrom().equals(CategoryType.PYTHON.getKey())) {
                throw new ParamException("Python 数据源分类一级来源必须为【python】" + dataCategoryEntity.getSourceFrom());
            }
            dataCategoryEntity.getDetailList().forEach(detail -> {
                if (detail.getValue().length() >= 512) {
                    if (detail.getKey().equals("code")) {
                        throw new ParamException("Python 代码长度最大限制512");
                    } else {
                        throw new ParamException("字段值超出上限！");
                    }
                }
            });
        }

        // HTTP 数据源分类一级来源必须为【http】
        if (dataCategoryEntity.getCategoryType().equals(CategoryType.HTTP.getType()) &&
                !dataCategoryEntity.getSourceFrom().equals(CategoryType.HTTP.getKey())) {
            throw new ParamException("HTTP 数据源分类一级来源必须为【http】" + dataCategoryEntity.getSourceFrom());
        }

        // 评分卡数据源分类一级来源必须为【scoreCard】
        if (dataCategoryEntity.getCategoryType().equals(CategoryType.SCORECARD.getType()) &&
                !dataCategoryEntity.getSourceFrom().equals(CategoryType.SCORECARD.getKey())) {
            throw new ParamException("评分卡数据源分类一级来源必须为【scoreCard】" + dataCategoryEntity.getSourceFrom());
        }

        // 本地表数据源分类一级来源必须为【localTable】
        if (dataCategoryEntity.getCategoryType().equals(CategoryType.LOCAL_TABLE.getType()) &&
                !dataCategoryEntity.getSourceFrom().equals(CategoryType.LOCAL_TABLE.getKey())) {
            throw new ParamException("本地表数据源分类一级来源必须为【localTable】" + dataCategoryEntity.getSourceFrom());
        }

        // 模型数据源分类一级来源必须为【model】
        if (dataCategoryEntity.getCategoryType().equals(CategoryType.MODEL.getType()) &&
                !dataCategoryEntity.getSourceFrom().equals(CategoryType.MODEL.getKey())) {
            throw new ParamException("模型数据源分类一级来源必须为【model】" + dataCategoryEntity.getSourceFrom());
        }
        if (dataCategoryEntity.getCategoryType().equals(CategoryType.MODEL.getType())) {
            // 检查模型数据源分类的二级来源是否存在且已上线
            ModelEntity modelEntity = modelMapper.queryByLineNoAndVersionAndStatus(
                    dataCategoryEntity.getLineNo(), dataCategoryEntity.getSourceType(), ThirdStatusType.SUCCESS.getType());
            if (Objects.isNull(modelEntity)) {
                throw new ParamException("模型数据源分类依赖的模型不存在" + dataCategoryEntity.getSourceType());
            }
        }

        // 循环依赖
        if (checkCircleDependency(dataCategoryEntity, isUpdate)) {
            throw new ParamException("当前数据源分类依赖的数据源中存在循环依赖，请仔细检查！");
        }
    }

    /**
     * 检查数据源分类依赖的数据源是否存在循环依赖
     * @param entity 数据源分类
     * @param isUpdate 是否更新操作
     * @return
     */
    private boolean checkCircleDependency(DataCategoryEntity entity, boolean isUpdate) {
        if (Objects.isNull(entity) || Objects.isNull(entity.getDetailList()) || entity.getDetailList().isEmpty()) {
            return false;
        }

        Set<String> visited = new HashSet<>(); // 已访问的 dataSourceNo 集合
        Set<String> globalVisited = new HashSet<>(); // 全局已访问的 dataSourceNo 集合
        if (isUpdate) {
            // 更新时将当前数据源分类下属的数据源编码加入visited 中，避免自身循环依赖
            List<DataSourceEntity> dataSourceEntityList = dataSourceMapper.queryDataSourceListByCategoryNo(entity.getDataCategoryNo());
            dataSourceEntityList.forEach(dataSourceEntity -> {
                visited.add(dataSourceEntity.getDataSourceNo());
            });
        }
        for (DataCategoryDetailEntity detailEntity : entity.getDetailList()) {
            if (ValueType.DATASOURCE.getType().equals(detailEntity.getValueType())) {
                if (dfsCheck(detailEntity.getValue(), visited, globalVisited)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 深度优先搜索检测环
     * @param dataSourceNo 数据源编码
     * @param visited 已访问的 dataSourceNo 集合
     * @param globalVisited 全局已访问的 dataSourceNo 集合
     * @return
     */
    private boolean dfsCheck(String dataSourceNo, Set<String> visited, Set<String> globalVisited) {
        if (Objects.isNull(dataSourceNo)) {
            return false;
        }

        // 1. 检查当前路径中是否存在循环依赖
        if (visited.contains(dataSourceNo)) {
            return true;
        }
        // 2. 全局无循环依赖
        if (globalVisited.contains(dataSourceNo)) {
            return false;
        }
        visited.add(dataSourceNo); // 标记

        // 3. 根据dataSourceNo 反查其对应的DataCategoryEntity
        DataCategoryEntity entity = dataCategoryMapper.queryEntityByDataSourceNo(dataSourceNo);
        if (Objects.nonNull(entity.getDetailList())) {
            for (DataCategoryDetailEntity detailEntity : entity.getDetailList()) {
                if (ValueType.DATASOURCE.getType().equals(detailEntity.getValueType())) {
                    if (dfsCheck(detailEntity.getValue(), visited, globalVisited)) {
                        return true;
                    }
                }
            }
        }

        visited.remove(dataSourceNo); // 回溯
        globalVisited.add(dataSourceNo); // 全局标记
        return false;
    }

}
