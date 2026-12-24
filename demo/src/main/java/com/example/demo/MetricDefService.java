package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MetricDefService{
    private final MetricDefMapper metricDefMapper;
    public MetricDefService(MetricDefMapper metricDefMapper){
        this.metricDefMapper=metricDefMapper;
    }
    public List<MetricDef>list(String category,String keyword){
        return metricDefMapper.list(category,keyword);
    }
    public int add(MetricDef def){
        String code =def.getCode();
        String name = def.getName();
        if (code == null || code.trim().isEmpty()) {
            throw new BusinessException("code不能为空");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new BusinessException("name不能为空");
        }
        if (metricDefMapper.findByCode(code) != null) {
            throw new BusinessException("code已存在");
        }
        return metricDefMapper.insert(def);
    }
    public int update(Long id,MetricDef def){
        def.setId(id);;
        return metricDefMapper.update(def);
    }
    public int delete(Long id){
        return metricDefMapper.deleteById(id);
    }
}