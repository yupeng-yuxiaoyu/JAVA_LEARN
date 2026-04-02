package com.example.demo;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import jakarta.validation.Valid;

/**
 * 用户控制器 - 连接数据库版本
 */
@RestController
@RequestMapping("/api/v2/users")
public class UserDBController {

    private final UserMapperService userService;

    public UserDBController(UserMapperService userService) {
        this.userService = userService;
    }

    @PreAuthorize("hasRole('ADMIN')")  // 只有管理员可以访问
    @GetMapping
    public Result<List<User>> findAll() {
        return Result.success(userService.findAll());
    }

    @GetMapping("/{id}")
    public Result<User> findById(@PathVariable Long id) {
        if (id == null) {
            return Result.error(400, "ID 不能为空");
        }
        User user = userService.findById(id);
        if (user == null) {
            return Result.error(404, "用户不存在");
        }
        return Result.success(user);
    }

    @PostMapping
    public Result<User> create(@Valid @RequestBody UserCreateDTO dto) {
        // 将 DTO 转换为 Entity
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        return Result.success(userService.create(user));
    }

    @PutMapping("/{id}")
    public Result<User> update(@PathVariable Long id, @RequestBody User user) {
        if (id == null) {
            return Result.error(400, "ID 不能为空");
        }
        User updatedUser = userService.update(id, user);
        if (updatedUser == null) {
            return Result.error(404, "用户不存在");
        }
        return Result.success(updatedUser);
    }

    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        boolean success = userService.delete(id);
        return success ? Result.success("删除成功") : Result.error(404, "用户不存在");
    }

    @GetMapping("/search")
    public Result<List<User>> findByNameLike(@RequestParam String name) {
        return Result.success(userService.findByNameLike(name));
    }
}