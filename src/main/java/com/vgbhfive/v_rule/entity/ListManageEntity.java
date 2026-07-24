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
 * @author: vgbhfive
 * @date: 2026/7/15 22:53
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@TableName("list_manage")
public class ListManageEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 业务线编码
     */
    private String lineNo;

    /**
     * 列表名称
     */
    private String name;

    /**
     * 名单列表类型
     * @see com.vgbhfive.v_rule.common.enums.ListTypeEnum
     */
    private String listType;

    /**
     * 名单主体-数据源编码
     */
    private String dataSourceNo;

    /**
     * 部署时间
     */
    private Date deployAt;

    /**
     * 备注
     */
    private String remark;

    /**
     * 版本
     */
    private Integer version;

    private Integer isValid;

    private Integer isDelete;

    private Date createAt;

    private Date updateAt;

}
