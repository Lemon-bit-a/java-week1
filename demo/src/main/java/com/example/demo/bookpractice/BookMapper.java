package com.example.demo.bookpractice;
//偷看次数1
import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;


@Mapper
public interface BookMapper {
    @Select("select * from books")
    List<Book> findAll();
    @Insert("insert into books (title,author,price) values(#{title},#{author},#{price})")
    int insert(@Param("title")String title,@Param("author")String author,@Param("price")Integer price);
    @Update("update books set price = #{price} where title = #{title}")
    int update(@Param("title")String title,@Param("price")Integer price);
    @Delete("delete from books where titlt = #{title}")
    int delete(String title);
}
