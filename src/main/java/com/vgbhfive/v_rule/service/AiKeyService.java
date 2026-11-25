package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.aiKey.AiKeyQueryParam;
import com.vgbhfive.v_rule.entity.AiKeyEntity;

/**
 * @author vgbhfive
 */
public interface AiKeyService {

    /**
     * 我的密钥列表（当前登录用户过滤）
     */
    ResponseContent list(AiKeyQueryParam param);

    /**
     * 全部密钥列表（需 ai_key_manage_all 权限）
     */
    ResponseContent listAll(AiKeyQueryParam param);

    /**
     * 生成（保存）密钥
     */
    ResponseContent create(AiKeyEntity param);

    /**
     * 生效/失效
     * @param checkOwner true-仅允许操作本人密钥（非管理员），false-允许操作他人密钥（_all 接口）
     */
    ResponseContent valid(AiKeyEntity param, boolean checkOwner);

    /**
     * 逻辑删除密钥
     * @param checkOwner true-仅允许操作本人密钥（非管理员），false-允许操作他人密钥（_all 接口）
     */
    ResponseContent delete(AiKeyEntity param, boolean checkOwner);

}
