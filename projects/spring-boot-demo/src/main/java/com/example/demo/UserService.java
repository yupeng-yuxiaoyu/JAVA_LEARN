package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 用户服务层 - 内存版本（保留作为对比）
 */
@Service("memoryUserService")
public class UserService {

    private final List<User> users = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public UserService() {
        // 初始化测试数据
        User u1 = new User();
        u1.setId(counter.getAndIncrement());
        u1.setName("张三");
        u1.setEmail("zhangsan@example.com");
        users.add(u1);

        User u2 = new User();
        u2.setId(counter.getAndIncrement());
        u2.setName("李四");
        u2.setEmail("lisi@example.com");
        users.add(u2);

        User u3 = new User();
        u3.setId(counter.getAndIncrement());
        u3.setName("王五");
        u3.setEmail("wangwu@example.com");
        users.add(u3);
    }

    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    public User findById(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public User create(User user) {
        user.setId(counter.getAndIncrement());
        users.add(user);
        return user;
    }

    public User update(Long id, User newUser) {
        User existingUser = findById(id);
        if (existingUser != null) {
            existingUser.setName(newUser.getName());
            existingUser.setEmail(newUser.getEmail());
        }
        return existingUser;
    }

    public boolean delete(Long id) {
        return users.removeIf(user -> user.getId().equals(id));
    }
}