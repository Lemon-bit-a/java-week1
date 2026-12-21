package com.example.demo.bookpractice;
//看了2遍

public class Book {
    private Integer id;
    private String title;
    private String author;
    private Integer price;

    public Book(){}
    public Book(Integer id, String title, String author, Integer price){
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public Integer getId(){
        return id;
    }
    public String getTitlte(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public Integer getPrice(){
        return price;
    }

    public void setId(Integer id){
        this.id = id;
    }
    public void setPrice(Integer price){
        this.price=price;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public void setAuthor(String author){
        this.author = author;
    }
}
