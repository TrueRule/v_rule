package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

/**
 * @Author vgbhfive
 * @Date 2026/4/8 20:13
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@TableName("data_category_detail_calc")
public class DataCategoryDetailCalcEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 数据源分类编码
     */
    private String dataCategoryNo;

    /**
     * 值类型
     * @see com.vgbhfive.v_rule.common.enums.ValueType
     */
    private String valueType;

    /**
     * 值
     */
    private String value;

    /**
     * 条件
     */
    private String cond;

    /**
     * 阈值
     */
    private String threshold;

    /**
     * 结果
     */
    private String res;

    /**
     * 优先级
     */
    private Integer priority;

    private Integer version;

    private Integer isDelete;

    private Date createAt;

    private Date updateAt;

}
