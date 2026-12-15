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
    private final ScoreService scoreService;
    public ScoreController(ScoreService scoreService){
        this.scoreService = scoreService;
    }
   
    @GetMapping("/scores")
    public List<Score>getScores(){
        return scoreService.getAll();
    }

    @GetMapping("/scores/good")
    public List<Score> getGoodScores(){
        return scoreService.getGood();
    }

    @GetMapping("/scores/{name}")
    public List<Score>getOne(@PathVariable String name){
        return scoreService.getByName(name);
    }

    @PostMapping("/scores")
    public int add(@RequestBody Map<String, Object> body){
        return scoreService.addList((String)body.get("name"), (Integer)body.get("score"));
    }

    @PutMapping("/scores/{name}")
    public int update(@PathVariable String name , @RequestBody Map<String, Object> body){
        return scoreService.update(name, (Integer)body.get("score"));
    }

    @DeleteMapping("/scores/{name}")
    public int delete(@PathVariable String name){
        return scoreService.delete(name);
    }

    @GetMapping("/scores/page")
    public List<Score> getpage(@RequestParam int page, @RequestParam int size){
        int offset =(page - 1) * size;
        return  scoreService.getPage(size, offset); 
    }

    @GetMapping("/scores/search")
    public List<Score>search(@RequestParam String name){
        return scoreService.search(name);
    }
}