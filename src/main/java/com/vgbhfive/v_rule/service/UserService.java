package com.vgbhfive.v_rule.service;

import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.user.ChangePasswordParam;
import com.vgbhfive.v_rule.dto.user.LoginReq;
import com.vgbhfive.v_rule.dto.user.UserInfo;
import com.vgbhfive.v_rule.dto.user.UserQueryParam;
import com.vgbhfive.v_rule.entity.UserEntity;

import jakarta.servlet.http.HttpServletRequest;

/**
 * @Author vgbhfive
 * @Date 2025/12/3 10:33
 */
public interface UserService {

    ResponseContent login(LoginReq loginReq);

    /**
     * MCP 登录：使用 AI 密钥（Bearer vk_xxx）换取 Redis 访问令牌
     *
     * @param authorization 请求头 Authorization
     */
    ResponseContent mcpLogin(String authorization);

    ResponseContent info(HttpServletRequest httpServletRequest);

    ResponseContent register(UserEntity userEntity);

    ResponseContent resetPassword(String email);

    ResponseContent freeze(String email);

    ResponseContent normal(String email);

    ResponseContent changePassword(ChangePasswordParam param);

    ResponseContent<UserInfo> verifyLogin(String token);

    ResponseContent refreshToken(HttpServletRequest httpServletRequest);

    ResponseContent list(UserQueryParam param);

    ResponseContent dropdownList();

}
