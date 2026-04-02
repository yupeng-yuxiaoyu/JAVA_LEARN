package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security 配置类
 * 配置哪些路径需要认证，哪些可以公开访问
 */
@Configuration
@EnableMethodSecurity  // 启用方法级别的权限控制（@PreAuthorize）
public class SecurityConfig {

    /**
     * 密码加密器
     * BCrypt 会自动加盐，相同密码每次加密结果不同
     */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 认证管理器
     * 用于处理登录认证
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // 禁用 CSRF（REST API 不需要）
            .csrf(csrf -> csrf.disable())
            // 配置路径权限
            .authorizeHttpRequests(auth -> auth
                // 允许公开访问的路径
                .requestMatchers("/api/users/register", "/api/users/login").permitAll()
                // 其他所有请求都需要认证
                .anyRequest().authenticated()
            )
            // 禁用表单登录（REST API 不需要跳转登录页）
            .formLogin(form -> form.disable())
            // 未认证时返回 401，不跳转
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint(new org.springframework.security.web.authentication.HttpStatusEntryPoint(org.springframework.http.HttpStatus.UNAUTHORIZED))
            );

        return http.build();
    }
}