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
 * @date: 2026/6/29 22:27
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@TableName("result_action")
public class ResultActionEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 业务线编码
     */
    private String lineNo;

    /**
     * 规则结果
     * @see com.vgbhfive.v_rule.common.enums.ResultType
     */
    private String result;

    /**
     * 动作
     */
    private String action;

    /**
     * 动作描述
     */
    private String comment;

    /**
     * 优先级
     */
    private Integer priority;

    /**
     * 版本
     */
    private Integer version;

    private Integer isValid;

    private Integer isDelete;

    private Date createAt;

    private Date updateAt;

}
