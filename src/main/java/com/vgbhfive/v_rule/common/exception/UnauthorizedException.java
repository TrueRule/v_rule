package com.vgbhfive.v_rule.common.exception;

/**
 * 未授权 / 认证失败异常，对应 HTTP 401
 * 用于登录失败、凭证无效等场景。
 *
 * @author vgbhfive
 */
public class UnauthorizedException extends RuntimeException {

    public UnauthorizedException(String message) {
        super(message);
    }
}
