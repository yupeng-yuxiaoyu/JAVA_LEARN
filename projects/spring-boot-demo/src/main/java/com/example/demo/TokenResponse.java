package com.example.demo;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Token 响应对象
 * 登录成功后返回给客户端
 */
@Data
@AllArgsConstructor
public class TokenResponse {
    private String accessToken;
    private String refreshToken;
}