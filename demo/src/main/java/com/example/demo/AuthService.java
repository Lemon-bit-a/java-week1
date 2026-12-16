package com.example.demo;

import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserMapper userMapper;

    public AuthService(UserMapper userMapper){
        this.userMapper = userMapper;
    }
    public String login(String username, String password){
        User user = userMapper.findByUsername(username);
        if(user == null ||!user.getPassword().equals(password)){
            throw new BusinessException("用户名或密码错误");
        }
        String token = UUID.randomUUID().toString();
        TokenStore.TOKENS.put(token,username);
        return token;
    }

}
