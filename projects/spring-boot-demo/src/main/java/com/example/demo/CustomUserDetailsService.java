package com.example.demo;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Spring Security 用户详情服务
 * 用于登录时从数据库查询用户信息
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserMapperService userService;

    public CustomUserDetailsService(UserMapperService userService) {
        this.userService = userService;
    }

    /**
     * 根据用户名查询用户
     * Spring Security 会调用这个方法来验证登录
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 从数据库查询用户
        com.example.demo.User user = userService.findByUsername(username);

        if (user == null) {
            throw new UsernameNotFoundException("用户不存在");
        }

        // 转换为 Spring Security 的 UserDetails
        // User 是 Spring Security 提供的 UserDetails 实现类
        return User.builder()
                .username(user.getName())
                .password(user.getPassword())  // 已加密的密码
                .roles(user.getRole())  // 从数据库读取角色
                .build();
    }
}