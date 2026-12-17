package com.example.demo;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class AuthController {
    private final AuthService authService;
    private final StringRedisTemplate stringRedisTemplate;

    public AuthController(AuthService authService,StringRedisTemplate stringRedisTemplate){
        this.authService = authService;
        this.stringRedisTemplate = stringRedisTemplate;
    }

    @PostMapping("/auth/login")
    public Result<String> login(@RequestBody Map<String, Object>body){
        String username = (String)body.get("username");
        String password = (String)body.get("password");
        String token = authService.login(username,password);
        return Result.success(token);
    }

    @PostMapping("/auth/register")
    public Result<Integer> register(@RequestBody Map<String, Object>body){
        String username = (String)body.get("username");
        String password = (String)body.get("password");
        int rows = authService.register(username,password);
        return Result.success(rows);
    }

    @PostMapping("/auth/logout")
    public Result<String> logout(@RequestHeader("Authorization") String token) {
        stringRedisTemplate.delete("token:" + token);
        return Result.success("退出成功");
    }
}
