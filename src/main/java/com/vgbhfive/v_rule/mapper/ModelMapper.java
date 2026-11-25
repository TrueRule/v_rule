package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.dto.model.ModelListDto;
import com.vgbhfive.v_rule.dto.model.ModelListQueryParam;
import com.vgbhfive.v_rule.entity.ModelEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2026/7/9 23:50
 */
@Mapper
public interface ModelMapper extends BaseMapper<ModelEntity> {

    List<ModelListDto> queryList(@Param("param") ModelListQueryParam param, @Param("start") Integer start, @Param("limit") Integer limit);

    Integer queryTotalCount(@Param("param") ModelListQueryParam param);

    void updateStatusTrial(@Param("status") String status, @Param("entity") ModelEntity entity);

    ModelEntity queryByLineNoAndVersionAndStatus(@Param("lineNo") String lineNo, @Param("modelVersion") String modelVersion, @Param("status") String status);

}
