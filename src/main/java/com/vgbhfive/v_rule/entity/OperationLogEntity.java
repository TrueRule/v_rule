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
 * @date: 2026/7/20 22:45
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@TableName("operation_log")
public class OperationLogEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String type;

    private String request;

    private String response;

    private Long cost;

    private Integer operatorId;

    private String operatorName;

    private Date createAt;

}
