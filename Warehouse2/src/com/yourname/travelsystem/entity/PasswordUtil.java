package com.yourname.travelsystem.entity;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {
    // 加密密码
    public static String encrypt(String rawPassword) {
        String salt = BCrypt.gensalt(10); // 盐值强度
        return BCrypt.hashpw(rawPassword, salt);
    }

    // 验证密码
    public static boolean verify(String rawPassword, String encryptedPassword) {
        return BCrypt.checkpw(rawPassword, encryptedPassword);
    }
}