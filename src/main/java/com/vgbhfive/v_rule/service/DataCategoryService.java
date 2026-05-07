package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.datacategory.DataCategoryQueryParam;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.dto.deploy.VersionDiffDetail;
import com.vgbhfive.v_rule.entity.DataCategoryEntity;

import java.util.List;
import java.util.Set;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2025/11/26 21:32
 */
public interface DataCategoryService {

    ResponseContent queryList(DataCategoryQueryParam param);

    ResponseContent create(DataCategoryEntity dataCategoryEntity, boolean isUpdate);

    ResponseContent update(DataCategoryEntity dataCategoryEntity);

    ResponseContent updateValid(Integer id, Integer status);

    ResponseContent detail(Integer id);

    List<SceneStruct.DataCategory> queryDataCategoryByDataCategoryNos(Set<String> dataCategoryNoSet);

    List<VersionDiffDetail> queryDeployDiff(List<SceneStruct.DataCategory> dataCategoryList, List<SceneStruct.DataCategory> lastDataCategoryList) throws Exception;

    ResponseContent dropdownList(DataCategoryQueryParam param);

    ResponseContent trial(DataCategoryEntity dataCategoryEntity);

    ResponseContent localTableTables(DataCategoryQueryParam param);

    ResponseContent localTableColumns(DataCategoryQueryParam param);

}
