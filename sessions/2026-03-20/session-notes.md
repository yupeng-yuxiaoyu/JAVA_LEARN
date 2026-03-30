# 学习会话记录 - 2026-03-20

## 会话概览

- **日期**：2026-03-20
- **时长**：约 1 小时
- **形式**：互动式教学
- **学生背景**：前端工程师（React/Vue），有 NestJS 经验

---

## 📝 今日学习内容

### 1. Java 17 环境问题修复

**问题**：jenv 配置了 Java 17，但 `java -version` 仍显示 1.8

**解决方案**：启用 jenv 的 `export` 和 `maven` 插件
```bash
jenv enable-plugin maven
jenv enable-plugin export
eval "$(jenv init -)"
```

**结果**：Java 17 正常生效

### 2. 继承与多态

**完成内容：**
- ✅ `extends` 继承父类
- ✅ `super` 调用父类构造函数
- ✅ `@Override` 方法重写
- ✅ 多态：父类引用指向子类对象
- ✅ `instanceof` 类型判断
- ✅ 向下转型（强制类型转换）

**代码实践：**
- Lesson03_Inheritance.java - 用户系统继承示例（User/VipUser/Admin）

**核心理解：**
- 编译期看声明类型，运行期看实际对象类型
- 多态价值：统一处理不同子类，代码解耦

### 3. 接口与抽象类

**完成内容：**
- ✅ `interface` 定义接口
- ✅ `implements` 实现接口
- ✅ 一个类可实现多个接口
- ✅ `abstract class` 抽象类
- ✅ 继承抽象类 + 实现接口的组合写法

**代码实践：**
- Lesson04_Interface.java - 支付接口、动物抽象类、老鹰组合示例

**核心理解：**
- 接口：定义"能做什么"（能力/契约）
- 抽象类：定义"是什么"（模板/父类）
- 语法顺序：`extends` 在前，`implements` 在后

### 4. 异常处理（未完成）

**已学习：**
- ✅ try-catch-finally 基本语法
- ✅ throw vs throws 区别
- ✅ Checked vs Unchecked 异常分类

**待复习：**
- 🔴 理解检查题：try-finally 执行顺序和返回值
- 🔴 自定义异常使用
- 🔴 Spring Boot 全局异常处理（后续结合框架学习）

**代码实践：**
- Lesson05_Exception.java - 异常处理示例（未完全消化）

---

## ❓ 学生提问与解答

### Q1：数组初始化为什么用 `{}` 而不是 `[]`？
**A**：`[]` 用于声明类型和访问元素，`{}` 用于初始化列出具体值。这是 Java 语法设计。

### Q2：向下转型的应用场景是什么？
**A**：多态场景下统一处理不同类型。如方法接收父类参数，内部根据实际类型做不同处理。核心价值是解耦。

### Q3：继承抽象类 + 实现接口的语法顺序？
**A**：`class A extends B implements C`，先继承后实现。学生最初写反了。

---

## 🔴 遗留问题

1. **异常处理理解检查未完成**
   - try-finally 执行顺序问题
   - 下次 session 需要重新讲解这部分

---

## 📚 已创建代码文件

| 文件 | 说明 |
|------|------|
| Lesson03_Inheritance.java | 继承与多态 |
| Lesson04_Interface.java | 接口与抽象类 |
| Lesson05_Exception.java | 异常处理（未完全消化） |

---

## 🎉 今日成就

- ✅ 解决 Java 17 环境配置问题
- ✅ 掌握继承、多态、接口、抽象类核心概念
- ✅ 理解多态的实际应用场景
- ✅ 了解异常处理基础语法

**下节课预告**：复习异常处理，继续集合框架（List、Map、Set）