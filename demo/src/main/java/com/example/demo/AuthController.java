package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/auth/login")
    public Result<String> login(@RequestBody Map<String, Object>body){
        String username = (String)body.get("username");
        String password = (String)body.get("password");
        String token = authService.login(username,password);
        return Result.success(token);
    }
}
