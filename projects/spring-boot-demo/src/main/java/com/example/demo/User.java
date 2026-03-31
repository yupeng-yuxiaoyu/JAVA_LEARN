package com.example.demo;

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
    private String password;  // 加密后的密码
}