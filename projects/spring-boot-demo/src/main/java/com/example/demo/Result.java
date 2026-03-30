package com.example.demo;

import lombok.Data;

/**
 * 统一响应格式
 * @param <T> 数据类型
 */
@Data
public class Result<T> {
    private Integer code;  // 状态码
    private String msg;    // 提示信息
    private T data;        // 返回数据

    // 私有构造，通过静态方法创建
    private Result() {}

    /**
     * 成功返回（带数据）
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }

    /**
     * 成功返回（无数据）
     */
    public static <T> Result<T> success() {
        return success(null);
    }

    /**
     * 失败返回
     */
    public static <T> Result<T> error(Integer code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }

    /**
     * 常用失败：404 未找到
     */
    public static <T> Result<T> notFound(String msg) {
        return error(404, msg);
    }
}