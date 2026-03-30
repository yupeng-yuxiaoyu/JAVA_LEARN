# 学习会话记录 - 2026-03-16

## 会话概览

- **日期**：2026-03-16
- **时长**：约 2 小时
- **形式**：互动式教学
- **学生背景**：前端工程师（React/Vue），有 NestJS 经验

---

## 📝 今日学习内容

### 1. 环境搭建与配置

**完成内容：**
- ✅ 安装 jenv Java 版本管理器
- ✅ 安装 Java 17（OpenJDK）
- ✅ 配置多版本 Java 共存
- ✅ 创建第一个 Spring Boot 3.x 项目

**遇到的问题：**
- jenv 配置后 Java 17 未生效（遗留问题，下次解决）

### 2. Spring Boot 快速入门

**完成内容：**
- ✅ 创建 Maven 项目结构
- ✅ 编写 User 实体类（对比 TypeScript）
- ✅ 编写 UserService 业务层（@Service、依赖注入）
- ✅ 编写 UserController 接口层（@RestController、REST API）
- ✅ 成功运行并测试 CRUD 接口

**核心理解：**
- Controller-Service-Entity 三层架构
- 依赖注入（IoC）原理
- Spring 注解与 NestJS 装饰器对比
- 反射机制（JSON 与对象转换）

### 3. Java 核心语法 - 第一阶段

**完成内容：**
- ✅ 基本数据类型与包装类
- ✅ 类型转换（自动转换、强制转换、溢出）
- ✅ 流程控制（if/else、switch、for、while、do-while）
- ✅ break 和 continue

**代码实践：**
- Lesson01_Variables.java - 变量与类型
- Lesson02_ControlFlow.java - 流程控制

---

## ❓ 学生提问与解答

### Q1：Long 和 long 有什么区别？
**A**：Long 是包装类（对象，可为 null），long 是基本类型（不能为 null）。集合中只能放对象，所以用 Long。

### Q2：反射是什么？
**A**：运行时动态检查和操作类的能力。Spring 用反射找到 setter 方法，把 JSON 数据填充到对象中。

### Q3：为什么同包类不需要 import？
**A**：Java 规则：同 package 的类互相可见。Spring 扫描到 @Service 类后会自动创建实例并注入。

### Q4：curl 参数含义？
**A**：-X 指定 HTTP 方法，-H 添加请求头，-d 发送请求体，-v 详细模式，-s 静默模式。

---

## 🎯 理解检查回答

### 变量与类型
1. `float f = 3.14;` 问题：float 字面量需要加 f 后缀
2. 自动装箱：基本类型 → 包装类；自动拆箱：包装类 → 基本类型
3. `(int) 3.99` 结果是 3，截断小数部分
4. String 双引号任意字符，char 单引号单个字符

### 流程控制
1. switch 不加 break 会穿透（fall-through）
2. while 先判断，do-while 先执行后判断（至少执行一次）
3. continue/break 代码输出：0 1 3（跳过 2，4 时 break）

---

## 🔴 遗留问题

1. **Java 17 环境未生效**
   - jenv 已配置全局 17，但 `java -version` 仍显示 1.8
   - 已尝试修复 .zshrc，下次 session 继续解决

2. **Java 核心语法待完成**
   - 继承与多态
   - 接口与抽象类
   - 异常处理
   - 集合框架

---

## 📚 学习资源

- 项目代码：`/Users/a58/Documents/code/study/JAVA/projects/spring-boot-demo/`
- 语法练习：`/Users/a58/Documents/code/study/JAVA/basics/java-syntax/`
- API 测试命令已记录在 README.md

---

## 🎉 今日成就

- 成功搭建 Java + Spring Boot 开发环境
- 理解并运行了第一个完整的 REST API 项目
- 掌握 Java 基础语法（变量、类型、流程控制）
- 理解反射、依赖注入等核心概念

**下节课预告**：解决 Java 17 配置问题，完成 Java 核心语法学习
