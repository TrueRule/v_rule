package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * @author: vgbhfive
 * @date: 2026/4/6 23:30
 */
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@TableName("data_source_function")
public class DataSourceFunctionEntity extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 数据源编码
     */
    private String dataSourceNo;

    /**
     * 数据源类型
     */
    private String type;

    /**
     * 函数名
     */
    private String func;

    /**
     * 函数参数
     */
    private String params;

    /**
     * 试算值
     */
    private String trial;

    private Integer isDelete;

}
