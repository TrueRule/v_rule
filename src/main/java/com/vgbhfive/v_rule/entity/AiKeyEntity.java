package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import jakarta.validation.constraints.NotBlank;
import java.util.Date;

/**
 * AI 密钥
 *
 * @author vgbhfive
 */
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@TableName("ai_key")
public class AiKeyEntity extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 密钥明文，vk_ 前缀，前端生成
     */
    @NotBlank(message = "密钥不能为空")
    private String keyValue;

    /**
     * 名称/备注
     */
    @NotBlank(message = "密钥名称不能为空")
    private String keyName;

    /**
     * 状态 1-生效 0-失效
     */
    private Integer isValid;

    /**
     * 到期时间
     */
    private Date expireAt;

    /**
     * 到期类型
     */
    @TableField(exist = false)
    private String validPeriod;

    private Integer isDelete;

}
