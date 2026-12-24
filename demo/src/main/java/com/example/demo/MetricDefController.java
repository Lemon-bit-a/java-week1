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

@RestController
public class MetricDefController{
    private final MetricDefService metricDefService;
    public MetricDefController(MetricDefService metricDefService){
        this.metricDefService=metricDefService;
    }
    @GetMapping("/api/metrics")
    public Result<List<MetricDef>> list(@RequestParam(required = false) String category,@RequestParam (required = false) String keyword){
        return Result.success(metricDefService.list(category, keyword));
    } 
    @PostMapping("/api/metrics")
    public Result<Integer> insert(@RequestBody MetricDef def){
        return Result.success(metricDefService.add(def));
    }
    @PutMapping("/api/metrics/{id}")
    public Result<Integer> update(@PathVariable Long id,@RequestBody MetricDef def){
        return Result.success(metricDefService.update(id, def));
    }
    @DeleteMapping("/api/metrics/{id}")
    public Result<Integer> delete(@PathVariable Long id){
        return Result.success(metricDefService.delete(id));
    }
}