package com.vgbhfive.v_rule.dto.aiKey;

import lombok.Data;

/**
 * 生效/失效入参
 *
 * @author vgbhfive
 */
@Data
public class AiKeyValidParam {

    private Integer id;

    /**
     * 1-生效 0-失效
     */
    private Integer isValid;

}
