package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 用户服务层
 * 现在注入 UserMapper 操作数据库
 */
@Service
public class UserMapperService {

    private final UserMapper userMapper;

    // 构造函数注入（推荐方式）
    public UserMapperService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public List<User> findAll() {
        return userMapper.findAll();
    }

    public User findById(Long id) {
        return userMapper.findById(id);
    }

    public User create(User user) {
        userMapper.insert(user);
        return user;  // insert 后 id 已自动填充
    }

    public User update(Long id, User user) {
        user.setId(id);
        int rows = userMapper.update(user);
        return rows > 0 ? user : null;
    }

    public boolean delete(Long id) {
        return userMapper.delete(id) > 0;
    }

    public List<User> findByNameLike(String name) {
        return userMapper.findByNameLike(name);
    }

    public User findByUsername(String name) {
        return userMapper.findByUsername(name);
    }

    public int updatePassword(Long id, String password) {
        return userMapper.updatePassword(id, password);
    }

    public void updateRefreshToken(Long id, String refreshToken) {
        userMapper.updateRefreshToken(id, refreshToken);
    }
}