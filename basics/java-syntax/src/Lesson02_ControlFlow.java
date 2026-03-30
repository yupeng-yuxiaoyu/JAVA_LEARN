/**
 * Java 基础语法 - 第2课：流程控制
 *
 * 学习目标：
 * 1. 掌握 if/else 条件判断
 * 2. 掌握 switch 多分支选择
 * 3. 掌握 for、while、do-while 循环
 * 4. 理解 break 和 continue
 */
public class Lesson02_ControlFlow {

    public static void main(String[] args) {
        // ========================================
        // 1. if / else if / else 条件判断
        // ========================================

        System.out.println("=== if/else 条件判断 ===");

        int age = 25;

        // 基本 if
        if (age >= 18) {
            System.out.println("成年人");
        }

        // if / else
        if (age >= 18) {
            System.out.println("成年人");
        } else {
            System.out.println("未成年人");
        }

        // if / else if / else（多分支）
        int score = 85;
        if (score >= 90) {
            System.out.println("优秀");
        } else if (score >= 80) {
            System.out.println("良好");  // 会执行这里
        } else if (score >= 60) {
            System.out.println("及格");
        } else {
            System.out.println("不及格");
        }

        // 三元运算符（简化版 if/else）
        // condition ? value_if_true : value_if_false
        String result = (age >= 18) ? "成年" : "未成年";
        System.out.println("三元运算符结果: " + result);

        // ========================================
        // 2. switch 多分支选择
        // ========================================

        System.out.println("\n=== switch 多分支 ===");

        int day = 3;

        // 传统 switch（Java 12 之前）
        switch (day) {
            case 1:
                System.out.println("星期一");
                break;  // 必须加 break，否则会"穿透"到下一个 case
            case 2:
                System.out.println("星期二");
                break;
            case 3:
                System.out.println("星期三");  // 会执行这里
                break;
            case 4:
            case 5:
                System.out.println("周四或周五");  // 多个 case 共享代码
                break;
            default:
                System.out.println("周末");
        }

        // 新 switch 表达式（Java 12+，推荐）
        // 更简洁，自动 break，可以返回值
        // 注意：需要 Java 12+，这里仅作注释展示
        // String dayName = switch (day) {
        //     case 1 -> "星期一";
        //     case 2 -> "星期二";
        //     case 3 -> "星期三";
        //     case 4, 5 -> "周四或周五";
        //     default -> "周末";
        // };
        String dayName;
        switch (day) {
            case 1: dayName = "星期一"; break;
            case 2: dayName = "星期二"; break;
            case 3: dayName = "星期三"; break;
            case 4:
            case 5: dayName = "周四或周五"; break;
            default: dayName = "周末";
        }
        System.out.println("switch 结果: " + dayName);

        // ========================================
        // 3. for 循环
        // ========================================

        System.out.println("\n=== for 循环 ===");

        // 基本 for 循环
        // for (初始化; 条件; 更新) { ... }
        System.out.print("基本for: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");  // 0 1 2 3 4
        }
        System.out.println();

        // 遍历数组
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.print("遍历数组: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        // 增强 for 循环（类似 TS 的 for...of）
        System.out.print("增强for: ");
        for (int num : numbers) {  // 读取每个元素到 num
            System.out.print(num + " ");
        }
        System.out.println();

        // ========================================
        // 4. while 和 do-while 循环
        // ========================================

        System.out.println("\n=== while 循环 ===");

        // while 循环：先判断，后执行
        int count = 0;
        while (count < 3) {
            System.out.println("while 循环: " + count);
            count++;
        }

        System.out.println("\n=== do-while 循环 ===");

        // do-while 循环：先执行，后判断（至少执行一次）
        int num = 0;
        do {
            System.out.println("do-while 循环: " + num);
            num++;
        } while (num < 3);

        // 特殊情况：条件一开始就为 false
        int x = 5;
        while (x < 3) {
            System.out.println("这不会执行");
        }

        int y = 5;
        do {
            System.out.println("但这会执行一次！y=" + y);
        } while (y < 3);

        // ========================================
        // 5. break 和 continue
        // ========================================

        System.out.println("\n=== break 和 continue ===");

        // break：跳出整个循环
        System.out.print("break 示例: ");
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                break;  // 遇到 5，直接跳出循环
            }
            System.out.print(i + " ");  // 输出: 0 1 2 3 4
        }
        System.out.println();

        // continue：跳过当前迭代，继续下一次
        System.out.print("continue 示例: ");
        for (int i = 0; i < 6; i++) {
            if (i == 3) {
                continue;  // 跳过 3
            }
            System.out.print(i + " ");  // 输出: 0 1 2 4 5
        }
        System.out.println();

        // 带标签的 break（跳出多层循环）
        System.out.println("\n带标签的 break:");
        outer:  // 标签
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == 1 && j == 1) {
                    break outer;  // 跳出外层循环
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }
    }
}
