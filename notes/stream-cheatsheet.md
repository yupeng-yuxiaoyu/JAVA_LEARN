# Java Stream API 速查表

## 一、创建 Stream

```java
// 从集合创建
List<String> list = new ArrayList<>();
Stream<String> stream = list.stream();

// 从数组创建
String[] arr = {"a", "b", "c"};
Stream<String> stream = Arrays.stream(arr);

// 直接创建
Stream<String> stream = Stream.of("a", "b", "c");

// 无限流（需要 limit 限制）
Stream<Integer> stream = Stream.iterate(0, n -> n + 1).limit(10);
```

---

## 二、中间操作

| 方法 | 说明 | 示例 |
|------|------|------|
| `filter` | 过滤 | `.filter(s -> s.length() > 3)` |
| `map` | 转换 | `.map(String::toUpperCase)` |
| `flatMap` | 扁平化 | `.flatMap(list -> list.stream())` |
| `sorted` | 排序 | `.sorted()` / `.sorted(Comparator.reverseOrder())` |
| `distinct` | 去重 | `.distinct()` |
| `limit` | 取前n个 | `.limit(5)` |
| `skip` | 跳过前n个 | `.skip(5)` |
| `peek` | 查看元素（调试用）| `.peek(System.out::println)` |

---

## 三、终端操作

| 方法 | 说明 | 示例 |
|------|------|------|
| `collect` | 收集结果 | `.collect(Collectors.toList())` |
| `forEach` | 遍历 | `.forEach(System.out::println)` |
| `count` | 计数 | `.count()` |
| `anyMatch` | 任一匹配 | `.anyMatch(s -> s.startsWith("A"))` |
| `allMatch` | 全部匹配 | `.allMatch(s -> s.length() > 0)` |
| `noneMatch` | 都不匹配 | `.noneMatch(s -> s.isEmpty())` |
| `findFirst` | 找第一个 | `.findFirst().orElse(null)` |
| `findAny` | 找任意一个 | `.findAny().orElse(null)` |
| `reduce` | 归约 | `.reduce(0, Integer::sum)` |
| `min/max` | 最小/最大 | `.max(Comparator.naturalOrder())` |

---

## 四、Collectors 常用方法

```java
// 收集为 List
.collect(Collectors.toList())

// 收集为 Set
.collect(Collectors.toSet())

// 收集为 Map
.collect(Collectors.toMap(Student::getId, Student::getName))

// 分组
.collect(Collectors.groupingBy(Student::getClassName))

// 分组并统计
.collect(Collectors.groupingBy(Student::getClassName, Collectors.counting()))

// 分组并求平均
.collect(Collectors.groupingBy(Student::getClassName, Collectors.averagingInt(Student::getScore)))

// 拼接字符串
.collect(Collectors.joining(", "))  // "a, b, c"

// 求和
.collect(Collectors.summingInt(Student::getScore))
```

---

## 五、常用 Comparator

```java
// 升序
.sorted(Comparator.comparing(Student::getScore))

// 降序
.sorted(Comparator.comparing(Student::getScore).reversed())

// 多字段排序
.sorted(Comparator.comparing(Student::getScore)
    .thenComparing(Student::getName))

// 自然顺序
.sorted(Comparator.naturalOrder())

// 逆序
.sorted(Comparator.reverseOrder())
```

---

## 六、方法引用

| Lambda | 方法引用 |
|--------|---------|
| `s -> s.getName()` | `Student::getName` |
| `s -> System.out.println(s)` | `System.out::println` |
| `s -> new Student(s)` | `Student::new` |
| `s -> s.toUpperCase()` | `String::toUpperCase` |
| `(a, b) -> a.compareTo(b)` | `String::compareTo` |

---

## 七、典型用法示例

```java
List<Student> students = ...;

// 过滤 + 提取字段
List<String> names = students.stream()
    .filter(s -> s.getScore() >= 60)
    .map(Student::getName)
    .collect(Collectors.toList());

// 排序 + 分页
List<Student> page = students.stream()
    .sorted(Comparator.comparing(Student::getScore).reversed())
    .skip(10)  // 第2页
    .limit(10)
    .collect(Collectors.toList());

// 分组统计
Map<String, Long> countByClass = students.stream()
    .collect(Collectors.groupingBy(Student::getClassName, Collectors.counting()));

// 判断是否存在
boolean hasPerfect = students.stream()
    .anyMatch(s -> s.getScore() == 100);

// 列表转 Map
Map<Integer, Student> map = students.stream()
    .collect(Collectors.toMap(Student::getId, s -> s));
```

---

## 八、Stream vs 循环

```java
// 传统循环
List<String> names = new ArrayList<>();
for (Student s : students) {
    if (s.getScore() >= 60) {
        names.add(s.getName());
    }
}

// Stream（推荐）
List<String> names = students.stream()
    .filter(s -> s.getScore() >= 60)
    .map(Student::getName)
    .collect(Collectors.toList());
```