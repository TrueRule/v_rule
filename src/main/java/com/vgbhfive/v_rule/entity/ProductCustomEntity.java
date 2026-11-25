package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.vgbhfive.v_rule.common.enums.PeriodType;
import com.vgbhfive.v_rule.common.enums.ValueType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * @Author vgbhfive
 * @Date 2025/11/28 11:06
 */
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@TableName("product_custom")
public class ProductCustomEntity extends BaseEntity {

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
     * 键
     */
    private String keyName;

    /**
     * 值
     */
    private String value;

    /**
     * 版本
     */
    private Integer version;

    private Integer isDelete;

}
