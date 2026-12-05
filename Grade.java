import java.util.Scanner;
public class Grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("请输入你的成绩:");
        int score = sc.nextInt();
        if(score<0 || score>100){
            System.out.println("成绩错误!");
            return;
        }
        else if(score>=90){
            System.out.println("成绩优秀！");
        }
        else if(score>=80){
            System.out.println("成绩良好！");
        }
        else if(score>=70){
            System.out.println("成绩不错！");
        }
        else if(score>=60){
            System.out.println("成绩尚可！");
        }
        else{
            System.out.println("成绩不及格！");
        }
        sc.close();
    }
}
