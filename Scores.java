import java.util.Scanner;
public class Scores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] score = new int[5];
        for(int i = 0;i<score.length;i++){
            System.out.println("请输入第"+i+"个数字（整数）:");
            score[i]=sc.nextInt();
        }
        int total = 0;
        int max =score[0], min =score[0];
        for(int i =0;i<score.length;i++){
            total +=score[i];
            if(max<score[i]){
                max = score[i];
            }
            if(min>score[i]){
                min = score[i];
            }
        }
        double avg = total / 5.0;
        System.out.println("平均成绩是"+avg);
        System.out.println("最高分是"+max+"分");
        System.out.println("最低分是"+min+"分");
        sc.close();
    }
}
