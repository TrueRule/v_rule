package com.vgbhfive.v_rule.dto.aiKey;

import lombok.Data;

import java.util.Date;

/**
 * AI 密钥列表/详情返回
 *
 * @author vgbhfive
 */
@Data
public class AiKeyListDto {

    private Integer id;

    /**
     * 密钥明文
     */
    private String keyValue;

    /**
     * 名称/备注
     */
    private String keyName;

    /**
     * 1-生效 0-失效
     */
    private Integer isValid;

    /**
     * 到期时间
     */
    private Date expireAt;

    /**
     * 是否已过期
     */
    private Boolean expired;

    private Integer createById;

    private String createBy;

    private Date createAt;

}
