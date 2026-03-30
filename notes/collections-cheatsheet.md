# Java 集合框架方法速查表

## 一、List 常用方法

```java
List<String> list = new ArrayList<>();
```

| 方法 | 说明 | 示例 |
|------|------|------|
| `add(e)` | 添加元素 | `list.add("A")` |
| `add(index, e)` | 指定位置插入 | `list.add(0, "A")` |
| `get(index)` | 按索引获取 | `list.get(0)` |
| `set(index, e)` | 替换指定位置元素 | `list.set(0, "B")` |
| `remove(index)` | 按索引删除 | `list.remove(0)` |
| `remove(e)` | 删除首个匹配元素 | `list.remove("A")` |
| `contains(e)` | 是否包含 | `list.contains("A")` |
| `indexOf(e)` | 首次出现的索引 | `list.indexOf("A")` |
| `size()` | 元素个数 | `list.size()` |
| `isEmpty()` | 是否为空 | `list.isEmpty()` |
| `clear()` | 清空 | `list.clear()` |
| `addAll(collection)` | 批量添加 | `list.addAll(otherList)` |

---

## 二、Set 常用方法

```java
Set<String> set = new HashSet<>();
```

| 方法 | 说明 | 示例 |
|------|------|------|
| `add(e)` | 添加元素（重复返回 false）| `set.add("A")` |
| `remove(e)` | 删除元素 | `set.remove("A")` |
| `contains(e)` | 是否包含 | `set.contains("A")` |
| `size()` | 元素个数 | `set.size()` |
| `isEmpty()` | 是否为空 | `set.isEmpty()` |
| `clear()` | 清空 | `set.clear()` |
| `addAll(collection)` | 批量添加（并集）| `set.addAll(otherSet)` |
| `retainAll(collection)` | 交集 | `set.retainAll(otherSet)` |
| `removeAll(collection)` | 差集 | `set.removeAll(otherSet)` |

---

## 三、Map 常用方法

```java
Map<String, Integer> map = new HashMap<>();
```

| 方法 | 说明 | 示例 |
|------|------|------|
| `put(k, v)` | 添加/覆盖键值对 | `map.put("A", 1)` |
| `get(k)` | 根据 key 获取 value | `map.get("A")` |
| `getOrDefault(k, default)` | 获取或默认值 | `map.getOrDefault("A", 0)` |
| `remove(k)` | 删除键值对 | `map.remove("A")` |
| `containsKey(k)` | 是否包含 key | `map.containsKey("A")` |
| `containsValue(v)` | 是否包含 value | `map.containsValue(1)` |
| `keySet()` | 获取所有 key | `map.keySet()` |
| `values()` | 获取所有 value | `map.values()` |
| `entrySet()` | 获取所有键值对 | `map.entrySet()` |
| `size()` | 元素个数 | `map.size()` |
| `isEmpty()` | 是否为空 | `map.isEmpty()` |
| `clear()` | 清空 | `map.clear()` |
| `putAll(map)` | 批量添加 | `map.putAll(otherMap)` |
| `putIfAbsent(k, v)` | key 不存在才添加 | `map.putIfAbsent("A", 1)` |
| `replace(k, v)` | 替换已存在的值 | `map.replace("A", 2)` |
| `merge(k, v, function)` | 合并值 | `map.merge("A", 1, Integer::sum)` |

---

## 四、对比总结

| 操作 | List | Set | Map |
|------|------|-----|-----|
| 添加 | `add(e)` / `add(i, e)` | `add(e)` | `put(k, v)` |
| 获取 | `get(i)` | 无索引 | `get(k)` |
| 删除 | `remove(i)` / `remove(e)` | `remove(e)` | `remove(k)` |
| 查找 | `contains(e)` / `indexOf(e)` | `contains(e)` | `containsKey(k)` |
| 遍历 | for 循环 / for-each | for-each | `keySet()` / `entrySet()` |
| 长度 | `size()` | `size()` | `size()` |

---

## 五、遍历方式

### List

```java
// 方式1：普通 for 循环
for (int i = 0; i < list.size(); i++) {
    System.out.println(list.get(i));
}

// 方式2：增强 for 循环
for (String s : list) {
    System.out.println(s);
}
```

### Set

```java
for (String s : set) {
    System.out.println(s);
}
```

### Map

```java
// 方式1：遍历 key
for (String key : map.keySet()) {
    System.out.println(key + "=" + map.get(key));
}

// 方式2：遍历 entry（推荐）
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    System.out.println(entry.getKey() + "=" + entry.getValue());
}
```

---

## 六、如何选择集合

| 需求 | 推荐集合 |
|------|---------|
| 按位置访问、允许重复 | `ArrayList` |
| 频繁在头部插入/删除 | `LinkedList` |
| 去重、判断存在 | `HashSet` |
| 去重且需要排序 | `TreeSet` |
| 键值对存储、快速查找 | `HashMap` |
| 键值对且需要排序 | `TreeMap` |
| 需要保证插入顺序 | `LinkedHashMap` / `LinkedHashSet` |