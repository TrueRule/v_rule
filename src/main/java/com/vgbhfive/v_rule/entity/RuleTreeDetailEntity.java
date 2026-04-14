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
 * @Date 2026/4/9 18:09
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@TableName("rule_tree_detail")
public class RuleTreeDetailEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 规则树编码
     */
    private String ruleTreeNo;

    /**
     * 排序index
     */
    private Integer index;

    /**
     * 上一级排序index
     */
    private Integer preIndex;

    /**
     * 节点类型
     * @see com.vgbhfive.v_rule.common.enums.RuleTreeNodeType
     */
    private Integer nodeType;

    /**
     * 运算条件
     * @see com.vgbhfive.v_rule.common.enums.CombineType
     */
    private String combine;

    /**
     * 规则类型
     * @see com.vgbhfive.v_rule.common.enums.RuleType
     */
    private String ruleType;

    /**
     * 规则编码
     */
    private String ruleNo;

    private Integer isDelete;

    private Date createAt;

    private Date updateAt;

}
