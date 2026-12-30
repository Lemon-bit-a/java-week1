package com.example.demo;

import java.math.BigDecimal;

public class Product {
    private Long id;
    private String sku;
    private String name;
    private String category;
    private BigDecimal price;
    private Integer stock;

    public Product() {
    }
    public Product(Long id,String sku,String name,String category,BigDecimal price,Integer stock){
        this.id=id;
        this.sku=sku;
        this.name=name;
        this.category=category;
        this.price=price;
        this.stock=stock;
    }

    public Long getId(){
        return id;
    }
    public String getSku(){
        return sku;
    }
    public String getName(){
        return name;
    }
    public String getCategory(){
        return category;
    }
    public BigDecimal getPrice(){
        return price;
    }
    public Integer getStock(){
        return stock;
    }
    public void setId(Long id){
        this.id=id;
    }
    public void setSku(String sku){
        this.sku=sku;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setCategory(String category){
        this.category=category;
    }
    public void setPrice(BigDecimal price){
        this.price=price;
    }
    public void setStock(Integer stock){
        this.stock=stock;
    }
}
