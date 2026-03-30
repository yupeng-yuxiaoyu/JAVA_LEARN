/**
 * Java 基础语法 - 第4课：接口与抽象类
 *
 * 学习目标：
 * 1. 理解接口（interface）的作用
 * 2. 理解抽象类（abstract class）的作用
 * 3. 掌握两者的区别和使用场景
 */
public class Lesson04_Interface {

    public static void main(String[] args) {
        System.out.println("=== 1. 接口演示 ===\n");

        // 接口类型的引用，指向实现类对象
        PaymentService alipay = new AlipayService();
        PaymentService wechat = new WechatPayService();

        // 统一调用，不同实现
        alipay.pay(100.0);
        wechat.pay(100.0);
        wechat.refund(50.0);

        System.out.println("\n=== 2. 一个类实现多个接口 ===\n");

        // SmartUser 同时实现了两个接口
        SmartUser user = new SmartUser("张三");
        user.login();           // Loginable 接口的方法
        user.sendMessage("你好"); // Messageable 接口的方法

        // 用不同接口类型引用
        Loginable loginUser = user;
        loginUser.login();

        Messageable msgUser = user;
        msgUser.sendMessage("测试消息");

        System.out.println("\n=== 3. 抽象类演示 ===\n");

        Animal dog = new Dog("旺财");
        Animal cat = new Cat("咪咪");

        dog.eat();      // 继承的普通方法
        dog.makeSound();// 各自的实现
        dog.sleep();    // 继承的普通方法

        cat.eat();
        cat.makeSound();
        cat.sleep();

        System.out.println("\n=== 4. 继承抽象类 + 实现接口 ===\n");

        Eagle eagle = new Eagle("神雕");
        eagle.sing();  // 来自 Bird
        eagle.fly();   // 来自 Flyable

        System.out.println("\n=== 5. 接口 vs 抽象类 对比 ===\n");

        printComparison();
    }

    static void printComparison() {
        System.out.println("┌─────────────────┬────────────────────┬────────────────────┐");
        System.out.println("│      特性       │       接口         │     抽象类         │");
        System.out.println("├─────────────────┼────────────────────┼────────────────────┤");
        System.out.println("│ 关键字          │ interface          │ abstract class     │");
        System.out.println("│ 实现/继承       │ implements         │ extends            │");
        System.out.println("│ 可实现多个      │ ✅ 是              │ ❌ 否（单继承）     │");
        System.out.println("│ 有构造函数      │ ❌ 否              │ ✅ 是              │");
        System.out.println("│ 可有成员变量    │ ❌ 只有常量        │ ✅ 可以有          │");
        System.out.println("│ 可有实现方法    │ ✅ default方法     │ ✅ 可以有          │");
        System.out.println("│ 设计目的        │ 定义能做什么       │ 定义是什么         │");
        System.out.println("└─────────────────┴────────────────────┴────────────────────┘");
    }
}

// ============================================
// 接口部分
// ============================================

/**
 * 支付接口 - 定义"能做什么"（能支付）
 */
interface PaymentService {
    // 接口中的方法默认是 public abstract
    void pay(double amount);
    void refund(double amount);

    // Java 8+ 支持 default 方法（有默认实现）
    default String getServiceName() {
        return "支付服务";
    }
}

/**
 * 支付宝支付 - 实现支付接口
 */
class AlipayService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("支付宝支付：" + amount + "元");
    }

    @Override
    public void refund(double amount) {
        System.out.println("支付宝退款：" + amount + "元");
    }
}

/**
 * 微信支付 - 实现支付接口
 */
class WechatPayService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("微信支付：" + amount + "元");
    }

    @Override
    public void refund(double amount) {
        System.out.println("微信退款：" + amount + "元");
    }
}

/**
 * 登录接口
 */
interface Loginable {
    void login();
    void logout();
}

/**
 * 消息接口
 */
interface Messageable {
    void sendMessage(String msg);
}

/**
 * 一个类可以实现多个接口
 * Java 不支持多继承，但支持多实现
 */
class SmartUser implements Loginable, Messageable {
    private String name;

    public SmartUser(String name) {
        this.name = name;
    }

    // 实现 Loginable
    @Override
    public void login() {
        System.out.println(name + " 登录成功");
    }

    @Override
    public void logout() {
        System.out.println(name + " 退出登录");
    }

    // 实现 Messageable
    @Override
    public void sendMessage(String msg) {
        System.out.println(name + " 发送消息：" + msg);
    }
}

// ============================================
// 组合使用：继承抽象类 + 实现接口
// ============================================

/**
 * 飞行接口 - 一种能力
 */
interface Flyable {
    void fly();
}

/**
 * 鸟类抽象类 - 一种类别
 */
abstract class Bird {
    protected String name;
    public abstract void sing();
}

/**
 * 老鹰 - 既是鸟（is-a），又能飞（can-do）
 * 语法：extends 在前，implements 在后
 */
class Eagle extends Bird implements Flyable {

    public Eagle(String name) {
        this.name = name;
    }

    @Override
    public void fly() {
        System.out.println(name + " 在天空中翱翔");
    }

    @Override
    public void sing() {
        System.out.println(name + " 尖叫：咕咕咕！");
    }
}

// ============================================
// 抽象类部分
// ============================================

/**
 * 抽象类 - 定义"是什么"（是动物）
 * 可以有普通属性和方法，也可以有抽象方法
 */
abstract class Animal {
    protected String name;  // 子类可以访问

    // 构造函数
    public Animal(String name) {
        this.name = name;
    }

    // 普通方法：子类直接继承使用
    public void eat() {
        System.out.println(name + " 正在吃东西");
    }

    public void sleep() {
        System.out.println(name + " 正在睡觉");
    }

    // 抽象方法：子类必须实现
    public abstract void makeSound();
}

/**
 * 狗 - 继承抽象类
 */
class Dog extends Animal {
    public Dog(String name) {
        super(name);  // 调用父类构造函数
    }

    @Override
    public void makeSound() {
        System.out.println(name + "：汪汪汪！");
    }
}

/**
 * 猫 - 继承抽象类
 */
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + "：喵喵喵~");
    }
}