package com.vgbhfive.v_rule.common.utils;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/**
 * AI 密钥工具：vk_ + 43 位 base64url 随机串 + 6 位 CRC32 小写 hex（0xEDB88320）
 *
 * @author vgbhfive
 */
public final class AiKeyUtil {

    private static final String KEY_PREFIX = "vk_";

    /**
     * 密钥固定长度：3 位前缀 + 43 位随机串 + 6 位校验位
     */
    private static final int KEY_LENGTH = 52;

    /**
     * 末 6 位校验位长度
     */
    private static final int KEY_SIGN_LENGTH = 6;

    private static final int RANDOM_LENGTH = KEY_LENGTH - KEY_PREFIX.length() - KEY_SIGN_LENGTH;

    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_";

    private static final Pattern RANDOM_PATTERN = Pattern.compile("^[A-Za-z0-9_-]{" + RANDOM_LENGTH + "}$");

    private static final SecureRandom RANDOM = new SecureRandom();

    private AiKeyUtil() {
    }

    /**
     * 生成密钥
     */
    public static String generate() {
        StringBuilder builder = new StringBuilder(KEY_LENGTH).append(KEY_PREFIX);
        for (int i = 0; i < RANDOM_LENGTH; i++) {
            builder.append(ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length())));
        }
        String body = builder.toString();
        return body + crc32Sign(body);
    }

    /**
     * 校验密钥格式及校验位
     */
    public static boolean isValidFormat(String key) {
        if (key == null || key.length() != KEY_LENGTH || !key.startsWith(KEY_PREFIX)) {
            return false;
        }
        String random = key.substring(KEY_PREFIX.length(), KEY_LENGTH - KEY_SIGN_LENGTH);
        if (!RANDOM_PATTERN.matcher(random).matches()) {
            return false;
        }
        String sign = key.substring(KEY_LENGTH - KEY_SIGN_LENGTH);
        return sign.equals(crc32Sign(key.substring(0, KEY_LENGTH - KEY_SIGN_LENGTH)));
    }

    private static String crc32Sign(String body) {
        CRC32 crc32 = new CRC32();
        crc32.update(body.getBytes(StandardCharsets.UTF_8));
        String hex = String.format("%08x", crc32.getValue());
        return hex.substring(hex.length() - KEY_SIGN_LENGTH);
    }

}
