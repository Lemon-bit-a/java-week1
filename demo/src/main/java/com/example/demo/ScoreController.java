package com.example.demo;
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
    private final ScoreMapper scoreMapper;
    public ScoreController(ScoreMapper scoreMapper){
        this.scoreMapper = scoreMapper;
    }

    @GetMapping("/scores")
    public List<Map<String,Object>>getScores(){
        return scoreMapper.findAll();
    }

    @GetMapping("/scores/good")
    public List<Map<String, Object>> getGoodScores(){
        return scoreMapper.findGood();
    }

    @GetMapping("/scores/{name}")
    public List<Map<String, Object>>getOne(@PathVariable String name){
        return scoreMapper.findByName(name);
    }

    @PostMapping("/scores")
    public int add(@RequestBody Map<String, Object> body){
        return scoreMapper.insert((String)body.get("name"), (Integer)body.get("score"));
    }

    @PutMapping("/scores/{name}")
    public int update(@PathVariable String name , @RequestBody Map<String, Object> body){
        return scoreMapper.update(name, (Integer)body.get("score"));
    }

    @DeleteMapping("/scores/{name}")
    public int delete(@PathVariable String name){
        return scoreMapper.delete(name);
    }

    @GetMapping("/scores/page")
    public List<Map<String, Object>> getpage(@RequestParam int page, @RequestParam int size){
        int offset =(page - 1) * size;
        return  scoreMapper.findPage(size, offset); 
    }

    @GetMapping("/scores/search")
    public List<Map<String, Object>>search(@RequestParam String name){
        return scoreMapper.search(name);
    }
}