package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.entity.DataCategoryDetailCalcEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2026/4/8 20:16
 */
@Mapper
public interface DataCategoryDetailCalcMapper extends BaseMapper<DataCategoryDetailCalcEntity> {

    Integer batchInsertDetails(@Param("list") List<DataCategoryDetailCalcEntity> detailCalcEntityList);

    List<SceneStruct.DataCategoryCalcDetail> queryCalcListByDataCategoryNo(@Param("no") String no);

    List<DataCategoryDetailCalcEntity> selectListByDataCategoryNo(@Param("dataCategoryNo") String dataCategoryNo);

}
