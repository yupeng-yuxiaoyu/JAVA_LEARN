package com.example.demo;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 认证服务 - 处理注册、登录等业务逻辑
 */
@Service
public class AuthService {

    private final UserMapperService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserMapperService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * 用户注册
     * 1. 检查用户名是否已存在
     * 2. 加密密码
     * 3. 创建用户
     */
    public User register(RegisterDTO dto) {
        // 检查用户名是否已存在
        User existingUser = userService.findByUsername(dto.getUsername());
        if (existingUser != null) {
            throw BusinessException.usernameExists();  // 使用业务异常
        }

        // 创建用户，密码加密
        User user = new User();
        user.setName(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));  // 加密！

        return userService.create(user);
    }
}