package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 用户控制器 - REST API 接口层
 *
 * 对比 NestJS:
 * @Controller('users')
 * export class UserController {
 *   @Get()
 *   findAll() { ... }
 * }
 *
 * Java 中：
 * @RestController = @Controller + @ResponseBody
 * 表示返回的数据直接作为 HTTP 响应体（JSON 格式）
 */
@RestController
@RequestMapping("/api/users")  // 基础路径，类似 NestJS 的 @Controller('users')
public class UserController {

    // 依赖注入！不用手动 new，Spring 会自动注入 UserService 实例
    // 对比 NestJS:
    // constructor(private readonly userService: UserService) {}
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 获取所有用户
     * GET /api/users
     *
     * 对比 NestJS:
     * @Get()
     * findAll() { return this.userService.findAll(); }
     */
    @GetMapping
    public List<User> findAll() {
        return userService.findAll();
    }

    /**
     * 根据 ID 获取用户
     * GET /api/users/1
     *
     * 对比 NestJS:
     * @Get(':id')
     * findOne(@Param('id') id: string) { ... }
     */
    @GetMapping("/{id}")
    public User findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    /**
     * 创建用户
     * POST /api/users
     * Body: {"name": "新用户", "email": "new@example.com"}
     *
     * 对比 NestJS:
     * @Post()
     * create(@Body() user: User) { ... }
     */
    @PostMapping
    public User create(@RequestBody User user) {
        return userService.create(user);
    }

    /**
     * 更新用户
     * PUT /api/users/1
     * Body: {"name": "更新的名字", "email": "updated@example.com"}
     */
    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User user) {
        return userService.update(id, user);
    }

    /**
     * 删除用户
     * DELETE /api/users/1
     */
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        boolean success = userService.delete(id);
        return success ? "删除成功" : "用户不存在";
    }
}
