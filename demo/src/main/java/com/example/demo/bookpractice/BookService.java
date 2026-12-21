package com.example.demo.bookpractice;


import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo.BusinessException;


@Service
public class BookService {
    private final BookMapper bookMapper;
    public BookService(BookMapper bookMapper){
        this.bookMapper = bookMapper;
    }
    public List<Book> getAll(){
        return bookMapper.findAll();
    }
    public int addList(String title,String author,Integer price){
        if(title ==null || title.trim().isEmpty()){
            throw new BusinessException("书名不能为空");
        }
        if(price<=0){
            throw new BusinessException("价格不能小于等于0");
        }
        return bookMapper.insert(title, author, price);
    }
    public int update(String title, Integer price){
        return bookMapper.update(title, price);
    }
    public int delete(String title){
        return bookMapper.delete(title);
    }
}
