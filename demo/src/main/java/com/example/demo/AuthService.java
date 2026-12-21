package com.example.demo;

import java.util.UUID;
import java.time.Duration;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserMapper userMapper;
    private final StringRedisTemplate stringRedisTemplate;

    public AuthService(UserMapper userMapper,StringRedisTemplate stringRedisTemplate){
        this.userMapper = userMapper;
        this.stringRedisTemplate = stringRedisTemplate;
    }
    public String login(String username, String password){
        User user = userMapper.findByUsername(username);
        if(user == null ||!user.getPassword().equals(password)){
            throw new BusinessException("用户名或密码错误");
        }
        String token = UUID.randomUUID().toString();
        stringRedisTemplate.opsForValue().set("token:"+token,username, java.time.Duration.ofHours(2));
        return token;
    }
    public int register(String username, String password){
        if (username == null || password == null) {
            throw new BusinessException("用户名或密码为空");
        }
        User user2 = userMapper.findByUsername(username);
        if (user2 != null) {
            throw new BusinessException("用户名已存在");
        }
        return userMapper.insertUser(username, password);
    }

}
