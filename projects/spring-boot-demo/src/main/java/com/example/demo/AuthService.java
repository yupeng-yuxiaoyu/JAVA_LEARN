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
        user.setRole("USER");  // 默认角色

        return userService.create(user);
    }

    /**
     * 修改密码
     * 1. 检查用户名是否存在
     * 2. 检查旧密码是否正确
     * 3. 加密新密码
     * 4. 更新密码
     */
    public void changePassword(String username, ChangePasswordDTO dto) {
        User user = userService.findByUsername(username);
        if (user == null) {
            throw BusinessException.userNotFound();
        }

        // 检查旧密码是否正确
        if (!passwordEncoder.matches(dto.getOldPassword(), user.getPassword())) {
            throw BusinessException.invalidPassword();
        }

        // 加密新密码
        String newPassword = passwordEncoder.encode(dto.getNewPassword());
        userService.updatePassword(user.getId(), newPassword);
    }
}