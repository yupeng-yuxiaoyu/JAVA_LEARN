package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 应用启动类
 * @SpringBootApplication 是一个组合注解，相当于：
 * - @Configuration      : 标记这是一个配置类
 * - @EnableAutoConfiguration : 启用自动配置
 * - @ComponentScan     : 自动扫描当前包及子包下的组件
 */
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        // 启动 Spring Boot 应用
        SpringApplication.run(DemoApplication.class, args);
        System.out.println("🚀 Spring Boot 应用启动成功！");
        System.out.println("📖 访问 http://localhost:8080/api/users 查看效果");
    }
}
