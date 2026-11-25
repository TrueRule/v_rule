package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.vgbhfive.v_rule.common.enums.InterestUnitType;
import com.vgbhfive.v_rule.common.enums.ValueType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * @projectName: v_rule
 * @author: vgbhfive
 * @date: 2025/11/27 22:59
 */
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@TableName("product_interest")
public class ProductInterestEntity extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 产品编码
     */
    private String productNo;

    /**
     * 值类型
     * @see ValueType
     */
    private String valueType;

    /**
     * 值
     */
    private String value;

    /**
     * 单位
     * @see InterestUnitType
     */
    private String unit;

    /**
     * 版本
     */
    private Integer version;

    private Integer isDelete;

    @TableField(exist = false)
    private String lineNo;

    @TableField(exist = false)
    private String productName;

    @TableField(exist = false)
    private String type;

    @TableField(exist = false)
    private String remark;

    @TableField(exist = false)
    private Integer isValid;

}
