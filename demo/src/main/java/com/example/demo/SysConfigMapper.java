package com.example.demo;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface SysConfigMapper{
    @Select("select * from sys_config")
    List<SysConfig>list();
    @Update("update sys_config set config_value = #{configValue} where id = #{id}")
    int updateValue(@Param("id")Long id,@Param("configValue")String configValue);
}