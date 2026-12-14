package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.List;

@RestController
public class AiController {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @GetMapping("/ai/summary")
    public String summary(){
        List<Map<String, Object>> list = jdbcTemplate.queryForList("select * from scores ");
        StringBuilder sb = new StringBuilder();
        for(Map<String, Object> row:list){
            sb.append(row.get("name")).append(" ").append(row.get("score")).append(", ");
        }
        String scores = sb.toString();
        String prompt = "下面是三个学生的成绩"+scores+"请用一句话总结谁最高、谁最低";
        return prompt;
    }
}
