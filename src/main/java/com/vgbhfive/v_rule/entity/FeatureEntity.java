package com.vgbhfive.v_rule.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * @author: vgbhfive
 * @date: 2026/8/3 20:28
 */
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@TableName("feature")
public class FeatureEntity extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 业务线编码
     */
    private String lineNo;

    /**
     * 特征字段
     */
    private String featureKey;

    /**
     * 特征名称
     */
    private String featureName;

    /**
     * 特征类型
     * @see com.vgbhfive.v_rule.common.enums.FeatureTypeEnum
     */
    private String featureType;

    /**
     * sql
     */
    private String sqlContext;

    /**
     * python代码
     */
    private String pythonContext;

    /**
     * 超时时间
     */
    private Integer timeout;

    /**
     * 备注
     */
    private String remark;

    /**
     * 状态
     * @see com.vgbhfive.v_rule.common.enums.ThirdStatusType
     */
    private String status;

    private Integer version;

    private Integer isValid;

    private Integer isDelete;

    @TableField(exist = false)
    private List<FeatureDetailEntity> detailEntityList;

}
