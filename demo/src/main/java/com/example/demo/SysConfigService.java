package com.example.demo;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class SysConfigService{
    private final SysConfigMapper sysconfigMapper;
    
    public SysConfigService(SysConfigMapper sysconfigMapper){
        this.sysconfigMapper=sysconfigMapper;
    }
    public List<SysConfig> list(){
        return sysconfigMapper.list();
    }
    public int updateValue(Long id, String configValue) {
        if (configValue == null || configValue.trim().isEmpty()) {
            throw new BusinessException("configValue不能为空");
        }
        return sysconfigMapper.updateValue(id, configValue);
    }
}