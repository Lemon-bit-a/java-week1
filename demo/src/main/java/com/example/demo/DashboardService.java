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
    // TODO1：构造器注入上面两个 Mapper（照 MetricDefService 的写法）

    // TODO2：overview / trend / deptShare 三个方法，参数和 Mapper 一致，直接 return 转发
    public List<Map<String, Object>> overview(String startDate, String endDate, String dept){
        return metricDataMapper.overview(startDate, endDate, dept);
    }
    public List<Map<String, Object>> trend(String metricCode, String dept,String startDate,String endDate){
        return metricDataMapper.trend(metricCode, dept, startDate, endDate);
    }
    public List<Map<String, Object>> deptShare(String metricCode, String startDate,String endDate){
        return metricDataMapper.deptShare(metricCode, startDate, endDate);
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
                    // TODO3：给 data 填 metricId / deptName / statDate / value
                    // value = BigDecimal.valueOf(base * (0.9 + random.nextDouble() * 0.2))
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

        // TODO4：switch 按 code 返回基准值
        // sales_amount -> 100000，order_count -> 3000
        // yield_rate -> 97，headcount -> 180，其他 -> 100
    }
}
