package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.exception.DataBaseException;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.common.utils.CompareUtil;
import com.vgbhfive.v_rule.common.utils.NoGenerateUtil;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.PageResponse;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.datasource.DataSourceListDto;
import com.vgbhfive.v_rule.dto.datasource.DataSourceQueryParam;
import com.vgbhfive.v_rule.dto.deploy.DetailCompareResult;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.dto.deploy.VersionDiffDetail;
import com.vgbhfive.v_rule.entity.DataSourceEntity;
import com.vgbhfive.v_rule.entity.DataSourceFunctionEntity;
import com.vgbhfive.v_rule.mapper.DataSourceFunctionMapper;
import com.vgbhfive.v_rule.mapper.DataSourceMapper;
import com.vgbhfive.v_rule.service.DataSourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2025/11/26 15:40
 */
@Service
public class DataSourceServiceImpl implements DataSourceService {

    @Autowired
    private DataSourceMapper dataSourceMapper;
    @Autowired
    private DataSourceFunctionMapper dataSourceFunctionMapper;
    @Resource
    private NoGenerateUtil noGenerateUtil;

    @Override
    public ResponseContent queryList(DataSourceQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<DataSourceListDto> lineListDtoList = Objects.isNull(lineList) || !lineList.isEmpty() ?
                dataSourceMapper.queryList(param, start, limit) : new ArrayList<>();
        int totalCount = Objects.isNull(lineList) || !lineList.isEmpty() ?
                dataSourceMapper.queryTotalCount(param) : 0;

        int totalPage = (totalCount - 1) / limit + 1;
        PageResponse<DataSourceListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, lineListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    public ResponseContent create(DataSourceEntity dataSourceEntity, boolean isUpdate) {
        Date now = new Date();
        if (isUpdate) {
            dataSourceEntity.setVersion(dataSourceEntity.getVersion() + 1);
        } else {
            dataSourceEntity.setDataSourceNo(noGenerateUtil.generateNo(Constant.NO_SJY));
            dataSourceEntity.setVersion(1);
            dataSourceEntity.setCreateAt(now);
        }
        dataSourceEntity.setId(null);
        dataSourceEntity.setIsDelete(0);
        dataSourceEntity.setUpdateAt(now);

        if (Objects.nonNull(dataSourceEntity.getDataSourceFunction())) {
            buildDataSourceFunctionEntity(dataSourceEntity);
            int insertFunc = dataSourceFunctionMapper.insert(dataSourceEntity.getDataSourceFunction());
            if (insertFunc < 1) {
                throw new DataBaseException("创建数据源失败");
            }
        }
        int insert = dataSourceMapper.insert(dataSourceEntity);
        if (insert < 1) {
            throw new DataBaseException("创建数据源失败");
        }
        return ResponseContent.success(String.format("%s数据源成功", isUpdate ? "修改" : "新增"));
    }

    @Override
    public ResponseContent update(DataSourceEntity dataSourceEntity) {
        DataSourceFunctionEntity oldDataSourceFunctionEntity = new DataSourceFunctionEntity();
        oldDataSourceFunctionEntity.setIsDelete(1);
        dataSourceFunctionMapper.update(oldDataSourceFunctionEntity,
                new UpdateWrapper<DataSourceFunctionEntity>().eq("data_source_no", dataSourceEntity.getDataSourceNo()).eq("is_delete", 0));
        DataSourceEntity oldDataSourceEntity = new DataSourceEntity();
        oldDataSourceEntity.setIsDelete(1);
        oldDataSourceEntity.setUpdateAt(new Date());
        int update = dataSourceMapper.update(oldDataSourceEntity,
                new UpdateWrapper<DataSourceEntity>().eq("id", dataSourceEntity.getId()).eq("is_delete", 0));
        if (update < 1) {
            throw new DataBaseException("更新数据源失败");
        }
        return this.create(dataSourceEntity, true);
    }

    private void buildDataSourceFunctionEntity(DataSourceEntity dataSourceEntity) {
        dataSourceEntity.getDataSourceFunction().setDataSourceNo(dataSourceEntity.getDataSourceNo());
        dataSourceEntity.getDataSourceFunction().setIsDelete(0);
    }

    @Override
    public ResponseContent detail(Integer id) {
        DataSourceEntity entity = dataSourceMapper.selectById(id);
        entity.setDataSourceFunction(dataSourceFunctionMapper.selectByDataSourceNo(entity.getDataSourceNo()));
        return ResponseContent.success(entity);
    }

    @Override
    public ResponseContent updateValid(Integer id, Integer status) {
        if (Objects.isNull(id)) {
            throw new ParamException("无效参数");
        }
        DataSourceEntity oldDataSourceEntity = new DataSourceEntity();
        oldDataSourceEntity.setIsValid(status);
        oldDataSourceEntity.setUpdateAt(new Date());
        int update = dataSourceMapper.update(oldDataSourceEntity,
                new UpdateWrapper<DataSourceEntity>().eq("id", id));
        if (update < 1) {
            throw new DataBaseException("更新数据源状态失败");
        }
        return ResponseContent.success("更新数据源状态成功");
    }

    @Override
    public List<SceneStruct.DataSource> queryDataSourceByDataSourceNos(Set<String> dataSourceNoSet) {
        if (dataSourceNoSet.isEmpty()) {
            return new ArrayList<>();
        }
        List<SceneStruct.DataSource> dataSourceList = dataSourceMapper.queryDataSourceByDataSourceNos(dataSourceNoSet);
        dataSourceList.forEach(dataSourceEntity -> {
           dataSourceEntity.setFunction(dataSourceFunctionMapper.selectDataSourceFuncByDataSourceNo(dataSourceEntity.getNo()));
        });
        return dataSourceList;
    }

    @Override
    public List<VersionDiffDetail> queryDeployDiff(List<SceneStruct.DataSource> dataSourceList, List<SceneStruct.DataSource> lastDataSourceList) throws Exception {
        List<VersionDiffDetail> versionDiffDetailList = new ArrayList<>();
        Map<String, SceneStruct.DataSource> lastDataSourceMap = new HashMap<>();
        lastDataSourceList.forEach(lastDataSource -> lastDataSourceMap.put(lastDataSource.getNo(), lastDataSource));

        List<String> ignoreList = new ArrayList<>();
        ignoreList.add("version");
        ignoreList.add("isValid");
        for (SceneStruct.DataSource dataSource : dataSourceList) {
            List<DetailCompareResult> detailCompareResultList;
            if (lastDataSourceMap.containsKey(dataSource.getNo())) {
                SceneStruct.DataSource lastDataSource = lastDataSourceMap.get(dataSource.getNo());
                detailCompareResultList = CompareUtil.compare(lastDataSource, dataSource, ignoreList);
                lastDataSourceList.remove(lastDataSource);
            } else {
                detailCompareResultList = CompareUtil.compare(null, dataSource, null);
            }
            if (!detailCompareResultList.isEmpty()) {
                versionDiffDetailList.add(new VersionDiffDetail(dataSource.getNo(), dataSource.getName(), detailCompareResultList));
            }
        }

        for (SceneStruct.DataSource lastDataSource : lastDataSourceList) {
            List<DetailCompareResult> detailCompareResultList = CompareUtil.compare(lastDataSource, null, null);
            versionDiffDetailList.add(new VersionDiffDetail(lastDataSource.getNo(), lastDataSource.getName(), detailCompareResultList));
        }
        return versionDiffDetailList;
    }

    @Override
    public ResponseContent dropdownList(DataSourceQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        return ResponseContent.success(dataSourceMapper.selectDropdownList(param.getLineNo(), lineList));
    }

}
