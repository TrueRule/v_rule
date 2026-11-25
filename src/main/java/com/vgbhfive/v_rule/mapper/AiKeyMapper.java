package com.vgbhfive.v_rule.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.dto.aiKey.AiKeyListDto;
import com.vgbhfive.v_rule.dto.aiKey.AiKeyQueryParam;
import com.vgbhfive.v_rule.entity.AiKeyEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author vgbhfive
 */
@Mapper
public interface AiKeyMapper extends BaseMapper<AiKeyEntity> {

    List<AiKeyListDto> queryList(@Param("param") AiKeyQueryParam param,
                                 @Param("start") Integer start,
                                 @Param("limit") Integer limit);

    Integer queryTotalCount(@Param("param") AiKeyQueryParam param);

}
