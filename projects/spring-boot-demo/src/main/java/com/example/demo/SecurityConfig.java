package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security 配置类
 * 配置哪些路径需要认证，哪些可以公开访问
 */
@Configuration
public class SecurityConfig {

    /**
     * 密码加密器
     * BCrypt 会自动加盐，相同密码每次加密结果不同
     */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // 禁用 CSRF（REST API 不需要）
            .csrf(csrf -> csrf.disable())
            // 配置路径权限
            .authorizeHttpRequests(auth -> auth
                // 允许公开访问的路径
                .requestMatchers("/api/users/register").permitAll()
                // 其他所有请求都需要认证
                .anyRequest().authenticated()
            )
            // 启用表单登录（默认登录页）
            .formLogin(form -> form.permitAll());

        return http.build();
    }
}