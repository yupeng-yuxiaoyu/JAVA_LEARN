package com.example.demo;

/**
 * 业务异常
 * 用于表示业务逻辑中的错误，如：用户名已存在、库存不足等
 */
public class BusinessException extends RuntimeException {

    private final int code;

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    // 常用错误类型（方便调用）
    public static BusinessException usernameExists() {
        return new BusinessException(4001, "用户名已存在");
    }

    public static BusinessException userNotFound() {
        return new BusinessException(4002, "用户不存在");
    }

    public static BusinessException invalidPassword() {
        return new BusinessException(4003, "密码错误");
    }
}