package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.dto.list.ListManageListDto;
import com.vgbhfive.v_rule.dto.list.ListManageQueryParam;
import com.vgbhfive.v_rule.entity.ListManageEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author: vgbhfive
 * @date: 2026/7/18 15:33
 */
@Mapper
public interface ListManageMapper extends BaseMapper<ListManageEntity> {

    List<ListManageListDto> queryList(@Param("param") ListManageQueryParam param, @Param("start") Integer start, @Param("limit") Integer limit);

    Integer queryTotalCount(@Param("param") ListManageQueryParam param);

}
