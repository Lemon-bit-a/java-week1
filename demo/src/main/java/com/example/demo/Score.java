package  com.example.demo;   // TODO: 抄 ScoreController.java 顶部的 package

public class Score {
    private String name;
    private Integer score;
    public Score(){}
    public Score(String name, Integer score){
        this.name = name;
        this.score = score;
    }
    public String getName(){
        return name;
    }
    public Integer getScore(){
        return score;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setScore(Integer score){
        this.score = score;
    }

}
