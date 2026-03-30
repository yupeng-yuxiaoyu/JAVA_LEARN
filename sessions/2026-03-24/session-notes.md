# 会话记录 - 2026-03-24

## 会话概述

- **日期**：2026-03-24
- **时长**：约 120 分钟
- **形式**：实战操作 + 互动教学
- **主要主题**：MySQL 安装、MyBatis 集成、模糊搜索功能实现

---

## 学习内容

### 1. MySQL 本地安装

- 卸载旧版 MySQL 5.7（DMG 安装版本）
- 通过 Homebrew 安装 MySQL 8.4 LTS
- 解决端口占用问题
- 创建学习数据库 `study_db`

### 2. SQL 聚合函数

**GROUP BY + 聚合函数：**
```sql
SELECT user_name, SUM(amount) as total_amount
FROM orders
GROUP BY user_name;
```

**常用聚合函数：**
- `SUM()` - 求和
- `COUNT()` - 计数
- `AVG()` - 平均值
- `MAX()` / `MIN()` - 最大/最小值

### 3. MyBatis 集成

**依赖添加：**
- `mybatis-spring-boot-starter`
- `mysql-connector-j`
- `lombok`

**核心注解：**
| 注解 | 作用 |
|------|------|
| `@Mapper` | 标记接口为 Mapper |
| `@Select` | 查询 SQL |
| `@Insert` | 插入 SQL |
| `@Update` | 更新 SQL |
| `@Delete` | 删除 SQL |

**重要区别：**
- `#{}` - 预编译，安全
- `${}` - 字符串拼接，有注入风险

### 4. Spring MVC 参数绑定

| 类型 | 示例 | 注解 |
|------|------|------|
| Path Variable | `/users/123` | `@PathVariable` |
| Query Parameter | `/search?name=张` | `@RequestParam` |

### 5. 模糊查询

```java
@Select("SELECT * FROM user WHERE name LIKE CONCAT('%', #{name}, '%')")
List<User> findByNameLike(String name);
```

### 6. 参数校验最佳实践

- 在 Controller 层提前校验，而不是在 SQL 层处理
- 好处：代码简洁、SQL 清晰、性能好

---

## 编程练习

**动手实现模糊搜索功能：**
- 在 `UserMapper` 添加 `findByNameLike` 方法
- 在 `UserMapperService` 添加对应方法
- 在 `UserDBController` 添加搜索接口

**遇到的问题：**
- `${}` vs `#{}` 安全性问题
- `@PathVariable` vs `@RequestParam` 混淆

---

## 学生表现

- **学习态度**：主动动手实践
- **理解速度**：快，能举一反三
- **代码能力**：良好，能独立完成功能开发
- **问题意识**：有意识地思考代码设计（如参数校验的位置）

---

## 已掌握主题

| 主题 | 信心水平 |
|------|---------|
| MySQL 安装与配置 | 高 |
| MyBatis 基础注解 | 高 |
| `#{}` vs `${}` 区别 | 高 |
| `@PathVariable` vs `@RequestParam` | 高 |
| LIKE 模糊查询 | 高 |
| 聚合函数（SUM/COUNT/GROUP BY）| 中高 |

---

## 后续计划

1. Spring Boot 进阶
   - 统一返回格式
   - 全局异常处理
   - 参数校验注解（@Valid, @NotNull 等）
2. 项目实战：完善用户管理 API