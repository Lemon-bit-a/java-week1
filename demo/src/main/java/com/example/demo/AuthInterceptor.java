package com.example.demo;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AuthInterceptor implements HandlerInterceptor {
    private final StringRedisTemplate stringRedisTemplate;
    public AuthInterceptor(StringRedisTemplate stringRedisTemplate){
        this.stringRedisTemplate = stringRedisTemplate;
    }

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        if("OPTIONS".equals(request.getMethod())){
            return true;
        }
        String token = request.getHeader("Authorization");
        String username = stringRedisTemplate.opsForValue().get("token:"+token);
        if(token == null || token.isEmpty() ||username == null){
            response.setStatus(401);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"code\":401,\"msg\":\"未登录\",\"data\":null}");
            return false;
        }
        return true;
    }
}
