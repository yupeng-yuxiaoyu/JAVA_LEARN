/**
 * Java 基础语法 - 第3课：继承与多态
 *
 * 学习目标：
 * 1. 理解继承（extends）的作用
 * 2. 掌握方法重写（@Override）
 * 3. 理解多态的概念
 */
public class Lesson03_Inheritance {

    public static void main(String[] args) {
        System.out.println("=== 1. 基本继承 ===\n");

        // 创建普通用户
        User user = new User("张三", "zhangsan@email.com");
        user.showInfo();
        user.login();

        System.out.println("\n--- 分割线 ---\n");

        // 创建 VIP 用户
        VipUser vip = new VipUser("李四", "lisi@email.com", 1500);
        vip.showInfo();      // 继承自父类
        vip.login();         // 重写过的方法
        vip.usePoints();     // VIP 特有方法

        System.out.println("\n--- 分割线 ---\n");

        // 创建管理员
        Admin admin = new Admin("王五", "wangwu@email.com", "超级管理员");
        admin.showInfo();    // 继承自父类
        admin.login();       // 重写过的方法
        admin.banUser();     // 管理员特有方法

        System.out.println("\n=== 2. 多态演示 ===\n");

        // 多态：父类引用指向子类对象
        User user1 = new User("用户A", "a@email.com");
        User user2 = new VipUser("用户B", "b@email.com", 500);
        User user3 = new Admin("用户C", "c@email.com", "普通管理员");

        // 同样的方法调用，不同的行为
        user1.login();
        user2.login();  // 实际调用 VipUser 的 login()
        user3.login();  // 实际调用 Admin 的 login()

        System.out.println("\n=== 3. 多态的实际应用 ===\n");

        // 场景：批量处理不同类型的用户
        User[] users = {
            new User("普通用户", "normal@email.com"),
            new VipUser("VIP用户", "vip@email.com", 1000),
            new Admin("管理员", "admin@email.com", "系统管理员")
        };

        // 统一处理，但各有各的行为
        for (User u : users) {
            u.login();  // 多态：自动调用对应子类的 login()
        }

        System.out.println("\n=== 4. 类型判断与转换 ===\n");

        User maybeVip = new VipUser("测试用户", "test@email.com", 300);

        // instanceof 判断实际类型
        if (maybeVip instanceof VipUser) {
            System.out.println("这是一个 VIP 用户");
            // 向下转型，才能调用 VipUser 特有方法
            VipUser vipUser = (VipUser) maybeVip;
            vipUser.usePoints();
            System.out.println("积分余额：" + vipUser.getPoints());
        }
    }
}

/**
 * 父类：普通用户
 */
class User {
    // 父类定义的属性，子类自动继承
    private String name;
    private String email;

    // 构造函数
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // getter 方法
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // 显示用户信息
    public void showInfo() {
        System.out.println("用户名：" + name);
        System.out.println("邮箱：" + email);
    }

    // 登录方法
    public void login() {
        System.out.println(name + " 登录成功！");
    }
}

/**
 * 子类：VIP 用户
 * 使用 extends 继承父类
 */
class VipUser extends User {
    // 子类特有的属性
    private int points;  // 积分

    // 子类构造函数
    public VipUser(String name, String email, int points) {
        super(name, email);  // 必须先调用父类构造函数
        this.points = points;
    }

    // getter
    public int getPoints() {
        return points;
    }

    // 方法重写（Override）：修改父类的行为
    @Override
    public void login() {
        // super.login();  // 可以选择先调用父类方法
        System.out.println(getName() + " 登录成功！欢迎尊贵的 VIP 用户~");
    }

    // 子类特有方法
    public void usePoints() {
        System.out.println(getName() + " 使用积分抵扣，当前积分：" + points);
    }
}

/**
 * 子类：管理员
 */
class Admin extends User {
    private String role;  // 管理员角色

    public Admin(String name, String email, String role) {
        super(name, email);
        this.role = role;
    }

    @Override
    public void login() {
        System.out.println(getName() + "（" + role + "）登录管理后台成功！");
    }

    // 管理员特有方法
    public void banUser() {
        System.out.println(getName() + " 封禁了一个违规用户");
    }
}