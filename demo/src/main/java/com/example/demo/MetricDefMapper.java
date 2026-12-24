package com.example.demo;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
//偷看1次
@Mapper
public interface MetricDefMapper{
    @Select("<script>"+ 
    "select * from metric_def "+
    " <where>"+
    "<if test='category != null and category != \"\"'> and category = #{category}</if>" +
    "<if test='keyword != null and keyword != \"\"'>AND (name LIKE CONCAT('%', #{keyword}, '%') OR code LIKE CONCAT('%',#{keyword},'%'))  </if>" +
    "</where> " +
    "ORDER BY sort_order ASC" +
    "</script>")
    List<MetricDef>list(@Param("category")String category,@Param("keyword")String keyword);

    @Insert("insert into metric_def  (code,name,unit,category,enabled,sort_order)values(#{code},#{name},#{unit},#{category},#{enabled},#{sortOrder})")
    int insert(MetricDef def);

    @Update("update metric_def set code = #{code},name=#{name},unit=#{unit},category=#{category},enabled=#{enabled},sort_order=#{sortOrder} where id=#{id}")
    int update(MetricDef def);
    @Delete("delete from metric_def where id = #{id}")
    int deleteById(Long id);
    @Select("select * from metric_def where code = #{code}")
    MetricDef findByCode(String code);
}
