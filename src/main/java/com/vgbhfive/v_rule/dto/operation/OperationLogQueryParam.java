package com.vgbhfive.v_rule.dto.operation;

import com.vgbhfive.v_rule.dto.PageRequest;
import lombok.Data;

import java.util.List;

/**
 * @author: vgbhfive
 * @date: 2026/7/21 21:18
 */
@Data
public class OperationLogQueryParam extends PageRequest {

    private String type;

    private String operatorName;

    private List<String> lineNoList;

}
