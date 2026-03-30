/**
 * Java 基础语法 - 第5课：异常处理
 *
 * 学习目标：
 * 1. 掌握 try-catch-finally 语法
 * 2. 理解 Checked vs Unchecked 异常
 * 3. 掌握 throw 和 throws 关键字
 * 4. 了解自定义异常
 */
public class Lesson05_Exception {

    public static void main(String[] args) {
        System.out.println("=== 1. try-catch 基本用法 ===\n");

        basicTryCatch();

        System.out.println("\n=== 2. try-catch-finally ===\n");

        tryCatchFinally();

        System.out.println("\n=== 3. 多个 catch 块 ===\n");

        multipleCatch();

        System.out.println("\n=== 4. Checked vs Unchecked 异常 ===\n");

        checkedVsUnchecked();

        System.out.println("\n=== 5. throw 抛出异常 ===\n");

        try {
            throwExample();
        } catch (IllegalArgumentException e) {
            System.out.println("捕获异常：" + e.getMessage());
        }

        System.out.println("\n=== 6. throws 声明异常 ===\n");

        try {
            throwsExample(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("捕获异常：" + e.getMessage());
        }

        System.out.println("\n=== 7. 自定义异常 ===\n");

        customException();

        System.out.println("\n=== 8. 实际应用场景 ===\n");

        practicalExample();
    }

    // 1. 基本 try-catch
    static void basicTryCatch() {
        try {
            int result = 10 / 0;  // 算术异常
            System.out.println("这行不会执行");
        } catch (ArithmeticException e) {
            System.out.println("捕获到异常：" + e.getMessage());
        }
        System.out.println("程序继续执行...");
    }

    // 2. try-catch-finally
    static void tryCatchFinally() {
        try {
            System.out.println("try 块执行");
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("catch 块执行");
        } finally {
            // finally 无论是否异常都会执行
            // 常用于释放资源（关闭文件、数据库连接等）
            System.out.println("finally 块执行（一定会执行）");
        }
    }

    // 3. 多个 catch 块
    static void multipleCatch() {
        try {
            int[] arr = {1, 2, 3};
            // arr[5] = 10;  // 数组越界
            String s = null;
            s.length();  // 空指针
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("数组越界：" + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("空指针异常：" + e.getMessage());
        } catch (Exception e) {
            // Exception 是所有异常的父类，放在最后兜底
            System.out.println("其他异常：" + e.getMessage());
        }
    }

    // 4. Checked vs Unchecked 异常
    static void checkedVsUnchecked() {
        System.out.println("Java 异常分类：");
        System.out.println("");
        System.out.println("Throwable");
        System.out.println("├── Error（错误，程序无法处理）");
        System.out.println("│   └── OutOfMemoryError, StackOverflowError");
        System.out.println("└── Exception（异常，程序可以处理）");
        System.out.println("    ├── Checked Exception（受检异常）");
        System.out.println("    │   └── IOException, SQLException");
        System.out.println("    │   → 必须用 try-catch 或 throws 处理");
        System.out.println("    └── Unchecked Exception（运行时异常）");
        System.out.println("        └── NullPointerException, ArithmeticException");
        System.out.println("        → 可选处理，编译器不强制");
    }

    // 5. throw：主动抛出异常
    static void throwExample() {
        int age = -5;

        if (age < 0) {
            // 主动抛出异常
            throw new IllegalArgumentException("年龄不能为负数");
        }
        System.out.println("年龄验证通过：" + age);
    }

    // 6. throws：声明方法可能抛出的异常
    static void throwsExample(int value) throws IllegalArgumentException {
        if (value < 0) {
            throw new IllegalArgumentException("值不能为负数");
        }
        System.out.println("值验证通过：" + value);
    }

    // 7. 自定义异常
    static void customException() {
        try {
            validateUser("", 15);
        } catch (UserValidationException e) {
            System.out.println("用户验证失败：" + e.getMessage());
        }
    }

    static void validateUser(String username, int age) throws UserValidationException {
        if (username == null || username.isEmpty()) {
            throw new UserValidationException("用户名不能为空");
        }
        if (age < 18) {
            throw new UserValidationException("年龄必须满18岁");
        }
        System.out.println("用户验证通过");
    }

    // 8. 实际应用场景
    static void practicalExample() {
        System.out.println("模拟用户注册流程：");
        System.out.println("");

        // 场景：注册用户
        registerUser("张三", "zhangsan@email.com", "123456");
        System.out.println("");
        registerUser("", "test@email.com", "123");  // 会失败
    }

    static void registerUser(String name, String email, String password) {
        try {
            // 参数校验
            if (name == null || name.isEmpty()) {
                throw new IllegalArgumentException("用户名不能为空");
            }
            if (password.length() < 6) {
                throw new IllegalArgumentException("密码至少6位");
            }

            // 模拟保存到数据库
            System.out.println("✅ 用户注册成功：" + name);

        } catch (IllegalArgumentException e) {
            System.out.println("❌ 注册失败：" + e.getMessage());
        } finally {
            System.out.println("注册流程结束");
        }
    }
}

/**
 * 自定义异常类
 * 继承 Exception → Checked Exception（必须处理）
 * 继承 RuntimeException → Unchecked Exception（可选处理）
 */
class UserValidationException extends Exception {

    public UserValidationException(String message) {
        super(message);
    }
}