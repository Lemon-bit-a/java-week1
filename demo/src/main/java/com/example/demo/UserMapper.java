package com.example.demo;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import io.lettuce.core.dynamic.annotation.Param;

@Mapper
public interface UserMapper {
    @Select("select * from users where username = #{username}")
    User findByUsername(String username);
    @Insert("insert into users (username,password) values (#{username},#{password})")
    int insertUser(@Param("username")String username,@Param("password")String password);
    
}
