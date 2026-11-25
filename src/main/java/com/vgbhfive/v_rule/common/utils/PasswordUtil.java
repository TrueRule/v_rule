package com.vgbhfive.v_rule.common.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 密码哈希工具：统一使用 BCrypt，不兼容历史算法
 * @author: vgbhfive
 */
public class PasswordUtil {

    private static final BCryptPasswordEncoder ENCODER = new BCryptPasswordEncoder();

    private PasswordUtil() {}

    /**
     * 生成 BCrypt 哈希
     */
    public static String encode(String raw) {
        return ENCODER.encode(raw);
    }

    /**
     * 校验明文密码与 BCrypt 哈希是否匹配
     */
    public static boolean matches(String raw, String stored) {
        if (stored == null) {
            return false;
        }
        return ENCODER.matches(raw, stored);
    }

}
