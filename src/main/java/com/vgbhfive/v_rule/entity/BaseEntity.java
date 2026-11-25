package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

/**
 * 实体公共审计字段
 *
 * @author vgbhfive
 */
@Getter
@Setter
@ToString
public abstract class BaseEntity {

    /**
     * 创建人 ID
     */
    @TableField(value = "create_by_id", fill = FieldFill.INSERT, updateStrategy = FieldStrategy.NEVER)
    private Integer createById;

    /**
     * 创建人名称
     */
    @TableField(value = "create_by", fill = FieldFill.INSERT, updateStrategy = FieldStrategy.NEVER)
    private String createBy;

    /**
     * 创建时间
     */
    @TableField(value = "create_at", fill = FieldFill.INSERT, updateStrategy = FieldStrategy.NEVER)
    private Date createAt;

    /**
     * 更新人 ID
     */
    @TableField(value = "update_by_id", fill = FieldFill.INSERT_UPDATE)
    private Integer updateById;

    /**
     * 更新人名称
     */
    @TableField(value = "update_by", fill = FieldFill.INSERT_UPDATE)
    private String updateBy;

    /**
     * 更新时间
     */
    @TableField(value = "update_at", fill = FieldFill.INSERT_UPDATE)
    private Date updateAt;

}
