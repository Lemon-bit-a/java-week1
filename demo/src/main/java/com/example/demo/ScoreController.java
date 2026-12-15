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
    public Result<List<Score>>getScores(){
        return Result.success(scoreService.getAll());
    }

    @GetMapping("/scores/good")
    public Result<List<Score>> getGoodScores(){
        return Result.success(scoreService.getGood());
    }

    @GetMapping("/scores/{name}")
    public Result<List<Score>>getOne(@PathVariable String name){
        return Result.success(scoreService.getByName(name));
    }

    @PostMapping("/scores")
    public Result<Integer> add(@RequestBody Map<String, Object> body){
        return Result.success(scoreService.addList((String)body.get("name"), (Integer)body.get("score")));
    }

    @PutMapping("/scores/{name}")
    public Result<Integer> update(@PathVariable String name , @RequestBody Map<String, Object> body){
        return Result.success(scoreService.update(name, (Integer)body.get("score")));
    }

    @DeleteMapping("/scores/{name}")
    public Result<Integer> delete(@PathVariable String name){
        return Result.success(scoreService.delete(name));
    }

    @GetMapping("/scores/page")
    public Result<List<Score>> getpage(@RequestParam int page, @RequestParam int size){
        int offset =(page - 1) * size;
        return  Result.success(scoreService.getPage(size, offset)); 
    }

    @GetMapping("/scores/search")
    public Result<List<Score>>search(@RequestParam String name){
        return Result.success(scoreService.search(name));
    }
}