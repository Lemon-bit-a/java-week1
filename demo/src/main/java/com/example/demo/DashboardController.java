package com.example.demo;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DashboardController {

    private final DashboardService dashboardService;
    public DashboardController(DashboardService dashboardService){
        this.dashboardService=dashboardService;
    }

    @GetMapping("/api/dashboard/overview")
    public Result<List<Map<String, Object>>> overview(@RequestParam String startDate,@RequestParam String endDate,@RequestParam(required = false)String dept){
        return Result.success(dashboardService.overview(startDate, endDate, dept));
    }
    @GetMapping("/api/dashboard/trend")
    public Result<List<Map<String, Object>>> trend(@RequestParam String metricCode,@RequestParam(required = false) String dept,@RequestParam String startDate,@RequestParam String endDate){
        return Result.success(dashboardService.trend(metricCode, dept, startDate, endDate));
    }
    @GetMapping("/api/dashboard/dept-share")
    public Result<List<Map<String, Object>>> deptShare(@RequestParam String metricCode,@RequestParam String startDate,@RequestParam String endDate){
        return Result.success(dashboardService.deptShare(metricCode, startDate, endDate));
    }
    @GetMapping("/api/dashboard/dept-ranking")
    public Result<List<Map<String, Object>>> deptRanking(@RequestParam String metricCode,@RequestParam String startDate,@RequestParam String endDate){
        return Result.success(dashboardService.deptRanking(metricCode,startDate,endDate));
    }
    @GetMapping("/api/dashboard/dept-detail")
    public Result<List<Map<String, Object>>> deptDetail(@RequestParam String metricCode,@RequestParam String dept){
        return Result.success(dashboardService.deptDetail(metricCode, dept));
    }
    @PostMapping("/api/dashboard/generate")
    public Result<Integer> generate(){
        return Result.success(dashboardService.generate());
    }
}