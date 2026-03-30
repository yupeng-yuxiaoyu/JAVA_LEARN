# 会话记录 - 2026-03-23

## 会话概述

- **日期**：2026-03-23
- **时长**：约 90 分钟
- **形式**：互动教学 + 编程练习
- **主要主题**：异常处理复习、集合框架入门、Stream API、Lambda 表达式

---

## 学习内容

### 1. 异常处理复习

**try-finally 执行顺序：**
- finally 总是执行（除非 JVM 崩溃或 System.exit()）
- try 中 return 前执行 finally，但返回值已保存
- finally 中的 return 会覆盖 try/catch 的返回值（不推荐）
- finally 中的 return 会吞掉异常（不推荐）

**finally 最佳用途：**
- 资源释放（关闭文件、数据库连接）
- 日志记录、锁释放
- try-with-resources 语法（Java 7+）

### 2. 集合框架

**List（ArrayList）：** 有序、可重复、O(1)随机访问、O(n)中间插入
**Map（HashMap）：** 键值对、O(1)查找、链表法处理冲突、红黑树优化
**Set（HashSet）：** 无序、不可重复、去重

**关键点：** 自定义类作为 Map key 或放入 Set，必须重写 hashCode() 和 equals()

### 3. Java 环境升级

- 从 Java 8 升级到 Java 17（LTS）
- 了解 Java 17 新特性：var、文本块、Records、switch 表达式

### 4. Lambda 表达式

**语法：** `(参数) -> { 方法体 }`

```java
// 完整写法
(String s) -> { return s.length(); }

// 简化写法
s -> s.length()
```

**对比 JavaScript：** `=>` 变成 `->`

### 5. Stream API

**中间操作：** filter、map、sorted、limit、skip、distinct
**终端操作：** collect、forEach、count、anyMatch、allMatch

```java
List<String> names = students.stream()
    .filter(s -> s.getScore() >= 80)
    .sorted(Comparator.comparing(Student::getName))
    .map(Student::getName)
    .collect(Collectors.toList());
```

**方法引用：** `Student::getName` 等价于 `s -> s.getName()`

**分组统计：**
```java
Map<String, Long> countByClass = students.stream()
    .collect(Collectors.groupingBy(Student::getClassName, Collectors.counting()));
```

---

## 编程练习

**练习1：学生成绩管理系统**
- 使用 `Map<Integer, Student>` 存储
- 功能：添加、查找、排序、统计平均分
- 文件：`/JAVA/basics/test/StudentManager.java`

**练习2：Stream API 综合练习**
- filter/map/sorted/collect 操作
- groupingBy 分组统计
- toMap 列表转 Map
- anyMatch 条件判断
- 文件：`/JAVA/basics/test/StreamPractice.java`

---

## 学生表现

- **理解速度**：快，与 JavaScript 类比帮助理解
- **代码能力**：良好，能独立完成练习
- **易错点**：
  - 变量赋值遗漏（Stream 结果未赋值）
  - 变量声明顺序错误
  - String 用 size() 而非 length()

---

## 已掌握主题

| 主题 | 信心水平 |
|------|---------|
| try-finally 执行顺序 | 高 |
| ArrayList/HashMap/HashSet | 高 |
| Lambda 表达式 | 高 |
| Stream 常用操作 | 高 |
| Collectors 工具类 | 高 |

---

## 后续计划

1. 数据库基础 + MySQL 安装
2. MyBatis 框架
3. Spring Boot 连接数据库