package com.example.demo;

import lombok.Data;

/**
 * Token 刷新请求
 * 用 Refresh Token 换新的 Access Token
 */
@Data
public class TokenRefreshRequest {
    private String refreshToken;
}