public class GraduateStudent extends Student{
    private String thesis;
    public GraduateStudent(String name,int age,double score,String thesis){
        super(name,age,score);
        this.thesis = thesis;
    }
    @Override 
    public void introduce(){
        super.introduce();
        System.out.println("论文方向："+thesis);
    }
    public static void main(String[] args) {
        GraduateStudent s = new GraduateStudent("qs", 23, 70, "computer skill");
        s.introduce();
        s.setScore(120);
        System.out.println(s.getScore());
    }
}