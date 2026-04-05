package com.internship.security;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class SmartPasswordEncoder implements PasswordEncoder {

    private final PasswordEncoder delegate = new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();

    @Override
    public String encode(CharSequence rawPassword) {
        return delegate.encode(rawPassword.toString());
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        // 如果 encodedPassword 是 BCrypt 格式（以 $2a$ 开头），则使用 BCrypt 验证
        if (encodedPassword != null && encodedPassword.startsWith("$2a$")) {
            return delegate.matches(rawPassword.toString(), encodedPassword);
        }
        // 否则，直接比较明文（兼容旧数据）
        return rawPassword.toString().equals(encodedPassword);
    }
}
