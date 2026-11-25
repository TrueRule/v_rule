package com.vgbhfive.v_rule.dto.aiKey;

import lombok.Data;

/**
 * 生成密钥入参
 *
 * @author vgbhfive
 */
@Data
public class AiKeyCreateParam {

    /**
     * 密钥明文，前端生成（vk_ 前缀）
     */
    private String keyValue;

    /**
     * 名称/备注
     */
    private String keyName;

    /**
     * 有效期枚举值：DAYS_30、DAYS_60、DAYS_90
     */
    private String validPeriod;

}
