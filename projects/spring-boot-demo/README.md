# Spring Boot Demo - 用户管理 API

第一个 Spring Boot 3.x 项目，对比 NestJS 学习。

## 📁 项目结构

```
spring-boot-demo/
├── pom.xml                          # Maven 配置文件（类似 package.json）
├── README.md
└── src/
    └── main/
        └── java/
            └── com/example/demo/
                ├── DemoApplication.java    # 应用入口（类似 main.ts）
                ├── User.java               # 实体类
                ├── UserService.java        # 业务逻辑层（类似 NestJS service）
                └── UserController.java     # 控制器层（类似 NestJS controller）
```

## 🚀 运行项目

### 方式 1：使用 Maven
```bash
# 在项目目录下
./mvnw spring-boot:run

# 或者如果你本地装了 Maven
mvn spring-boot:run
```

### 方式 2：打包后运行
```bash
# 打包
./mvnw clean package

# 运行
java -jar target/spring-boot-demo-1.0.0.jar
```

## 📡 API 接口

启动后访问：`http://localhost:8080`

| 方法 | 路径 | 说明 | 请求体示例 |
|-----|------|------|-----------|
| GET | /api/users | 获取所有用户 | - |
| GET | /api/users/1 | 获取 ID 为 1 的用户 | - |
| POST | /api/users | 创建用户 | `{"name": "张三", "email": "zs@example.com"}` |
| PUT | /api/users/1 | 更新用户 | `{"name": "张三新名字", "email": "new@example.com"}` |
| DELETE | /api/users/1 | 删除用户 | - |

## 🔍 NestJS vs Spring Boot 对比

| 概念 | NestJS (TypeScript) | Spring Boot (Java) |
|------|---------------------|-------------------|
| 入口文件 | `main.ts` | `DemoApplication.java` |
| 启动装饰器 | `NestFactory.create()` | `@SpringBootApplication` |
| 控制器 | `@Controller()` | `@RestController` |
| 路由 | `@Get(), @Post()` | `@GetMapping, @PostMapping` |
| 路径参数 | `@Param('id')` | `@PathVariable` |
| 请求体 | `@Body()` | `@RequestBody` |
| 服务层 | `@Injectable()` | `@Service` |
| 依赖注入 | 构造函数注入 | 构造函数注入 |

## 📚 学习要点

1. **实体类**：Java 需要写 getter/setter，TS 不需要
2. **接口返回**：Spring 自动把对象转成 JSON
3. **依赖注入**：和 NestJS 一样通过构造函数注入
4. **注解**：Java 用 `@` 开头的注解，和 TS 装饰器类似
