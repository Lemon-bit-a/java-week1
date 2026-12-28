package com.example.demo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.springframework.stereotype.Service;

@Service
public class DashboardService {
    private final MetricDataMapper metricDataMapper;
    private final MetricDefMapper metricDefMapper;
    
    public DashboardService(MetricDataMapper metricDataMapper , MetricDefMapper metricDefMapper){
        this.metricDataMapper=metricDataMapper;
        this.metricDefMapper = metricDefMapper;
    }
    public List<Map<String, Object>> overview(String startDate, String endDate, String dept){
        return metricDataMapper.overview(startDate, endDate, dept);
    }
    public List<Map<String, Object>> trend(String metricCode, String dept,String startDate,String endDate){
        return metricDataMapper.trend(metricCode, dept, startDate, endDate);
    }
    public List<Map<String, Object>> deptShare(String metricCode, String startDate,String endDate){
        return metricDataMapper.deptShare(metricCode, startDate, endDate);
    }
    public List<Map<String, Object>> deptRanking(String metricCode, String startDate, String endDate){
        return metricDataMapper.deptRanking(metricCode, startDate, endDate);
    }
    public List<Map<String, Object>> deptDetail(String metricCode,String dept){
        String endDate = LocalDate.now().toString();
        String startDate = LocalDate.now().minusDays(6).toString();
        return metricDataMapper.deptDetail(metricCode, dept, startDate, endDate);
    }


    public int generate() {
        String[] depts = {"华东", "华北", "华南", "西南"};
        List<MetricDef> defs = metricDefMapper.list(null, null);
        Random random = new Random();
        int count = 0;
        for (int i = 29; i >= 0; i--) {
            LocalDate date = LocalDate.now().minusDays(i);
            for (MetricDef def : defs) {
                double base = baseValue(def.getCode());
                for (String dept : depts) {
                    MetricData data = new MetricData();
                    data.setMetricId(def.getId());
                    data.setDeptName(dept);
                    data.setStatDate(date);
                    data.setValue(BigDecimal.valueOf(base * (0.9 + random.nextDouble() * 0.2)));
                    count += metricDataMapper.insertData(data);
                }
            }
        }
        return count;
    }

    private double baseValue(String code) {
        switch(code){
            case "sales_amount": return 100000;
            case "order_count":  return 3000;
            case "yield_rate":   return 97;
            case "headcount":    return 180;
            default:             return 100;
        }
    }
}
