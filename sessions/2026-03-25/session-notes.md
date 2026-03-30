# 会话记录 - 2026-03-25

## 会话概述

- **日期**：2026-03-25
- **时长**：约 60 分钟
- **形式**：实战操作 + 互动教学
- **主要主题**：统一返回格式、全局异常处理、参数校验（未完成）

---

## 学习内容

### 1. 统一返回格式（Result 封装）

**创建 Result 类：**
```java
@Data
public class Result<T> {
    private Integer code;  // 状态码
    private String msg;    // 提示信息
    private T data;        // 返回数据

    public static <T> Result<T> success(T data) { ... }
    public static <T> Result<T> error(Integer code, String msg) { ... }
}
```

**改造 Controller：**
- 所有方法返回 `Result<T>`
- 用户不存在返回 `Result.notFound("用户不存在")`

### 2. 全局异常处理

**创建 GlobalExceptionHandler：**
```java
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public Result<Void> handleTypeMismatch(...) {
        return Result.error(400, "参数类型错误");
    }

    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(...) {
        return Result.error(500, "服务器内部错误");
    }
}
```

**关键注解：**
| 注解 | 作用 |
|------|------|
| `@RestControllerAdvice` | 全局异常处理器，返回 JSON |
| `@ExceptionHandler` | 指定处理哪种异常 |

### 3. 参数校验注解（进行中）

**常用校验注解：**
- `@NotBlank` - 不能为空
- `@NotNull` - 不能为 null
- `@Email` - 邮箱格式
- `@Size(min, max)` - 长度范围

**使用方式：**
1. 实体类添加校验注解
2. Controller 参数加 `@Valid`

---

## 编程练习

**已完成：**
- 创建 Result 统一返回类
- 改造 UserDBController 使用统一返回
- 创建 GlobalExceptionHandler 全局异常处理

**进行中：**
- User 实体类添加参数校验注解（未完成）

---

## 学生表现

- **理解速度**：快，能理解统一返回格式的设计意图
- **代码能力**：能独立完成 Controller 改造
- **主动思考**：会考虑 null 判断、重复查询等细节问题

---

## 已掌握主题

| 主题 | 信心水平 |
|------|---------|
| 统一返回格式 Result | 高 |
| @RestControllerAdvice | 高 |
| @ExceptionHandler | 高 |

---

## 后续计划

1. 完成参数校验注解实践
2. 添加更多异常处理场景（如数据库异常）
3. Spring Boot + MyBatis 深入