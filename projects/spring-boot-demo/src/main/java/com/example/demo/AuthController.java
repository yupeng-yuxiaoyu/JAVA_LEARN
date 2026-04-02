package com.example.demo;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

/**
 * 认证控制器 - 处理注册、登录等接口
 * JWT 模式：登录返回 Token，不使用 Session
 */
@RestController
@RequestMapping("/api/users")
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthService authService, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    /**
     * 用户注册
     * POST /api/users/register
     */
    @PostMapping("/register")
    public Result<User> register(@Valid @RequestBody RegisterDTO dto) {
        User user = authService.register(dto);
        user.setPassword(null);  // 不返回密码
        return Result.success(user);
    }

    /**
     * 用户登录（JWT 模式）
     * POST /api/users/login
     * 返回 Access Token 和 Refresh Token
     */
    @PostMapping("/login")
    public Result<TokenResponse> login(@Valid @RequestBody LoginDTO dto) {
        // 1. 验证用户名密码
        UsernamePasswordAuthenticationToken authToken =
            new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword());
        Authentication auth = authenticationManager.authenticate(authToken);

        // 2. 获取用户信息
        User user = authService.findByUsername(dto.getUsername());

        // 3. 生成 JWT Token
        String accessToken = jwtService.generateAccessToken(user.getName(), user.getRole());
        String refreshToken = jwtService.generateRefreshToken(user.getName());

        // 4. 存储 Refresh Token（用于注销和刷新验证）
        authService.saveRefreshToken(user.getId(), refreshToken);

        // 5. 返回 Token
        return Result.success(new TokenResponse(accessToken, refreshToken));
    }

    /**
     * 刷新 Token
     * POST /api/users/refresh
     * 用 Refresh Token 换新的 Access Token
     */
    @PostMapping("/refresh")
    public Result<TokenResponse> refresh(@RequestBody TokenRefreshRequest request) {
        String refreshToken = request.getRefreshToken();

        // 1. 从 Token 解析用户名
        String username = jwtService.extractUsername(refreshToken);

        // 2. 验证 Refresh Token
        User user = authService.findByUsername(username);
        if (user == null || !jwtService.isTokenValid(refreshToken, username)) {
            return Result.error(401, "Token 无效");
        }

        // 3. 验证 Refresh Token 是否在数据库中（防止被盗用）
        if (!authService.validateRefreshToken(user.getId(), refreshToken)) {
            return Result.error(401, "Token 已失效");
        }

        // 4. 生成新的 Access Token
        String newAccessToken = jwtService.generateAccessToken(user.getName(), user.getRole());

        return Result.success(new TokenResponse(newAccessToken, refreshToken));
    }

    /**
     * 登出（JWT 模式）
     * POST /api/users/logout
     * 删除数据库中的 Refresh Token
     */
    @PostMapping("/logout")
    public Result<String> logout() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            String username = auth.getName();
            authService.logout(username);
        }
        return Result.success("登出成功");
    }

    /**
     * 获取当前登录用户信息
     * GET /api/users/me
     */
    @GetMapping("/me")
    public Result<String> getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return Result.error(401, "未登录");
        }
        String username = auth.getName();
        return Result.success("当前用户: " + username);
    }

    /**
     * 改密码
     * POST /api/users/change-password
     */
    @PostMapping("/change-password")
    public Result<String> changePassword(@Valid @RequestBody ChangePasswordDTO dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        authService.changePassword(auth.getName(), dto);
        // 改密码后清除 Refresh Token，强制重新登录
        authService.logout(auth.getName());
        return Result.success("密码修改成功，请重新登录");
    }
}