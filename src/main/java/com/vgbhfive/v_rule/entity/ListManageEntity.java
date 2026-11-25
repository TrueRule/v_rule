package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import jakarta.validation.constraints.NotBlank;
import java.util.Date;

/**
 * @author: vgbhfive
 * @date: 2026/7/15 22:53
 */
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@TableName("list_manage")
public class ListManageEntity extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 业务线编码
     */
    private String lineNo;

    /**
     * 列表名称
     */
    @NotBlank(message = "列表名称不能为空")
    private String name;

    /**
     * 名单列表类型
     * @see com.vgbhfive.v_rule.common.enums.ListTypeEnum
     */
    @NotBlank(message = "名单列表类型不能为空")
    private String listType;

    /**
     * 名单主体-数据源编码
     */
    @NotBlank(message = "数据源编码不能为空")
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

}
