package com.example.demo;
public class SysConfig{
    private Long id;
    private String configKey;
    private String configValue;
    private String remark;
    public Long getId(){
        return id;
    }
    public String getConfigKey(){
        return configKey;
    }
    public String getConfigValue(){
        return configValue;
    }
    public String getRemark(){
        return remark;
    }
    public void setId(Long id){
        this.id=id;
    }
    public void setConfigKey(String configKey){
        this.configKey=configKey;
    }
    public void setConfigValue(String configValue){
        this.configValue=configValue;
    }
    public void setRemark(String remark){
        this.remark=remark;
    }
}