package com.example.demo;

public class MetricDef{
    private Long id;
    private String code;
    private String name;
    private String unit;
    private String category;
    private Integer enabled;
    private Integer sortOrder; 
    public MetricDef(){}

    public Long getId(){
        return id;
    }

    public String getCode(){
        return code;
    }

    public String getName(){
        return name;
    }

    public String getUnit(){
        return unit;
    }

    public String getCategory(){
        return category;
    }

    public Integer getEnabled(){
        return enabled;
    }

    public Integer getSortOrder(){
        return sortOrder;
    } 

    public void setId(Long id){
        this.id=id;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setCode(String code){
        this.code=code;
    }
    public void setUnit(String unit){
        this.unit=unit;
    }
    public void setCategory(String category){
        this.category = category;
    }
    public void setEnabled(Integer enabled){
        this.enabled=enabled;
    }
    public void setSortOrder(Integer sortOrder){
        this.sortOrder=sortOrder;
    }
}