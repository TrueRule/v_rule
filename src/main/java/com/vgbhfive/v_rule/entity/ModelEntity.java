package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.vgbhfive.v_rule.common.enums.ModelScoreType;
import com.vgbhfive.v_rule.common.enums.ModelStatusType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

/**
 * @author: vgbhfive
 * @date: 2026/7/9 23:42
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@TableName("model")
public class ModelEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 业务线编码
     */
    private String lineNo;

    /**
     * 模型版本
     */
    private String modelVersion;

    /**
     * 模型文件数据（二进制数据）
     */
    private byte[] model;

    /**
     * 模型名称
     */
    private String modelName;

    /**
     * 模型分值类型
     * @see ModelScoreType
     */
    private String scoreType;

    /**
     * A值
     */
    private Double scoreA;

    /**
     * B值
     */
    private Double scoreB;

    /**
     * 状态
     * @see ModelStatusType
     */
    private String status;

    /**
     * 部署时间
     */
    private Date deployAt;

    /**
     * 备注
     */
    private String remark;

    private Integer isDelete;

    private Date createAt;

    private Date updateAt;

    @TableField(exist = false)
    private MultipartFile file;

    @TableField(exist = false)
    private String reqId;

}
