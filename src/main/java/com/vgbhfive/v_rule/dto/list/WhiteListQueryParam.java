package com.vgbhfive.v_rule.dto.list;

import com.vgbhfive.v_rule.dto.PageRequest;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2026/5/28 12:06
 */
@Data
public class WhiteListQueryParam extends PageRequest {

    @NotBlank
    private String lineNo;

    private String phone;

    private Integer isValid;

    private List<String> lineNoList;

}
