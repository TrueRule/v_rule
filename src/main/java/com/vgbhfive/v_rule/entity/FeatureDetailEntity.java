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
 * @date: 2026/8/3 21:14
 */
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@TableName("feature_detail")
public class FeatureDetailEntity extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 特征key
     */
    private String featureKey;

    /**
     * 参数名
     */
    private String param;

    /**
     * 值类型
     */
    private String valueType;

    /**
     * 值
     */
    private String value;

    /**
     * 试算值
     */
    private String trialValue;

    private Integer isDelete;

}
