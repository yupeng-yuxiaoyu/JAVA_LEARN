package com.example.demo;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 认证服务 - 处理注册、登录等业务逻辑
 * JWT 模式：管理 Refresh Token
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
     * 根据用户名查找用户
     */
    public User findByUsername(String username) {
        return userService.findByUsername(username);
    }

    /**
     * 用户注册
     */
    public User register(RegisterDTO dto) {
        User existingUser = userService.findByUsername(dto.getUsername());
        if (existingUser != null) {
            throw BusinessException.usernameExists();
        }

        User user = new User();
        user.setName(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole("USER");

        return userService.create(user);
    }

    /**
     * 存储 Refresh Token
     */
    public void saveRefreshToken(Long userId, String refreshToken) {
        userService.updateRefreshToken(userId, refreshToken);
    }

    /**
     * 验证 Refresh Token 是否有效
     */
    public boolean validateRefreshToken(Long userId, String refreshToken) {
        User user = userService.findById(userId);
        if (user == null || user.getRefreshToken() == null) {
            return false;
        }
        return user.getRefreshToken().equals(refreshToken);
    }

    /**
     * 登出：清除 Refresh Token
     */
    public void logout(String username) {
        User user = userService.findByUsername(username);
        if (user != null) {
            userService.updateRefreshToken(user.getId(), null);
        }
    }

    /**
     * 修改密码
     */
    public void changePassword(String username, ChangePasswordDTO dto) {
        User user = userService.findByUsername(username);
        if (user == null) {
            throw BusinessException.userNotFound();
        }

        if (!passwordEncoder.matches(dto.getOldPassword(), user.getPassword())) {
            throw BusinessException.invalidPassword();
        }

        String newPassword = passwordEncoder.encode(dto.getNewPassword());
        userService.updatePassword(user.getId(), newPassword);
    }
}