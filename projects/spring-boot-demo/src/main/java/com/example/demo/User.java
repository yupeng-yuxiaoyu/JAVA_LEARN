package com.example.demo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

/**
 * 用户实体类
 * @Data 自动生成 getter/setter/toString/equals/hashCode
 */
@Data
public class User {
    private Long id;
    private String name;
    private String email;

    @JsonIgnore  // 序列化时忽略，不返回给前端
    private String password;

    private String role;  // 用户角色：USER 或 ADMIN

    @JsonIgnore  // 不返回给前端
    private String refreshToken;  // Refresh Token（用于JWT认证）
}