# Java 学习进度追踪

**最后更新：** 2026-03-31

---

## 📊 总体进度概览

| 知识领域 | 权重 | 进度 | 状态 |
|---------|------|------|------|
| A. Java 基础与核心 | 20% | 95% | 🟡 进行中 |
| B. 数据库与持久化 | 20% | 15% | 🟡 进行中 |
| C. 主流开发框架 (Spring) | 35% | 30% | 🟡 进行中 |
| D. 分布式与微服务架构 | 15% | 0% | ⏳ 未开始 |
| E. 工程化与工具 | 5% | 50% | 🟡 进行中 |
| F. 项目实战与架构设计 | 5% | 10% | 🟡 进行中 |

**总体进度：** ~42%

---

## ✅ 已掌握主题

### A. Java 基础与核心

| 主题 | 掌握日期 | 信心水平 | 关键理解点 |
|------|---------|---------|-----------|
| A.1 Java 基本语法与流程控制 | 2026-03-16 | 中 | 基本类型 vs 包装类、类型转换、if/switch/for/while |
| A.2 面向对象编程基础（部分）| 2026-03-16 | 中 | 类定义、字段、方法、构造函数、getter/setter |
| A.2 面向对象进阶 - 继承与多态 | 2026-03-20 | 中高 | extends、super、@Override、多态原理、向下转型 |
| A.2 面向对象进阶 - 接口与抽象类 | 2026-03-20 | 中高 | interface/implements、abstract class、多实现 vs 单继承 |
| A.3 集合框架 - List (ArrayList) | 2026-03-23 | 高 | 数组实现、自动扩容、O(1)随机访问、O(n)中间插入 |
| A.3 集合框架 - Map (HashMap) | 2026-03-23 | 中高 | 哈希函数、O(1)查找、链表法处理冲突、红黑树优化 |
| A.3 集合框架 - Set (HashSet) | 2026-03-23 | 中高 | 去重、底层是HashMap、contains判断 |
| A.4 异常处理 | 2026-03-23 | 高 | try-catch-finally执行顺序、资源释放、try-with-resources |
| A.8 Lambda 表达式 | 2026-03-23 | 高 | 箭头语法、函数式接口、简化匿名类 |
| A.8 Stream API | 2026-03-23 | 高 | filter/map/sorted/collect、链式调用、Collectors工具类 |

### C. 主流开发框架

| 主题 | 掌握日期 | 信心水平 | 关键理解点 |
|------|---------|---------|-----------|
| C.4 Spring Boot 快速入门 | 2026-03-16 | 中高 | 创建项目、Controller/Service/Entity 三层架构、REST API |
| C.6 RESTful API 设计 | 2026-03-16 | 中高 | 完整 CRUD、注解使用、依赖注入 |
| C.4 统一返回格式 | 2026-03-25 | 高 | Result 封装、code/msg/data 结构 |
| C.4 全局异常处理 | 2026-03-25 | 高 | @RestControllerAdvice、@ExceptionHandler |
| C.4 参数校验（DTO + @Valid）| 2026-03-31 | 高 | @NotBlank/@Email/@Size、校验注解触发时机 |
| C.4 Spring 包扫描机制 | 2026-03-31 | 高 | @SpringBootApplication 组合注解、@ComponentScan |
| C.4 DTO 设计原则 | 2026-03-31 | 高 | 防止过度绑定、场景分离、职责解耦 |

### B. 数据库与持久化

| 主题 | 掌握日期 | 信心水平 | 关键理解点 |
|------|---------|---------|-----------|
| B.1 SQL 聚合函数 | 2026-03-24 | 中高 | SUM/COUNT/AVG、GROUP BY 分组统计 |
| B.3 MyBatis 基础 | 2026-03-24 | 高 | @Mapper/@Select/@Insert 注解、#{} 预编译防注入 |
| B.3 MyBatis 模糊查询 | 2026-03-24 | 高 | LIKE + CONCAT、参数绑定 |

### E. 工程化与工具

| 主题 | 掌握日期 | 信心水平 | 关键理解点 |
|------|---------|---------|-----------|
| E.1 构建工具 Maven | 2026-03-16 | 中 | pom.xml 配置、编译运行 |
| E.3 Java 版本管理 (jenv) | 2026-03-23 | 高 | jenv 插件配置、export 插件启用、切换 Java 17 |

---

## 🟡 待巩固主题

| 主题 | 说明 | 需要复习内容 |
|------|------|-------------|
| HashMap 原理深入 | 冲突处理细节 | 手写简单 HashMap 实现 |

---

## 🔴 知识缺口

### 高优先级（需要尽快补齐）

| 缺口 | 严重程度 | 说明 | 计划解决 |
|------|---------|------|---------|
| Spring Security 认证授权 | 高 | 登录、获取用户身份 | 下次 session |

### 中优先级

| 缺口 | 严重程度 | 说明 | 计划解决 |
|------|---------|------|---------|
| Spring 原理深入 | 中 | IoC、AOP 原理 | 基础语法完成后 |
| 多线程基础 | 中 | 线程创建、同步机制 | 后期学习 |

### 低优先级

| 缺口 | 严重程度 | 说明 | 计划解决 |
|------|---------|------|---------|
| JVM 基础 | 低 | 内存模型、GC | 后期深入学习 |

---

## 📅 学习计划

### 下次 session
1. **Spring Security 入门**
   - 登录认证基础
   - 从登录态获取用户身份
   - 密码加密存储（BCrypt）

### 后续 session
- Spring Boot + MyBatis 深入（动态 SQL、分页）
- 完整用户管理（注册、登录、改密码）

---

## 📝 已创建项目/文件

| 项目/文件 | 路径 | 说明 |
|----------|------|------|
| spring-boot-demo | `/projects/spring-boot-demo` | Spring Boot 项目，用户管理 REST API |
| UserCreateDTO | `.../UserCreateDTO.java` | 创建用户 DTO，带校验注解 |
| ChangePasswordDTO | `.../ChangePasswordDTO.java` | 改密码 DTO（练习） |
| java-syntax | `/basics/java-syntax` | Java 核心语法练习代码 |
| student-manager | `/basics/test/StudentManager.java` | 学生管理系统，集合框架练习 |
| stream-practice | `/basics/test/StreamPractice.java` | Stream API 综合练习 |

---

## 📚 学习资料

| 资料 | 路径 | 说明 |
|------|------|------|
| 集合框架方法速查表 | `/notes/collections-cheatsheet.md` | List/Map/Set 常用方法对照 |

---

## 🎯 关键里程碑

- [x] **M1**：成功运行第一个 Spring Boot 项目
- [x] **M2**：理解 Controller-Service-Entity 三层架构
- [x] **M3**：掌握基本类型 vs 包装类
- [x] **M4**：掌握流程控制（if/switch/for/while）
- [x] **M5**：掌握面向对象（继承、多态、接口、抽象类）
- [x] **M6**：完成 Java 核心语法学习（异常处理、集合框架）
- [x] **M7**：掌握 Stream API 和 Lambda 表达式
- [x] **M8**：连接 MySQL 数据库
- [x] **M9**：完成 MyBatis 增删改查
- [x] **M10**：Spring Boot 进阶（统一返回✅、异常处理✅、参数校验✅）