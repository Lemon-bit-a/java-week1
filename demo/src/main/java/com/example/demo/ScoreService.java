package com.example.demo;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ScoreService {
    private final ScoreMapper scoreMapper;
    public ScoreService(ScoreMapper scoreMapper){
        this.scoreMapper = scoreMapper;
    }
    
    public List<Score> getAll(){
        return scoreMapper.findAll();
    }

    public List<Score> getByName(String name){
        return scoreMapper.findByName(name);
    }
    public List<Score> getGood(){
        return scoreMapper.findGood();
    }
    public List<Score> getPage(Integer size, Integer offset ){
        return scoreMapper.findPage(size, offset);
    }
    public List<Score> search(String name){
        return scoreMapper.search(name);
    }
    public int delete(String name){
        return scoreMapper.delete(name);
    }
    public int addList(String name ,Integer score){
        if(name == null || name.trim().isEmpty()){
            throw new BusinessException("名字不能为空");
        }
        if(score == null || score<0 || score>100){
            throw new BusinessException("分数必须在0到100之间");
        }
        return scoreMapper.insert(name, score);
    }
    public int update(String name, Integer score){
        if(score == null || score<0 || score>100){
            throw new BusinessException("分数必须在0到100之间");
        }
        return scoreMapper.update(name, score);
    }
}
