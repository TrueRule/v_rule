package com.vgbhfive.v_rule.dto.list;

import com.vgbhfive.v_rule.dto.PageRequest;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2026/5/28 12:12
 */
@Data
public class ListManageQueryParam extends PageRequest {

    @NotBlank
    private String lineNo;

    private String name;

    private String listType;

    private String dataSourceNo;

    private Integer isValid;

    private List<String> lineNoList;

}
