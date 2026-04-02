package com.example.demo;

import org.apache.ibatis.annotations.*;
import java.util.List;

/**
 * 用户 Mapper 接口
 * 这里的方法会自动映射到 SQL
 */
@Mapper
public interface UserMapper {

    /**
     * 查询所有用户
     * @Select 表示查询，自动映射到 SQL
     */
    @Select("SELECT * FROM user")
    List<User> findAll();

    /**
     * 根据 ID 查询用户
     * #{id} 是占位符，防止 SQL 注入
     */
    @Select("SELECT * FROM user WHERE id = #{id}")
    User findById(Long id);

    /**
     * 插入用户
     * @Options(useGeneratedKeys=true) 返回自增主键
     */
    @Insert("INSERT INTO user(name, email, password, role) VALUES(#{name}, #{email}, #{password}, #{role})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    /**
     * 更新用户
     */
    @Update("UPDATE user SET name=#{name}, email=#{email} WHERE id=#{id}")
    int update(User user);

    /**
     * 删除用户
     */
    @Delete("DELETE FROM user WHERE id = #{id}")
    int delete(Long id);

    /**
     * 根据名称查询用户
     */
    @Select("SELECT * FROM user WHERE name like CONCAT('%', #{name}, '%')")
    List<User> findByNameLike(String name);

    /**
     * 根据用户名精确查询（用于登录检查）
     */
    @Select("SELECT * FROM user WHERE name = #{name}")
    User findByUsername(String name);

    /**
     * 修改密码
     */
    @Update("UPDATE user SET password = #{password} WHERE id = #{id}")
    int updatePassword(Long id, String password);

    /**
     * 更新 Refresh Token
     */
    @Update("UPDATE user SET refresh_token = #{refreshToken} WHERE id = #{id}")
    int updateRefreshToken(Long id, String refreshToken);
}