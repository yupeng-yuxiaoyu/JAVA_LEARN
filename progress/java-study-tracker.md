# Java 学习进度追踪

**最后更新：** 2026-04-02

---

## 📊 总体进度概览

| 知识领域 | 权重 | 进度 | 状态 |
|---------|------|------|------|
| A. Java 基础与核心 | 20% | 95% | 🟡 进行中 |
| B. 数据库与持久化 | 20% | 15% | 🟡 进行中 |
| C. 主流开发框架 (Spring) | 35% | 65% | 🟡 进行中 |
| D. 分布式与微服务架构 | 15% | 0% | ⏳ 未开始 |
| E. 工程化与工具 | 5% | 70% | 🟡 进行中 |
| F. 项目实战与架构设计 | 5% | 15% | 🟡 进行中 |

**总体进度：** ~55%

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
| C.5 Spring Security Filter Chain | 2026-03-31 | 中高 | 类似中间件、请求拦截原理、SecurityFilterChain配置 |
| C.5 BCrypt 密码加密 | 2026-03-31 | 高 | 单向加密、自动加盐、慢哈希防破解 |
| C.5 登录认证实现 | 2026-03-31 | 中 | UserDetailsService、AuthenticationManager、Session管理 |
| C.5 获取当前登录用户 | 2026-03-31 | 中 | SecurityContextHolder、ThreadLocal存储 |
| C.5 自定义业务异常 | 2026-03-31 | 高 | BusinessException、错误码设计、统一异常处理 |
| C.5 敏感数据过滤 | 2026-03-31 | 高 | @JsonIgnore、序列化时自动忽略密码 |
| C.5 REST API 安全配置 | 2026-03-31 | 中 | 禁用CSRF、未认证返回401而非跳转 |
| C.5 登出接口实现 | 2026-04-02 | 高 | request.logout()、Session清除原理 |
| C.5 改密码功能 | 2026-04-02 | 高 | BCrypt matches验证、旧密码校验 |
| C.5 权限控制基础 | 2026-04-02 | 高 | role字段、@PreAuthorize、hasRole表达式 |
| C.5 AccessDeniedException处理 | 2026-04-02 | 高 | 403响应、全局异常处理扩展 |
| C.5 JWT Token 认证 | 2026-04-02 | 高 | accessToken/refreshToken、无状态认证 |
| C.5 JWT 过滤器 | 2026-04-02 | 高 | JwtAuthenticationFilter、Bearer Token解析 |
| C.5 JWT 登出与刷新 | 2026-04-02 | 高 | refreshToken存储、注销机制 |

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
| E.1 Maven 进阶 | 2026-03-31 | 中高 | 依赖管理、构建生命周期、mvn package |
| E.3 Java 版本管理 (jenv) | 2026-03-23 | 高 | jenv 插件配置、export 插件启用、切换 Java 17 |
| E.4 DevTools 热重启 | 2026-03-31 | 高 | spring-boot-devtools、开发时自动重启 |
| E.5 数据库可视化工具 | 2026-03-31 | 中 | DBeaver安装、MySQL连接配置 |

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
| （暂无） | - | - | - |

### 中优先级

| 缺口 | 严重程度 | 说明 | 计划解决 |
|------|---------|------|---------|
| Spring 原理深入 | 中 | IoC、AOP 原理 | 基础语法完成后 |
| 多线程基础 | 中 | 线程创建、同步机制 | 后期学习 |
| JWT Token 认证 | 中 | 前后端分离常用方式 | Session 掌握后 |
| 多角色权限设计 | 中 | 多表关联、复杂权限 | 单角色掌握后 |

### 低优先级

| 缺口 | 严重程度 | 说明 | 计划解决 |
|------|---------|------|---------|
| JVM 基础 | 低 | 内存模型、GC | 后期深入学习 |

### ✅ 最近已解决

| 缺口 | 解决日期 | 解决方式 |
|------|---------|---------|
| Spring Security 登录认证 | 2026-03-31 | 实现完整登录流程、Session管理、获取用户 |
| Spring Security 权限控制 | 2026-04-02 | role字段、@PreAuthorize、AccessDeniedException处理 |
| JWT Token 认证 | 2026-04-02 | JwtService、JwtAuthenticationFilter、refreshToken机制 |

---

## 📅 学习计划

### 下次 session
1. **Spring Boot + MyBatis 深入**
   - 动态 SQL（@SelectProvider、XML 配置）
   - 分页查询实现
   - 复杂关联查询

### 后续 session
- 多角色权限设计（多表关联）
- 完整用户管理功能实战
- 项目部署与 CI/CD

---

## 📝 已创建项目/文件

| 项目/文件 | 路径 | 说明 |
|----------|------|------|
| spring-boot-demo | `/projects/spring-boot-demo` | Spring Boot 项目，用户管理 REST API |
| UserCreateDTO | `.../UserCreateDTO.java` | 创建用户 DTO，带校验注解 |
| ChangePasswordDTO | `.../ChangePasswordDTO.java` | 改密码 DTO（练习） |
| SecurityConfig | `.../SecurityConfig.java` | Spring Security 配置类 |
| BusinessException | `.../BusinessException.java` | 自定义业务异常 |
| RegisterDTO | `.../RegisterDTO.java` | 注册 DTO |
| LoginDTO | `.../LoginDTO.java` | 登录 DTO |
| AuthService | `.../AuthService.java` | 认证服务（注册逻辑） |
| AuthController | `.../AuthController.java` | 认证接口（注册/登录/获取用户/登出/改密码） |
| CustomUserDetailsService | `.../CustomUserDetailsService.java` | 用户详情服务，从数据库加载角色 |
| JwtService | `.../JwtService.java` | JWT 工具类（生成、验证、解析 Token） |
| JwtAuthenticationFilter | `.../JwtAuthenticationFilter.java` | JWT 认证过滤器 |
| TokenResponse | `.../TokenResponse.java` | Token 响应对象 |
| TokenRefreshRequest | `.../TokenRefreshRequest.java` | Token 刷新请求对象 |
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
- [x] **M11**：完成 Spring Security 登录认证（注册✅、登录✅、Session管理✅）
- [x] **M12**：完成 Spring Security 进阶（登出✅、改密码✅、权限控制✅）
- [x] **M13**：完成 JWT Token 认证（登录✅、访问✅、刷新✅、登出✅）