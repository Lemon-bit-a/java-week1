package com.example.demo;

import java.math.BigDecimal;
import java.time.LocalDate;
public class MetricData {
    private Long id;
    private Long metricId;
    private String deptName;
    private LocalDate statDate;
    private BigDecimal value;

    public Long getId(){
        return id;
    }
    public Long getMetricId(){
        return metricId;
    }
    public String getDeptName(){
        return deptName;
    }
    public LocalDate getStatDate(){
        return statDate;
    }
    public BigDecimal getValue(){
        return value;
    }
    public void setId(Long id){
        this.id=id;
    }
    public void setMetricId(Long metricId){
        this.metricId=metricId;
    }
    public void setDeptName(String deptName){
        this.deptName=deptName;
    }
    public void setStatDate(LocalDate statDate){
        this.statDate=statDate;
    }
    public void setValue(BigDecimal value){
        this.value=value;
    }
}
