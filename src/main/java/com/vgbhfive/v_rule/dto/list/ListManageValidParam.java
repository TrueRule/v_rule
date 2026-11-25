package com.vgbhfive.v_rule.dto.list;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/**
 * 名单管理 - 生效/失效参数
 * @author: vgbhfive
 */
@Getter
@Setter
public class ListManageValidParam {

    @NotNull(message = "id 不能为空")
    private Integer id;

    @NotNull(message = "状态不能为空")
    private Integer isValid;

}
