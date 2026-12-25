package com.example.demo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SysConfigController {
    private final SysConfigService sysConfigService;
    public SysConfigController(SysConfigService sysConfigService){
        this.sysConfigService=sysConfigService;
    }

    @GetMapping("/api/configs")
    public Result<List<SysConfig>> list(){
        return Result.success(sysConfigService.list());
    }
    @PutMapping("/api/configs/{id}")
    public Result<Integer> update(@PathVariable Long id, @RequestBody SysConfig config) {
        return Result.success(sysConfigService.updateValue(id, config.getConfigValue()));
    }
}
