package com.vgbhfive.v_rule.dto.list;

import lombok.Data;

import java.util.Date;

/**
 * @author: vgbhfive
 * @date: 2026/7/18 15:35
 */
@Data
public class ListManageListDto {

    private Integer id;

    private String lineNo;

    private String name;

    private String listType;

    private String dataSourceNo;

    private String remark;

    private Date deployAt;

    private Integer version;

    private Integer isValid;

    private Date createAt;

}
