package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class ScoreController{
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/scores")
    public List<Map<String,Object>>getScores(){
        return jdbcTemplate.queryForList("select * from scores");
    }

    @GetMapping("/scores/good")
    public List<Map<String, Object>> getGoodScores(){
        return jdbcTemplate.queryForList("select * from scores where score >=80");
    }

    @GetMapping("/scores/{name}")
    public List<Map<String, Object>>getOne(@PathVariable String name){
        return jdbcTemplate.queryForList("select * from scores where name = ?",name);
    }

    @PostMapping("/scores")
    public int add(@RequestBody Map<String, Object> body){
        return jdbcTemplate.update("insert into scores (name, score) values(?, ?)", body.get("name"), body.get("score"));
    }

    @PutMapping("/scores/{name}")
    public int update(@PathVariable String name , @RequestBody Map<String, Object> body){
        return jdbcTemplate.update("update scores set score = ? where name = ?", body.get("score"), name);
    }

    @DeleteMapping("/scores/{name}")
    public int delete(@PathVariable String name){
        return jdbcTemplate.update("delete from scores where name = ?",name);
    }

    @GetMapping("/scores/page")
    public List<Map<String, Object>> getpage(@RequestParam int page, @RequestParam int size){
        int offset =(page - 1) * size;
        return  jdbcTemplate.queryForList("select * from scores limit ? offset ?", size, offset); 
    }

    @GetMapping("/scores/search")
    public List<Map<String, Object>>search(@RequestParam String name){
        return jdbcTemplate.queryForList("select * from scores where name like ?","%"+name+"%");
    }
}