package com.example.demo;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface ProductMapper {

    @Select("<script>" +
            "SELECT id, sku, name, category, price, stock FROM product " +
            "WHERE 1=1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (name LIKE CONCAT('%', #{keyword}, '%') OR sku LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='category != null and category != \"\"'>" +
            "AND category = #{category} " +
            "</if>" +
            "ORDER BY id DESC" +
            "</script>")
    List<Product> list(@Param("keyword") String keyword, @Param("category") String category);

    @Select("SELECT id, sku, name, category, price, stock FROM product WHERE sku = #{sku}")
    Product findBySku(String sku);
    @Insert("INSERT INTO product(sku, name, category, price, stock) " +
            "VALUES(#{sku}, #{name}, #{category}, #{price}, #{stock})")
    int insert(Product product);

    @Update("update product set stock=stock+#{qty} where id=#{id}")
    int increaseStock(@Param("id")Long id,@Param("qty")Integer qty);
    @Update("update product set stock = stock-#{qty} where id=#{id} and stock>=#{qty}")
    int decreaseStock(@Param("id")Long id,@Param("qty") Integer qty);
    @Insert("INSERT INTO stock_record(product_id, type, qty, remark) " +
            "VALUES(#{productId}, #{type}, #{qty}, #{remark})")
    int insertRecord(StockRecord record);

    @Select("SELECT id, product_id AS productId, type, qty, remark " +
            "FROM stock_record WHERE product_id = #{productId} ORDER BY id DESC")
    List<StockRecord> listRecords(Long productId);
}
