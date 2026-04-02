# 会话记录 - 2026-04-02

## 会话概述

- **日期**：2026-04-02
- **时长**：约 90 分钟
- **形式**：互动教学 + 实战练习
- **主要主题**：登出接口、改密码功能、权限控制基础

---

## 学习内容

### 1. 登出接口

**登出要做两件事：**
- 服务器端：删除 Session 对象 `session.invalidate()`
- 客户端：清除 Cookie（JSESSIONID）

**实现方式：**
```java
@PostMapping("/logout")
public Result<String> logout(HttpServletRequest request) throws ServletException {
    request.logout();  // Spring Security 一行搞定
    return Result.success("登出成功");
}
```

**手动方式：**
```java
HttpSession session = request.getSession(false);  // false = 不创建新 Session
if (session != null) {
    session.invalidate();
}
SecurityContextHolder.clearContext();
```

### 2. 改密码功能

**流程：**
1. 获取当前用户
2. 验证旧密码
3. 加密新密码
4. 更新数据库

**关键点 - BCrypt 验证密码：**
```java
// ❌ 错误方式：加密后比较（每次加密结果不同）
passwordEncoder.encode(oldPassword) == user.getPassword()

// ✅ 正确方式：用 matches 方法
passwordEncoder.matches(oldPassword, user.getPassword())
```

**为什么 BCrypt 每次加密结果不同？**
- 每次生成随机盐值（salt）
- `matches()` 会从加密密码中提取 salt，用同样的 salt 加密输入，再比较

### 3. 权限控制基础

**实现步骤：**

| 步骤 | 内容 |
|------|------|
| 1 | 数据库 user 表加 `role` 字段 |
| 2 | User 实体类加 `role` 属性 |
| 3 | 注册时默认设置角色 `USER` |
| 4 | 登录时加载角色到 Spring Security |
| 5 | `@EnableMethodSecurity` 启用注解权限 |
| 6 | `@PreAuthorize("hasRole('ADMIN')")` 控制接口 |

**关键代码：**

```java
// SecurityConfig.java
@EnableMethodSecurity  // 启用方法级别权限控制

// CustomUserDetailsService.java
.roles(user.getRole())  // 从数据库读取角色

// Controller
@PreAuthorize("hasRole('ADMIN')")  // 只有管理员可访问
public Result<List<User>> findAll() { ... }

// GlobalExceptionHandler.java
@ExceptionHandler(AccessDeniedException.class)
@ResponseStatus(HttpStatus.FORBIDDEN)
public Result<Void> handleAccessDenied(AccessDeniedException e) {
    return Result.error(403, "权限不足");
}
```

**常见权限表达式：**

| 表达式 | 含义 |
|--------|------|
| `hasRole('ADMIN')` | 必须是 ADMIN 角色 |
| `hasAnyRole('USER', 'ADMIN')` | USER 或 ADMIN 都行 |
| `isAuthenticated()` | 只要登录就行 |
| `permitAll()` | 公开访问，不需要登录 |

### 4. Java `.class` 语法

```java
AccessDeniedException.class  // 获取类的 Class 对象（类字面常量）
```

用途：
- `@ExceptionHandler(AccessDeniedException.class)` 告诉 Spring 捕获哪种异常
- 反射机制的基础

---

## 编程练习

**已完成：**
- 实现登出接口 `POST /api/users/logout`
- 实现改密码接口 `POST /api/users/change-password`
- 数据库加 role 字段
- 实现权限控制 `@PreAuthorize("hasRole('ADMIN')")`
- 处理 `AccessDeniedException` 返回 403

**测试结果：**

| 测试 | 结果 |
|------|------|
| 登出后访问需登录接口 | ✅ 返回 401 |
| 改密码后旧密码登录 | ✅ 返回 401 |
| 改密码后新密码登录 | ✅ 成功 |
| 普通用户访问管理员接口 | ✅ 返回 403 |
| 管理员访问管理员接口 | ✅ 返回数据 |

---

## 学生表现

- **理解速度**：快，能理解 Session/权限控制核心概念
- **代码能力**：能独立完成功能实现
- **主动思考**：
  - 正确回答 Session 存储机制（Key-Value）
  - 理解 BCrypt 验证密码的特殊性
  - 正确回答权限表达式用法

---

## 已掌握主题

| 主题 | 信心水平 |
|------|---------|
| 登出接口实现 | 高 |
| Session 清除原理 | 高 |
| BCrypt 密码验证（matches vs encode） | 高 |
| 权限控制基础流程 | 高 |
| @PreAuthorize 注解使用 | 高 |
| AccessDeniedException 处理 | 高 |
| .class 类字面常量语法 | 中 |

---

## 后续计划

1. JWT Token 认证（前后端分离常用）
2. 多角色多表设计（进阶）
3. Spring Boot + MyBatis 深入（动态 SQL、分页）