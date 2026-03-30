/**
 * Java 基础语法 - 第1课：变量与类型
 *
 * 学习目标：
 * 1. 理解 Java 的基本类型和包装类
 * 2. 掌握变量声明和初始化
 * 3. 理解类型转换
 */
public class Lesson01_Variables {

    public static void main(String[] args) {
        // ========================================
        // 1. 基本数据类型（Primitive Types）
        // ========================================

        // 整数类型
        byte b = 127;           // 1字节，范围：-128 ~ 127
        short s = 32767;        // 2字节，范围：-32768 ~ 32767
        int i = 2147483647;     // 4字节，最常用（默认整数类型）
        long l = 9223372036854775807L;  // 8字节，需要加 L 后缀

        // 浮点类型
        float f = 3.14f;        // 4字节，需要加 f 后缀
        double d = 3.14159265359;  // 8字节，更精确（默认浮点类型）

        // 字符类型
        char c = 'A';           // 2字节，单引号，存一个字符

        // 布尔类型
        boolean flag = true;    // true 或 false（不能是 0 或 1）

        System.out.println("=== 基本类型 ===");
        System.out.println("int: " + i);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + flag);

        // ========================================
        // 2. 包装类（Wrapper Classes）
        // ========================================
        // 基本类型不是对象，有时候需要对象（如集合中）
        // 每个基本类型都有对应的包装类

        Integer intObj = 100;           // int 的包装类
        Double doubleObj = 3.14;        // double 的包装类
        Boolean boolObj = true;         // boolean 的包装类
        Character charObj = 'B';        // char 的包装类

        // 自动装箱（Autoboxing）：基本类型 → 包装类
        Integer boxed = 10;  // 自动装箱

        // 自动拆箱（Unboxing）：包装类 → 基本类型
        int unboxed = boxed;  // 自动拆箱

        System.out.println("\n=== 包装类 ===");
        System.out.println("Integer对象: " + intObj);

        // 包装类的实用方法
        String numStr = "123";
        int parsed = Integer.parseInt(numStr);  // 字符串转整数
        System.out.println("字符串转整数: " + parsed);

        // ========================================
        // 3. 引用类型（Reference Types）
        // ========================================

        // String 是类，不是基本类型
        String name = "张三";  // 双引号

        // 数组也是对象
        int[] numbers = {1, 2, 3, 4, 5};

        System.out.println("\n=== 引用类型 ===");
        System.out.println("String: " + name);
        System.out.println("数组长度: " + numbers.length);

        // ========================================
        // 4. 类型转换
        // ========================================

        System.out.println("\n=== 类型转换 ===");

        // 自动类型转换（小 → 大）
        int small = 100;
        long big = small;  // 自动转换，安全
        System.out.println("自动转换 int→long: " + big);

        // 强制类型转换（大 → 小）
        double pi = 3.99;
        int truncated = (int) pi;  // 截断小数部分，结果为 3
        System.out.println("强制转换 double→int: " + truncated);

        // 注意：大转小可能丢失精度或溢出
        int large = 128;
        byte overflow = (byte) large;  // 溢出！byte 最大是 127
        System.out.println("溢出示例 128→byte: " + overflow);  // 结果是 -128

        // 字符串与其他类型转换
        String str = String.valueOf(100);  // 数字转字符串
        int num = Integer.parseInt("200");  // 字符串转数字
        System.out.println("字符串转数字: " + num);
    }
}
