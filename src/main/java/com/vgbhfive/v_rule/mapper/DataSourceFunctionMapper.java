package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.entity.DataSourceFunctionEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2026/4/6 23:38
 */
@Mapper
public interface DataSourceFunctionMapper extends BaseMapper<DataSourceFunctionEntity> {

    DataSourceFunctionEntity selectByDataSourceNo(@Param("dataSourceNo") String dataSourceNo);

    SceneStruct.DataSourceFunction selectDataSourceFuncByDataSourceNo(@Param("dataSourceNo") String dataSourceNo);

}
