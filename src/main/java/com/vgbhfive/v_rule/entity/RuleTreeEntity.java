package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import jakarta.validation.constraints.NotBlank;
import java.util.Date;
import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2026/4/9 16:27
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@TableName("rule_tree")
public class RuleTreeEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 业务线标识
     */
    @NotBlank(message = "业务线标识不能为空")
    private String lineNo;

    /**
     * 规则树名称
     */
    @NotBlank(message = "业务线标识不能为空")
    private String ruleTreeName;

    /**
     * 规则树编码
     */
    private String ruleTreeNo;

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
    private String result;

    /**
     * 处置动作
     * @see ResultActionEntity
     */
    private String resultAction;

    private Integer version;

    /**
     * 上线部署时间
     */
    private Date deployAt;

    private Integer isValid;

    private Integer isDelete;

    private Date createAt;

    private Date updateAt;

    @TableField(exist = false)
    private List<RuleTreeDetailEntity> detailEntityList;

}
