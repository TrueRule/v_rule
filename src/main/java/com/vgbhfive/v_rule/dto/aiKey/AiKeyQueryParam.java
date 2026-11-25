package com.vgbhfive.v_rule.dto.aiKey;

import com.vgbhfive.v_rule.dto.PageRequest;
import lombok.Data;

/**
 * AI 密钥列表查询参数
 *
 * @author vgbhfive
 */
@Data
public class AiKeyQueryParam extends PageRequest {

    /**
     * 名称模糊筛选
     */
    private String keyName;

    /**
     * 所属人
     */
    private String createBy;

    /**
     * 1-生效 0-失效
     */
    private Integer isValid;

    /**
     * 创建人ID
     */
    private Integer createById;

}
