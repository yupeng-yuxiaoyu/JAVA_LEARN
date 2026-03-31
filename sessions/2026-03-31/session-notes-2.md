# 会话记录 - 2026-03-31（Spring Security）

## 会话概述

- **日期**：2026-03-31
- **时长**：约 120 分钟
- **形式**：互动教学 + 实战编程
- **主要主题**：Spring Security 登录认证、密码加密、Session 管理

---

## 环境配置

**安装工具：**
- Java 17 (OpenJDK) —— 配置 JAVA_HOME
- Maven 3.9.14 —— 构建工具
- MySQL 9.6.0 —— 数据库
- DBeaver —— 数据库可视化工具

**添加 DevTools：**
- `spring-boot-devtools` —— 开发时自动热重启

---

## 学习内容

### 1. Spring Security 概念

**Filter Chain 工作原理：**
```
HTTP 请求 → Filter 1 → Filter 2 → Filter 3 → Controller
                  ↓
           Security Filter Chain
           (认证、权限检查)
```

类比 NestJS 中间件：请求在到达 Controller 之前被拦截处理。

**默认行为：**
- 所有接口默认需要认证
- 自动生成登录页 `/login`
- 默认用户名 `user`，密码随机生成
- 设计原则：默认拒绝，显式允许

### 2. 密码加密：BCrypt

**BCrypt 特点：**
| 特点 | 说明 |
|------|------|
| 单向加密 | 只能加密，不能解密 |
| 自动加盐 | 每次加密自动加入随机字符串 |
| 慢哈希 | 防止暴力破解 |
| 相同密码不同结果 | 盐是随机生成的 |

**格式解析：**
```
$2a$10$xxx...xxx
│  │  │
│  │  └── 随机盐 + 哈希结果
│  └──── 强度因子（2^10 = 1024 次迭代）
└─────── BCrypt 版本标识
```

### 3. SecurityFilterChain 配置

**REST API 配置要点：**
```java
http
    .csrf(csrf -> csrf.disable())  // REST API 不需要 CSRF
    .authorizeHttpRequests(auth -> auth
        .requestMatchers("/register", "/login").permitAll()
        .anyRequest().authenticated()
    )
    .formLogin(form -> form.disable())  // 不跳转登录页
    .exceptionHandling(ex -> ex
        .authenticationEntryPoint(new HttpStatusEntryPoint(401))
    );
```

### 4. 登录流程

**完整流程：**
```
1. POST /login（用户名 + 密码）
2. AuthenticationManager 调用 UserDetailsService 查用户
3. BCryptPasswordEncoder 对比密码
4. 认证成功 → 创建 SecurityContext → 保存到 Session
5. 返回 Set-Cookie: JSESSIONID=xxx
6. 后续请求携带 Cookie → 验证 Session → 识别用户
```

**关键组件：**
- `UserDetailsService` —— 从数据库查用户
- `AuthenticationManager` —— 执行认证
- `SecurityContextHolder` —— 存储当前用户信息
- `HttpSession` —— 会话管理

### 5. 获取当前登录用户

```java
Authentication auth = SecurityContextHolder.getContext().getAuthentication();
String username = auth.getName();
```

**SecurityContextHolder 特点：**
- ThreadLocal 存储，每个请求线程独立
- Spring Security Filter 自动从 Session 加载
- 任何地方都能调用

### 6. 自定义业务异常

**BusinessException 设计：**
```java
public class BusinessException extends RuntimeException {
    private final int code;

    public static BusinessException usernameExists() {
        return new BusinessException(4001, "用户名已存在");
    }
}
```

**错误码规范：**
- `500` —— 系统错误（程序员的问题）
- `400x` —— 业务错误（用户的问题，可友好提示）

### 7. 敏感数据过滤

**@JsonIgnore 用法：**
```java
@Data
public class User {
    private Long id;
    private String name;
    private String email;

    @JsonIgnore  // 序列化时忽略
    private String password;
}
```

---

## 编程练习

**已完成：**
- 添加 Spring Security 依赖
- 创建 SecurityConfig 配置类
- 实现 UserDetailsService（CustomUserDetailsService）
- 创建注册接口（RegisterDTO + AuthService）
- 创建登录接口（LoginDTO + Session 管理）
- 创建获取当前用户接口
- 实现自定义业务异常
- 添加 @JsonIgnore 过滤密码字段
- 测试注册、登录、获取用户接口

---

## 学生表现

- **理解速度**：快，能类比 NestJS 中间件理解 Filter Chain
- **代码能力**：能理解完整认证流程
- **主动思考**：
  - 思考每次修改都要重启的问题 → 引入 DevTools
  - 理解 Session 存储内容，纠正"存加密密码"的理解
  - 能正确分析敏感数据不应返回给用户

---

## 已掌握主题

| 主题 | 信心水平 |
|------|---------|
| Spring Security Filter Chain 原理 | 中高 |
| BCrypt 密码加密 | 高 |
| SecurityFilterChain 配置 | 中高 |
| UserDetailsService 实现 | 中 |
| 登录接口实现 | 中 |
| Session 管理 | 中 |
| SecurityContextHolder 获取用户 | 中 |
| 自定义业务异常 | 高 |
| @JsonIgnore 敏感数据过滤 | 高 |
| REST API 安全配置（禁用 CSRF、返回 401）| 中 |

---

## 新增文件

| 文件 | 说明 |
|------|------|
| SecurityConfig.java | Security 配置（加密器、认证管理器、Filter Chain） |
| BusinessException.java | 自定义业务异常 |
| RegisterDTO.java | 注册 DTO |
| LoginDTO.java | 登录 DTO |
| AuthService.java | 认证服务（注册逻辑） |
| AuthController.java | 认证接口（注册、登录、获取当前用户） |
| CustomUserDetailsService.java | 用户详情服务 |

---

## 后续计划

1. **登录进阶**
   - 登出接口（Logout）
   - 改密码功能（ChangePassword）

2. **权限控制**
   - 角色管理（ROLE_USER、ROLE_ADMIN）
   - @PreAuthorize 注解使用

3. **JWT Token 方式**
   - 理解 JWT 结构
   - 实现 Token 登录（前后端分离常用）

---

## 工具安装记录

```bash
# Java 17
brew install openjdk@17

# Maven
brew install maven

# MySQL
brew install mysql
brew services start mysql

# DBeaver（可视化工具）
brew install --cask dbeaver-community
```