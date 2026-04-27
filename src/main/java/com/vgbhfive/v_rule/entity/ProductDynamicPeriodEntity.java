package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

/**
 * @Author vgbhfive
 * @Date 2026/3/31 14:23
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@TableName("product_dynamic_period")
public class ProductDynamicPeriodEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String productNo;

    /**
     * 起始账期值类型
     * @see com.vgbhfive.v_rule.common.enums.ValueType
     */
    private String startPeriodType;

    /**
     * 起始账期值
     */
    private String startPeriod;

    /**
     * 截止账期值类型
     * @see com.vgbhfive.v_rule.common.enums.ValueType
     */
    private String endPeriodType;

    /**
     * 截止账期值
     */
    private String endPeriod;

    /**
     * 账期步进值类型
     * @see com.vgbhfive.v_rule.common.enums.ValueType
     */
    private String periodStepType;

    /**
     * 账期步进值
     */
    private String periodStep;

    /**
     * 账期类型
     * @see com.vgbhfive.v_rule.common.enums.PeriodType
     */
    private String periodType;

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
