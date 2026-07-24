package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.dto.operation.OperationLogListDto;
import com.vgbhfive.v_rule.dto.operation.OperationLogQueryParam;
import com.vgbhfive.v_rule.entity.OperationLogEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2026/7/20 22:52
 */
@Mapper
public interface OperationLogMapper extends BaseMapper<OperationLogEntity> {

    List<OperationLogListDto> queryList(@Param("param") OperationLogQueryParam param, @Param("start") Integer start, @Param("limit") Integer limit);

    Integer queryTotalCount(@Param("param") OperationLogQueryParam param);

}
