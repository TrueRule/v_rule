package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.vgbhfive.v_rule.common.enums.FieldType;
import lombok.*;

import jakarta.validation.constraints.NotBlank;
import java.util.Date;

/**
 * @Author vgbhfive
 * @Date 2025/11/26 12:17
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@TableName("data_source")
public class DataSourceEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 业务线编码
     */
    @NotBlank(message = "业务线标识不能为空")
    private String lineNo;

    /**
     * 数据源名称
     */
    @NotBlank(message = "数据源名称不能为空")
    private String dataSourceName;

    /**
     * 数据源编码
     */
    private String dataSourceNo;

    /**
     * 数据源分类编码
     */
    private String dataCategoryNo;

    /**
     * 字段
     */
    private String field;

    /**
     * 字段类型
     * @see FieldType
     */
    private String type;

    /**
     * 字段格式
     */
    private String format;

    /**
     * 版本
     */
    private Integer version;

    private Integer isValid;

    private Integer isDelete;

    private Date createAt;

    private Date updateAt;

    @TableField(exist = false)
    private DataSourceFunctionEntity dataSourceFunction;

}
