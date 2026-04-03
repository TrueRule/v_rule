package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.util.Date;

/**
 * @Author vgbhfive
 * @Date 2026/3/31 14:23
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@TableName("product_dynamic_limit")
public class ProductDynamicLimitEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String productNo;

    /**
     * 起始额度值类型
     * @see com.vgbhfive.v_rule.common.enums.ValueType
     */
    private String startLimitType;

    /**
     * 起始额度值
     */
    private String startLimit;

    /**
     * 截止额度值类型
     * @see com.vgbhfive.v_rule.common.enums.ValueType
     */
    private String endLimitType;

    /**
     * 截止额度值
     */
    private String endLimit;

    /**
     * 额度步进值类型
     * @see com.vgbhfive.v_rule.common.enums.ValueType
     */
    private String limitStepType;

    /**
     * 额度步进值
     */
    private String limitStep;

    private Integer version;

    private Integer isDelete;

    private Date createAt;

    private Date updateAt;

    @TableField(exist = false)
    private String lineNo;

    @TableField(exist = false)
    private String productName;

    @TableField(exist = false)
    private String remark;

    @TableField(exist = false)
    private Integer isValid;

}
