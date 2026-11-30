package com.vgbhfive.v_rule.dto.aiKey;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

/**
 * AI 密钥登录响应
 *
 * @author vgbhfive
 */
@Data
@AllArgsConstructor
public class AiKeyLoginResp {

    /**
     * 访问令牌（存储于独立的 Redis 前缀，与普通用户令牌区分）
     */
    private String token;

    /**
     * 令牌过期时间
     */
    @JsonProperty("expires_at")
    private Date expiresAt;

    /**
     * 密钥过期时间
     */
    @JsonProperty("key_expires_at")
    private Date keyExpiresAt;

}
