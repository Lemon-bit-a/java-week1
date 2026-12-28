package com.example.demo;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DashboardTask {
    private final DashboardService dashboardService;

    public DashboardTask(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @Scheduled(cron = "0 0 1 * * ?")
    public void generateDaily() {
        int count = dashboardService.generate();
        System.out.println("定时生成指标数据完成，影响行数：" + count);
    }
}
