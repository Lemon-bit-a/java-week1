package com.example.demo;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;import java.util.Map;

@Mapper
public interface ScoreMapper {
    @Select("select * from scores")
    List<Map<String, Object>> findAll();
    @Select("select * from scores where name = #{name}")
    List<Map<String, Object>>findByName(String name);
    @Insert("insert into scores (name, score)values(#{name}, #{score})")
    int insert(@Param("name")String name, @Param("score")int score);
    @Select("select * from scores where score >=80")
    List<Map<String, Object>>findGood();
    @Update("update scores set score = #{score} where name = #{name}")
    int update(@Param("name")String name, @Param("score")int score);
    @Select("select * from scores limit #{size} offset #{offset}")
    List<Map<String, Object>>findPage(@Param("size")int size, @Param("offset")int offset);
    @Select("select * from scores where name like concat('%',#{name},'%')")
    List<Map<String, Object>>search(String name);
    @Delete("delete from scores where name = #{name}")
    int delete(String name);
}

