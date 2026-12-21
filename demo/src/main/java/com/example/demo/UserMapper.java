package com.example.demo;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;


@Mapper
public interface UserMapper {
    @Select("select * from users where username = #{username}")
    User findByUsername(String username);
    @Insert("insert into users (username,password) values (#{username},#{password})")
    int insertUser(@Param("username")String username,@Param("password")String password);
    
}
