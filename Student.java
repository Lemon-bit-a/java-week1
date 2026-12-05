public class Student {
    private String name;
    private int age;
    private double score;
    public Student(String name,int age,double score){
        this.name = name;
        this.age = age;
        this.score = score;
    }
    public void introduce(){
        System.out.println("我是"+name+",今年"+age+",成绩"+score);
    }
    public double getScore(){
        return this.score;
    }
    public void setScore(double score){
        if(score>=0 && score<=100){
            this.score = score;
        }
        else{
            System.out.println("成绩无效!");
        }
    }
    public static void main(String[] args) {
        Student s = new Student("wzn", 20, 70);
        s.introduce();
        s.setScore(120);
    }
}
