package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.dto.DropdownList;
import com.vgbhfive.v_rule.dto.resultAction.ReviewActionListDto;
import com.vgbhfive.v_rule.dto.resultAction.ResultActionQueryParam;
import com.vgbhfive.v_rule.entity.ResultActionEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2026/6/29 23:46
 */
@Mapper
public interface ResultActionMapper extends BaseMapper<ResultActionEntity> {

    List<ReviewActionListDto> queryList(@Param("param") ResultActionQueryParam param, @Param("start") Integer start, @Param("limit") Integer limit);

    int queryTotalCount(@Param("param") ResultActionQueryParam param);

    List<DropdownList> selectDropdownList(@Param("lineNo") String lineNo, @Param("result") String result, @Param("list") List<String> lineNoList);

}
