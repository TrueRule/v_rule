package com.vgbhfive.v_rule.dto.model;

import com.vgbhfive.v_rule.dto.PageRequest;
import lombok.Data;

import java.util.List;

/**
 * @author: vgbhfive
 * @date: 2026/7/9 23:52
 */
@Data
public class ModelListQueryParam extends PageRequest {

    private String lineNo;

    private String modelName;

    private String status;

    private List<String> lineNoList;

}
