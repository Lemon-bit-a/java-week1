package com.example.demo.bookpractice;
//偷看次数2

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Result;

@RestController
public class BookController {
    private final BookService bookService;
    public BookController(BookService bookService){
        this.bookService = bookService;
    }
    @GetMapping("/books")
    public Result<List<Book>> getAll(){
        return Result.success(bookService.getAll());
    }
    @PostMapping("/books'")
    public Result<Integer> insert(@RequestBody Map<String, Object>body){
        return Result.success(bookService.addList((String)body.get("title"), (String)body.get("author"), (Integer)body.get("price")));
    }
    @PutMapping("/books/{title}")
    public Result<Integer> update(@PathVariable String title, @RequestBody Map<String, Object>body){
        return Result.success(bookService.update(title,(Integer)body.get("price")));
    }
    @DeleteMapping("/books/{title}")
    public Result<Integer> delete(@PathVariable String title){
        return Result.success(bookService.delete(title));
    }

}
