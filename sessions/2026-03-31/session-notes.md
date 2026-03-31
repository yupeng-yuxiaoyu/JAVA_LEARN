# 会话记录 - 2026-03-31

## 会话概述

- **日期**：2026-03-31
- **时长**：约 90 分钟
- **形式**：互动教学 + 实战练习
- **主要主题**：DTO 参数校验、Spring 包扫描机制、依赖查找方法

---

## 学习内容

### 1. DTO 概念与好处

**什么是 DTO：**
- DTO（Data Transfer Object）数据传输对象
- 用于约束接口入参，不同场景用不同 DTO
- 与 Entity 分离：DTO 映射接口，Entity 映射数据库

**DTO 的好处：**
| 好处 | 说明 |
|------|------|
| 自动校验 | 声明式校验，代码简洁 |
| 防止过度绑定 | 只暴露允许修改的字段，安全 |
| 场景分离 | 创建、更新、改密码等不同 DTO |
| 解耦 | Entity 改字段不影响接口 |

### 2. 校验注解使用

**常用校验注解：**
| 注解 | 作用 | 适用类型 |
|------|------|---------|
| `@NotNull` | 不能为 null | 任何类型 |
| `@NotEmpty` | 不能为 null 或空 | 字符串、集合 |
| `@NotBlank` | 不能为 null、空、空格 | 字符串（最严格） |
| `@Size(min, max)` | 长度范围 | 字符串、集合 |
| `@Email` | 邮箱格式 | 字符串 |
| `@Min` / `@Max` | 数值范围 | 数字 |

**校验时机：**
- setter 只是赋值，不校验
- `@Valid` 才是触发校验的"开关"

### 3. 依赖查找方法

**如何知道要加什么依赖：**
- Spring Boot Starter 命名规律：`spring-boot-starter-功能名`
- 数据相关：`spring-boot-starter-data-数据名`
- 搜索 mvnrepository.com

**如何知道注解有哪些：**
- IDE 智能提示（最快）
- 查官方文档

### 4. Spring 包扫描机制

**@SpringBootApplication 组合注解：**
- `@Configuration`：配置类
- `@EnableAutoConfiguration`：自动配置
- `@ComponentScan`：包扫描

**扫描规则：**
- 只扫描启动类所在包及其子包
- 通过注解识别角色（不是命名）
- `@RestController` → Controller
- `@Service` → Service
- `@Mapper` → 数据层

### 5. 已登录改密码场景分析

**ChangePasswordDTO 设计：**
- 已登录：只需要 oldPassword、newPassword
- 未登录（忘记密码）：需要 email
- 用户 ID 从登录态获取（Spring Security）

---

## 编程练习

**已完成：**
- 创建 `UserCreateDTO`（带校验注解）
- 改造 Controller 使用 DTO + `@Valid`
- 补充校验异常处理
- 测试验证校验生效
- 练习：创建 `ChangePasswordDTO`

---

## 学生表现

- **理解速度**：快，能理解 DTO 的设计意图和好处
- **代码能力**：能独立完成 DTO 编写
- **主动思考**：
  - 发现 message 与 min/max 不一致的问题
  - 思考前端传参形式统一的问题
  - 理解已登录/未登录场景差异

---

## 已掌握主题

| 主题 | 信心水平 |
|------|---------|
| DTO 概念与好处 | 高 |
| 校验注解使用 | 高 |
| @Valid 触发校验 | 高 |
| Spring 包扫描机制 | 高 |
| 注解识别角色 | 高 |

---

## 后续计划

1. Spring Security 登录认证
2. 密码加密存储（BCrypt）
3. 完整用户管理（注册、登录、改密码）